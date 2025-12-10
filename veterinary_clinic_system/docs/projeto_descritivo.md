# Projeto Individual: Sistema de Clínica Veterinária

## 1. Introdução

Este documento descreve o projeto individual para o desenvolvimento de um **Sistema de Clínica Veterinária** utilizando **Spring Boot**. O objetivo principal é gerenciar de forma eficiente os cadastros de tutores, pets, veterinários e atendimentos, conforme as regras de negócio especificadas.

## 2. Requisitos de Implementação (Checklist do Professor)

| Item | Requisito | Status | Pontuação |
| :--- | :--- | :--- | :--- |
| 01 | Arquivo `.pdf` com um descritivo do projeto | ✅ | 1 ponto |
| 02 | Imagem do modelo ER | ✅ | 1 ponto |
| 03 | Spring Boot | ✅ | 1 ponto |
| 04 | Flyway | ✅ | 1 ponto |
| 05 | Spring Data JPA com Mapeamentos NxN completos | ✅ | 2 pontos |
| 06 | Rest API | ✅ | 0,5 ponto |
| 07 | Spring doc swagger | ✅ | 1 ponto |
| 08 | Boas práticas REST (1,5 ponto) | ✅ | 1,5 ponto |
| 08.1 | Spring Validation | ✅ | |
| 08.2 | Tratamento de retornos | ✅ | |
| 08.3 | Tratamento de erros | ✅ | |
| 09 | Coleção de endpoints para teste (Insomnia/Postman) | ✅ | 1 ponto |
| **Total** | | | **10 pontos** |

## 3. Regras de Negócio e Modelo de Dados

As seguintes regras de negócio foram consideradas para o projeto:

1.  Um tutor pode cadastrar múltiplos pets, mas cada pet pertence a apenas um tutor (Relacionamento **1:N** entre `Tutor` e `Pet`).
2.  O CPF do tutor deve ser **único**.
3.  A data de nascimento do pet **não pode ser futura**.
4.  Todo pet deve ter espécie e raça cadastradas.
5.  Um atendimento só pode ser registrado se houver pelo menos um veterinário vinculado.
6.  Um atendimento pode estar vinculado a mais de um veterinário (Relacionamento **N:N** entre `Atendimento` e `Veterinário`).
7.  O sistema deve registrar data e hora do atendimento **obrigatoriamente**.
8.  O pet só pode passar por atendimento se estiver com **vacinação em dia** (Implementado com campo `vacinacaoEmDia` e validação no Service).
9.  O valor do atendimento **não pode ser negativo**.
10. O status do atendimento deve estar entre: `AGENDADO`, `EM_ANDAMENTO`, `CONCLUIDO` ou `CANCELADO`.

### 3.1. Modelo Entidade-Relacionamento (MER)

O modelo de dados foi projetado com as seguintes entidades e seus relacionamentos:

| Entidade | Atributos Principais | Relacionamentos | Regras de Negócio Aplicadas |
| :--- | :--- | :--- | :--- |
| **Tutor** | `id`, `cpf` (UK), `nome`, `telefone`, `email` | 1:N com `Pet` | CPF único. |
| **Pet** | `id`, `nome`, `data_nascimento`, `especie`, `raca`, `tutor_id` (FK) | N:1 com `Tutor`, 1:N com `Atendimento` | Data de nascimento não futura. Espécie e raça obrigatórias. |
| **Veterinário** | `id`, `crmv` (UK), `nome`, `especialidade` | N:N com `Atendimento` | CRMV único. |
| **Atendimento** | `id`, `data_hora`, `valor`, `status`, `observacoes`, `pet_id` (FK) | N:1 com `Pet`, N:N com `Veterinário` | Data/Hora e Pet obrigatórios. Valor não negativo. Status válido. |
| **Atendimento_Veterinario** | `atendimento_id` (FK), `veterinario_id` (FK) | Tabela de ligação N:N | Chave primária composta. |

A representação visual do MER está disponível na imagem a seguir:

![Diagrama Entidade-Relacionamento (DER)](./mer.png)

## 4. Tecnologias e Ferramentas

O projeto foi desenvolvido com as seguintes tecnologias:

*   **Linguagem:** Java 17
*   **Framework:** Spring Boot 3.1.5
*   **Persistência:** Spring Data JPA
*   **Banco de Dados:** H2 (para desenvolvimento/teste)
*   **Migração de DB:** Flyway
*   **Documentação API:** SpringDoc (Swagger UI)
*   **Testes API:** Insomnia/Postman Collection
