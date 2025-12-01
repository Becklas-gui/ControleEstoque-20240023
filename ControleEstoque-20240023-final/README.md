# ControleEstoque-20240023 (final)

Versão final com:
- CRUD completo para Categoria, Fornecedor, Produto, Cliente
- Entidade Estoque (1:1)
- Módulo de Vendas com baixa automática de estoque e rollback em caso de insuficiência
- Validações (@Valid) e tratamento global de erros
- data.sql com dados de exemplo

## Rodar
1. Java 17+, Maven
2. mvn clean package
3. mvn spring-boot:run
H2 console: http://localhost:8080/h2-console (jdbc:h2:mem:controle)

## Endpoints principais
- /api/categorias (GET/POST/PUT/DELETE)
- /api/fornecedores (GET/POST/PUT/DELETE)
- /api/produtos (GET/POST/PUT/DELETE)
- /api/clientes (GET/POST/PUT/DELETE)
- /api/vendas (GET/POST)
- /api/estoques (acesso via produto)

## Testes
Use Postman: Body → raw → JSON. Veja exemplos na conversa.

