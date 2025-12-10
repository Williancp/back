# Sistema de Clínica Veterinária

Este projeto implementa uma API RESTful para gerenciar o cadastro de tutores, pets, veterinários e atendimentos de uma clínica veterinária.

## Tecnologias

- **Backend:** Spring Boot 3.1.5 (Java 17)
- **Banco de Dados:** H2 (em memória)
- **Migração de DB:** Flyway
- **Documentação API:** SpringDoc (Swagger UI)

## Estrutura

O projeto segue a arquitetura em camadas (Controller, Service, Repository) e utiliza JPA para persistência.

## Como Executar

1.  **Pré-requisitos:** Java 17 e Maven.
2.  **Compilar:** `mvn clean install`
3.  **Executar:** `mvn spring-boot:run`

## Acessos

- **API Base:** `http://localhost:8080/api`
- **Swagger UI:** `http://localhost:8080/api/swagger-ui.html`

Para mais detalhes sobre os requisitos e a implementação, consulte o arquivo `ENTREGA.md`.
