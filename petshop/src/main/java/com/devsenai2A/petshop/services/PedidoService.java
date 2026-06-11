package com.devsenai2A.petshop.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsenai2A.petshop.entities.ItensPedido;
import com.devsenai2A.petshop.entities.Pedido;
import com.devsenai2A.petshop.entities.Produto;
import com.devsenai2A.petshop.repositories.ItensPedidoRepository;
import com.devsenai2A.petshop.repositories.PedidoRepository;
import com.devsenai2A.petshop.repositories.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service
public class PedidoService {

    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private ItensPedidoService itensPedidoService; // Injeção do outro serviço
    @Autowired
    private ItensPedidoRepository itensPedidoRepository; // Nome da sua interface
    @Autowired
    private ProdutoRepository produtoRepository;

    @Transactional
    public void adicionarAoCarrinho(Long idUsuario, Integer idProduto, Integer quantidade) {
        // 1. Gerencia o Pedido (Cabeçalho)
        Pedido pedido = pedidoRepository.findByIdUsuarioFkAndStatus(idUsuario, "ABERTO")
                .orElseGet(() -> {
                    Pedido p = new Pedido();
                    p.setIdUsuarioFk(idUsuario);
                    p.setStatus("ABERTO");
                    p.setValorTotal(0.0);
                    return pedidoRepository.save(p);
                });

        // 2. Delega para o serviço de itens
        itensPedidoService.adicionarOuAtualizarItem(pedido.getIdPedido(), idProduto, quantidade);

        // 3. Atualiza o financeiro do pedido
        atualizarFinanceiro(pedido.getIdPedido());
    }

    @Transactional
    public void removerItemDoCarrinho(Integer idItemPedido, Integer idPedido) {
        itensPedidoService.remover(idItemPedido);
        atualizarFinanceiro(idPedido);
    }

    public void atualizarFinanceiro(Integer idPedido) {
        List<ItensPedido> itens = itensPedidoService.listarPorPedido(idPedido);
        double total = itens.stream()
                .mapToDouble(i -> i.getPrecoUnitario().doubleValue() * i.getQuantidade())
                .sum();

        Pedido pedido = pedidoRepository.findById(idPedido).get();
        pedido.setValorTotal(total);
        pedidoRepository.save(pedido);
    }
    public Pedido buscarCarrinhoAberto(Long idUsuario) {
        // Procura um pedido com status 'ABERTO' para o utilizador
        // Se não encontrar, lança uma exceção ou retorna um novo Pedido vazio
        return pedidoRepository.findByIdUsuarioFkAndStatus(idUsuario, "ABERTO")
                .orElseThrow(() -> new RuntimeException("Carrinho vazio ou não encontrado para este utilizador"));
    }
    @Transactional
    public void finalizarPedido(Integer idPedido) {
        // 1. Busca o pedido no banco
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        // 2. Verifica se o pedido já não está finalizado para evitar duplicidade
        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new RuntimeException("Este pedido não pode ser finalizado pois seu status é: " + pedido.getStatus());
        }

        // 3. (Opcional) Lógica de baixa de estoque
        // Aqui você percorreria os itens e subtrairia da tabela Produto
        List<ItensPedido> itens = itensPedidoService.listarPorPedido(idPedido);
        if (itens.isEmpty()) {
            throw new RuntimeException("Não é possível finalizar um pedido sem itens");
        }

        // 4. Atualiza o status e salva
        pedido.setStatus("FINALIZADO");
        // Você também pode definir a data de finalização aqui se tiver o campo
        
        pedidoRepository.save(pedido);
        
       
        for(ItensPedido item : itens){

            Produto produto =
                produtoRepository
                .findById(item.getIdProdutoFk())
                .orElseThrow();

            produto.setQtd_estoque(
                produto.getQtd_estoque()
                - item.getQuantidade()
            );

            produtoRepository.save(produto);
        }
    
    }
    
    @Transactional
    public void cancelarPedido(Integer idPedido) {

        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        if ("CANCELADO".equals(pedido.getStatus())) {
            throw new RuntimeException("Pedido já cancelado");
        }

        pedido.setStatus("CANCELADO");

        pedidoRepository.save(pedido);
    }
    
    public List<ItensPedido> buscarItensPorPedido(Integer idPedido) {
        // Chamando o método que criamos no Repository
        return itensPedidoRepository.findByIdPedidoFk(idPedido);
    }
    
    public List<Pedido> listarPedidosUsuario(Long idUsuario) {
        return pedidoRepository.findByIdUsuarioFk(idUsuario);
    }
    
   
}
