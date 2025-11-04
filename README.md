# Guardian Insurance – Backend

### Sistema de gerenciamento de seguros, desenvolvido em **Java 21** com **Spring Boot 3**, incluindo CRUD completo para clientes, apólices, pagamentos e sinistros, com regras de negócio, logging e tratamento de exceções.

---
## Tecnologias

![Java](https://img.shields.io/badge/Java-21-007396?logo=java&logoColor=white)  
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-6DB33F?logo=spring&logoColor=white)  
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14-336791?logo=postgresql&logoColor=white)  
![Lombok](https://img.shields.io/badge/Lombok-1.18-FC4F08?logo=lombok&logoColor=white)  
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?logo=swagger&logoColor=white)  
![SLF4J](https://img.shields.io/badge/Logging-SLF4J-999999)  
![Insomnia](https://img.shields.io/badge/Insomnia-REST-blue?logo=insomnia&logoColor=white)



## Estrutura do projeto
```
src/main/java/br/com/emmanuel/guardian/
├─ controller → endpoints REST
├─ dto → request e response DTOs
├─ enums → enums (StatusApolice, StatusPagamento, etc.)
├─ exception → exceptions customizadas e handler global
├─ model → entidades JPA
├─ repository → interfaces JPA Repository
├─ service → lógica de negócio (impl e interface)
```

---

## Funcionalidades

- **Clientes**: criar, listar, atualizar, deletar.
- **Apólices**: criar, listar, atualizar, deletar, vinculadas a clientes.
- **Pagamentos**: registrar pagamentos de apólices, validação de regras e duplicidade.
- **Sinistros**: registrar sinistros, validação de regras e duplicidade.
- **Logging**: logs informativos e warnings para todas as operações.
- **Tratamento de exceções**: erros claros via `@ControllerAdvice`.
- **Swagger**: documentação interativa das APIs.

---

## Exemplos de Payload

### Criar Cliente
```json
{
  "nome": "João Silva",
  "cpf": "123.456.789-00",
  "email": "joao@email.com",
  "telefone": "11999999999"
}
```

### Criar Apólice
```json
{
  "tipo": "AUTOMOVEL",
  "valorSegurado": 50000.00,
  "franquia": 3000.00,
  "dataInicio": "2025-11-03T00:00:00",
  "dataFim": "2026-11-03T00:00:00",
  "statusApolice": "ATIVA",
  "clienteId": 1
}
```

### Criar Pagamento
```json
{
  "valor": 1500.00,
  "data": "2025-11-05T14:00:00",
  "status": "PENDENTE",
  "apoliceId": 1
}
```

### Criar Sinistro
```json
{
  "tipoSinistro": "ACIDENTE",
  "valorDano": 5000.00,
  "data": "2025-11-06T10:00:00",
  "status": "ABERTO",
  "apoliceId": 1
}
```

## Rodando o projeto

1. Clone o repositório:
```bash
git clone https://github.com/EmmanuelGomesSilva/guardian-insurance-backend.git
cd guardian-insurance-backend
```
2. Configure o PostgreSQL e ajuste o application.properties ou application.yml com suas credenciais:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/guardian
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```
3. Rode o projeto:
```
./mvnw spring-boot:run
```
4. Acesse Swagger UI:
```
http://localhost:8080/swagger-ui/index.html
```

---

## Observações

- Todas as operações seguem **regras de negócio**, como não permitir sinistro para apólice expirada ou pagamento duplicado.
- Estrutura do projeto organizada para **facilitar manutenção e evolução**.
- Código desenvolvido por **Emmanuel Gomes Silva**, pronto para servir como **exemplo profissional de backend em Spring Boot**.
- Logs detalhados foram adicionados para acompanhar o fluxo de criação, atualização e exclusão de registros.
- Tratamento de exceções implementado com `@ControllerAdvice` para respostas claras e consistentes.
