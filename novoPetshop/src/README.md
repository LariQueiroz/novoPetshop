# Projeto piloto - PetShop
[![Maintenance](https://img.shields.io/badge/Maintained%3F-yes-green.svg)](https://GitHub.com/Naereen/StrapDown.js/graphs/commit-activity)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg?style=flat-square)](http://makeapullrequest.com)

## Site de petshop para você escolher e comprar direto do site o produto do seu melhor amigo!
###  Funcionalidades disponíveis:
```bash
Ao entrar no site, você já irá se encontrar com as categorias disponíveis e alguns produtos fornecidos pelo site e ao clicar nele, aparecerá uma breve descrição do produto, preço e adicionar ao carrinho, onde ao clicar em finalizar compra, irá aparecer o preço final, a forma de pagamento, pagar e alguns dados pessoais para a entrega do produto. O tempo de chegada varia de acordo com a localidade. 
```
## Tecnologias Utilizadas

### Backend

- Java 17 ![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
- Spring Boot [![Eclipse](https://badgen.net/badge/icon/eclipse?icon=eclipse&label)](https://https://eclipse.org/)
- Spring Data JPA [![Eclipse](https://badgen.net/badge/icon/eclipse?icon=eclipse&label)](https://https://eclipse.org/)
- Hibernate
- Maven [![Maven](https://badgen.net/badge/icon/maven?icon=maven&label)](https://https://maven.apache.org/)
- MySQL ![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)

### Frontend

- HTML5 ![HTML5](https://img.shields.io/badge/html5-%23E34F26.svg?style=for-the-badge&logo=html5&logoColor=white)
- CSS3 ![CSS3](https://img.shields.io/badge/css3-%231572B6.svg?style=for-the-badge&logo=css3&logoColor=white)
- JavaScript [![JavaScript](https://img.shields.io/badge/--F7DF1E?logo=javascript&logoColor=000)](https://www.javascript.com/)
- Tailwind CSS ![TailwindCSS](https://img.shields.io/badge/tailwindcss-%2338B2AC.svg?style=for-the-badge&logo=tailwind-css&logoColor=white)
- Fetch API

### Ferramentas

- VS Code [![Visual Studio](https://badgen.net/badge/icon/visualstudio?icon=visualstudio&label)](https://visualstudio.microsoft.com)
- MySQL Workbench ![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)
- Postman
- Git [![git](https://badgen.net/badge/icon/git?icon=git&label)](https://git-scm.com)
- GitHub [![GitHub](https://badgen.net/badge/icon/github?icon=github&label)](https://github.com)

---

## Estrutura do Projeto

```text

 --- controllers ---
   CategoriaController
   ProdutoController
   ItensPedidoController
   PedidoController
   UsuarioController

 --- services ---
    CategoriaService
    ProdutoService
    ItensPedidoService
    PedidoService
    UsuarioService

 --- repositories ---
    CategoriaRepository
    ProdutoRepository
    ItensPedidoRepository
    PedidoRepository
    UsuarioRepository

 --- entities ---
    Categoria
    Produto
    ItensPedido
    Pedido
    Usuario

 --- PetshopApplication ---
```

### Camadas

#### Controller
Recebe as requisições HTTP e envia respostas ao cliente.

#### Service
Implementa as regras de negócio.

#### Repository
Responsável pela comunicação com o banco de dados.

#### Entity
Representa as tabelas do banco através de entidades JPA.

---

##  Banco de Dados

### Nome do Banco

```sql
petshop_db
```

### Tabela Categoria
![Texto alternativo para a imagem](categoria.png)

### Tabela Produto
![Texto alternativo para a imagem](produto.png)

### Tabela ItensPedido
![Texto alternativo para a imagem](itens.png)

### Tabela Pedido
![Texto alternativo para a imagem](pedido.png)

### Tabela Usuario
![Texto alternativo para a imagem](usuario.png)
### Relacionamento

```text
Categoria (1) -------- (N) Produto

Usuario (1) -------- (N) Pedido

Pedido (1) -------- (N) ItensPedido

Produto (1) -------- (N) ItensPedido
```

### DER Simplificado

USUÁRIO
   │
   └─────── 1:N ─────── PEDIDO
                              │
                              └─────── 1:N ─────── ITEM_PEDIDO
                                                           │
                                                           └─────── N:1 ─────── PRODUTO
                                                                                      │
                                                                                      └─────── N:1 ─────── CATEGORIA

---

##  Como Executar o Projeto

### 1. Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/petshop_db.git
```

### 2. Entrar na Pasta

```bash
cd petshop_db
```

### 3. Criar Banco de Dados

```sql
CREATE DATABASE petshop_db;
```

### 4. Configurar application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/petshop
spring.datasource.username=root
spring.datasource.password=123456

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 5. Instalar Dependências

```bash
mvn clean install
```

### 6. Executar Projeto

```bash
mvn spring-boot:run
```

Ou execute a classe:

```text
PetshopApplication.java
```

### URL da Aplicação

```text
http://localhost:8080
```

---

##  Endpoints da API

### Categorias

#### Listar Categorias

```http
GET /categorias
```

#### Criar Categoria

```http
POST /categorias
```

#### Atualizar Categoria

```http
PUT /categorias/{id}
```

#### Excluir Categoria

```http
DELETE /categorias/{id}
```

---

### Produtos

#### Listar Produtos

```http
GET /produtos
```

#### Buscar Produto por ID

```http
GET /produtos/{id}
```

#### Buscar Produtos por Categoria

```http
GET /produtos/categoria/{idCategoria}
```

#### Criar Produto

```http
POST /produtos?idCategoria={id}
```

#### Atualizar Produto

```http
PUT /produtos/{id}?idCategoria={id}
```

#### Excluir Produto

```http
DELETE /produtos/{id}
```

---

##  Funcionalidades Implementadas

### Categorias

- Cadastro
- Listagem
- Alteração
- Exclusão

### Produtos

- Cadastro
- Listagem
- Alteração
- Exclusão
- Busca por Categoria
- Busca por ID
- Exibição de Estoque
- Exibição de Imagem

### Frontend

- Tela de Categorias
- Tela de Produtos
- Tela de Detalhes do Produto
- Integração com API REST usando Fetch

---

##  Desenvolvedor

**Nome:** Larissa de Queiroz Mariz de Almeida

**Curso:** CT-DEV-2A

**Instituição:** SENAI Santa Rosália, Sorocaba, SP

**E-mail para contato:** <larissa.mariz1a@gmail.com>

**Meu GitHub:** [github](https://github.com/LariQueiroz/novoPetshop.git)


---

##  Licença

Projeto desenvolvido para fins acadêmicos.

[![saythanks](https://img.shields.io/badge/say-thanks-ff69b4.svg)](https://saythanks.io/to/kennethreitz)