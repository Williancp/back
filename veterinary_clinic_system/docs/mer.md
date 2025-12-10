erDiagram
    TUTOR ||--o{ PET : "possui"
    PET ||--o{ ATENDIMENTO : "recebe"
    VETERINARIO }o--o{ ATENDIMENTO : "participa"

    TUTOR {
        bigint id PK
        varchar cpf UK
        varchar nome
        varchar telefone
        varchar email
    }

    PET {
        bigint id PK
        varchar nome
        date data_nascimento
        varchar especie
        varchar raca
        boolean vacinacao_em_dia
        bigint tutor_id FK
    }

    VETERINARIO {
        bigint id PK
        varchar crmv UK
        varchar nome
        varchar especialidade
    }

    ATENDIMENTO {
        bigint id PK
        timestamp data_hora
        decimal valor
        varchar observacoes
        varchar status
        bigint pet_id FK
    }
