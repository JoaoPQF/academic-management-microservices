# Academic Management Microservices

## Sobre o projeto

Projeto acadêmico desenvolvido na **Universidade Católica do Salvador (UCSal)**, na disciplina de **Arquitetura de Software**, com o objetivo de aplicar na prática os conceitos de microsserviços e sistemas distribuídos.

O sistema consiste em um back-end de gestão acadêmica voltado ao gerenciamento de professores, instituições de ensino, escolas, disciplinas, disponibilidades e interesses. A aplicação utiliza serviços independentes, APIs REST, roteamento centralizado, descoberta de serviços e autenticação por tokens JWT.

## Tecnologias utilizadas

- Java 25 (versão de referência)
- Spring Boot
- Spring Cloud e Spring Cloud Gateway
- Netflix Eureka
- Spring Security e JWT
- Spring Data JPA e Hibernate
- PostgreSQL
- Maven
- Lombok

## Arquitetura do sistema

```mermaid
flowchart TD
    C[Cliente REST] --> G[API Gateway :8080]
    G --> A[Acadêmico :8081]
    G --> P[Professor :8084]
    G --> D[Disponibilidade :8083]
    G --> I[Interesse :8088]
    G -.-> E[Eureka :8761]
    A -.-> E
    P -.-> E
    D -.-> E
    I -.-> E
    A --> DA[(academico_db)]
    P --> DP[(ms_professor)]
    D --> DD[(disponibilidade_db)]
    I --> DI[(interesse_db)]
```

*Arquitetura lógica do projeto.*
