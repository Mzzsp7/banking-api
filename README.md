API REST para simulação de operações bancárias, desenvolvida com Spring Boot seguindo boas práticas de arquitetura em camadas.
 
---

## 📋 Sobre o Projeto

Este projeto simula operações essenciais de um sistema bancário, como criação de contas, depósitos, saques e consulta de histórico de transações. Foi desenvolvido com foco em **organização de código**, **tratamento de exceções** e **boas práticas de API REST**, simulando um ambiente real de desenvolvimento back-end financeiro.
 
---

## ✅ Funcionalidades

- [x] Criar conta bancária
- [x] Listar Contas
- [x] Consultar dados da conta
- [x] Realizar depósito
- [x] Realizar saque (com validação de saldo)
- [x] Consultar histórico de transações
- [x] Validação de saldo insuficiente
- [x] Validação de valores negativos
- [x] Registro automático de depósitos e saques
- [x] Listagem por conta
- [x] Filtro por tipo (DEPOSIT / WITHDRAW)
---

## 🛠️ Tecnologias Utilizadas

| Tecnologia      | Versão | Finalidade                  |
|-----------------|-------|-----------------------------|
| Java            | 17+   | Linguagem principal         |
| Spring Boot     | 3.x   | Framework web               |
| Spring Data JPA | -     | Persistência de dados       |
| Hibernate       | -     | ORM                         |
| MySQL           | 8+    | Banco de dados relacional   |
| Maven           | -     | Gerenciador de dependências |
 
---

## 🏗️ Arquitetura

O projeto segue o padrão de **arquitetura em camadas**, separando responsabilidades de forma clara:

```
src/main/java/com/miguel/bankingapi/
│
├── controller/             # Recebe requisições HTTP e delega para os services
│   ├── AccountController
│   └── TransactionController
│
├── dto/                    # Objetos de transferência de dados (entrada e saída)
│   ├── AccountResponse
│   └── CreateAccountRequest
│
├── entity/     # Entidades JPA mapeadas para o banco de dados
│   ├── Account
│   └── Transaction
│
├── exception/              # Tratamento centralizado de erros
│   ├── BusinessException
│   ├── ErrorResponse
│   └── GlobalExceptionHandler
│
├── repository/             # Interfaces de acesso ao banco (Spring Data JPA)
│   ├── AccountRepository
│   └── TransactionRepository
│
└── service/                # Regras de negócio
    ├── AccountService
    └── TransactionService
```

**Por que essa estrutura?**
- `Controller` não conhece o banco — só chama o `Service`
- `Service` centraliza as regras de negócio e retorna `DTOs`
- `DTOs` evitam expor entidades diretamente, desacoplando a API do banco
- `GlobalExceptionHandler` centraliza todos os erros, evitando `try/catch` espalhados pelo código
---

## 📡 Endpoints da API

### Contas

| Método | Endpoint | Descrição        |  |
|---|---|------------------|---|
| `POST` | `/accounts` | Criar nova conta | 
| `GET` | `/accounts` | listar contas    | 

### Transações

| Método | Endpoint | Descrição |  |
|--------|---|---|---|
| `PUTT` | `/accounts/{id}/deposit?value=100` | Realizar depósito |
| `PUT`  | `/accounts/{id}/withdraw?value=50` | Realizar saque |
| `GET`  | `/transactions/{accountId}` | Histórico de transações |

### Exemplos de requisição

**Criar conta:**
```json
POST /accounts
{
  "ownerName": "Miguel"
}
```

**Resposta:**
```json
{
  "id": 1,
  "ownerName": "Miguel",
  "balance": 0.00
}
```

**Depósito:**
```json
POST /accounts/1/deposit
{
  "amount": 500.00
}
```

**Saque com saldo insuficiente (erro tratado):**
```json
{
  "status": 400,
  "message": "Saldo insuficiente",
  "timestamp": "2025-01-01T10:05:00"
}
```
 
---

## 🚀 Como Rodar Localmente

### Pré-requisitos

- Java 17 ou superior
- Maven 3.8+
- MySQL instalado e rodando
- Git
### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/banking-api.git
 
# 2. Entre na pasta do projeto
cd banking-api
 
# 3. Build com Maven
mvn clean install
 
# 4. Rode a aplicação
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 🧪 Testando com curl

```bash
# Criar conta
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{"ownerName": "Miguel"}'
 
# Depositar R$ 500,00
curl -X PUT "http://localhost:8080/accounts/1/deposit?value=500" \
 
# Sacar R$ 200,00
curl -X PUT "http://localhost:8080/accounts/1/withdraw?value=200"
 
# Ver histórico
curl http://localhost:8080/transactions/1
```
 
---

## 💡 Decisões Técnicas

**DTOs em vez de Entidades na resposta**
Entidades JPA nunca são expostas diretamente na API. O uso de DTOs evita vazamento de dados sensíveis e desacopla o contrato da API do modelo de persistência.

**GlobalExceptionHandler com @ControllerAdvice**
Centraliza o tratamento de erros em um único lugar, retornando respostas padronizadas com `status`, `message` e `timestamp` — sem `try/catch` espalhados pelos controllers.

**BusinessException customizada**
Uma exceção de domínio própria (`BusinessException`) é utilizada para representar erros de regra de negócio (ex: saldo insuficiente) de erros de sistema, facilitando o mapeamento para status HTTP corretos (400 Bad Request).
 
---

## 📈 Próximos Passos

- [ ] Autenticação com Spring Security + JWT
- [ ] Transferência entre contas
- [ ] Testes unitários
- [ ] Documentação com Swagger/OpenAPI
- [ ] Deploy
---

## 👨‍💻 Autor

Feito com dedicação por **[José Miguel]**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/jos%C3%A9-miguel-878005367/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Mzzsp7)
 
---

⭐ Se esse projeto te ajudou de alguma forma, deixa uma estrela no repositório!