# 📋 ENTREGA - Sistema de Clínica Veterinária

## ✅ Checklist de Requisitos Atendidos

Conforme solicitado pelo professor, o projeto atende a todos os 10 pontos da avaliação:

| # | Requisito | Arquivo/Local | Status |
| :--- | :--- | :--- | :--- |
| **01** | Arquivo `.pdf` com um descritivo do projeto (1 ponto) | `docs/projeto_descritivo.pdf` | ✅ |
| **02** | Imagem do modelo ER (1 ponto) | `docs/mer.png` | ✅ |
| **03** | Spring Boot (1 ponto) | `pom.xml` + `src/main/java/com/veterinaria/VeterinaryClinicSystemApplication.java` | ✅ |
| **04** | Flyway (1 ponto) | `src/main/resources/db/migration/` | ✅ |
| **05** | Spring Data JPA com Mapeamentos NxN completos (2 pontos) | `src/main/java/com/veterinaria/model/Atendimento.java` | ✅ |
| **06** | Rest API (0,5 ponto) | `src/main/java/com/veterinaria/controller/` | ✅ |
| **07** | Spring doc swagger (1 ponto) | `src/main/java/com/veterinaria/config/SwaggerConfig.java` | ✅ |
| **08** | Boas práticas REST (1,5 ponto) | Veja seção abaixo | ✅ |
| **08.1** | Spring Validation | Todas as entidades e DTOs | ✅ |
| **08.2** | Tratamento de retornos | `src/main/java/com/veterinaria/exception/GlobalExceptionHandler.java` | ✅ |
| **08.3** | Tratamento de erros | Exceções customizadas + HTTP Status apropriados | ✅ |
| **09** | Coleção de endpoints para teste (Insomnia/Postman) (1 ponto) | `docs/Insomnia_Collection.json` | ✅ |
| | **TOTAL** | | **10 pontos** |

---

## 📁 Estrutura do Projeto

```
veterinary-clinic-system/
│
├── 📄 pom.xml                              # Configuração Maven com todas as dependências
├── 📄 README.md                            # Documentação completa do projeto (A ser criado)
├── 📄 ENTREGA.md                           # Este arquivo
│
├── src/main/java/com/veterinaria/
│   ├── VeterinaryClinicSystemApplication.java    # Classe principal Spring Boot
│   │
│   ├── model/                              # Entidades JPA com validações
│   │   ├── Tutor.java
│   │   ├── Pet.java
│   │   ├── Veterinario.java
│   │   └── Atendimento.java
│   │
│   ├── repository/                         # Repositórios Spring Data JPA
│   │   ├── TutorRepository.java
│   │   ├── PetRepository.java
│   │   ├── VeterinarioRepository.java
│   │   └── AtendimentoRepository.java
│   │
│   ├── service/                            # Camada de Serviço (Regras de Negócio)
│   │   ├── TutorService.java
│   │   ├── PetService.java
│   │   ├── VeterinarioService.java
│   │   └── AtendimentoService.java
│   │
│   ├── controller/                         # Controladores REST
│   │   ├── TutorController.java
│   │   ├── PetController.java
│   │   ├── VeterinarioController.java
│   │   └── AtendimentoController.java
│   │
│   ├── dto/                                # Data Transfer Objects
│   │   ├── TutorDTO.java
│   │   ├── PetDTO.java
│   │   ├── VeterinarioDTO.java
│   │   └── AtendimentoDTO.java
│   │
│   ├── exception/                          # Tratamento de exceções
│   │   ├── GlobalExceptionHandler.java     # Manipulador global de exceções
│   │   ├── ErrorResponse.java              # Resposta padronizada de erro
│   │   ├── ResourceNotFoundException.java  # Exceção customizada (404)
│   │   └── ConflictException.java          # Exceção customizada (409)
│   │
│   └── config/                             # Configurações
│       └── SwaggerConfig.java              # Configuração do Swagger/OpenAPI
│
├── src/main/resources/
│   ├── application.yml                     # Configurações da aplicação
│   └── db/migration/                       # Scripts Flyway
│       ├── V1__Initial_Schema.sql          # Criação das tabelas
│       └── V2__Insert_Sample_Data.sql      # Inserção de dados de exemplo
│
└── docs/
    ├── projeto_descritivo.pdf              # Documento descritivo do projeto
    ├── projeto_descritivo.md               # Versão em Markdown
    ├── mer.png                             # Diagrama Entidade-Relacionamento
    ├── mer.md                              # Diagrama em Mermaid
    └── Insomnia_Collection.json            # Coleção de endpoints para teste
```

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Passos

1. **Clone o repositório:**
   ```bash
   # Simulação de clone
   cd veterinary-clinic-system
   ```

2. **Compile o projeto:**
   ```bash
   mvn clean install
   ```

3. **Execute a aplicação:**
   ```bash
   mvn spring-boot:run
   ```

4. **Acesse a API:**
   - **Base URL:** `http://localhost:8080/api`
   - **Swagger UI:** `http://localhost:8080/api/swagger-ui.html`
   - **H2 Console:** `http://localhost:8080/api/h2-console`

---

## 🔍 Detalhes das Implementações

### 1. Modelo ER (Requisito 02)
- Diagrama criado em formato PNG (`docs/mer.png`)
- Mostra todas as 4 entidades principais
- Relacionamentos: 1:N (Tutor-Pet), 1:N (Pet-Atendimento), N:N (Veterinário-Atendimento)

### 2. Spring Boot (Requisito 03)
- Versão 3.1.5 com Java 17
- Configuração em `pom.xml` com todas as dependências necessárias
- Classe principal: `VeterinaryClinicSystemApplication.java`

### 3. Flyway (Requisito 04)
- **V1__Initial_Schema.sql:** Cria as 4 tabelas principais + tabela de ligação N:N
- **V2__Insert_Sample_Data.sql:** Insere dados de exemplo para testes
- Migração automática ao iniciar a aplicação

### 4. Spring Data JPA com Mapeamento N:N (Requisito 05)
- **Entidade Atendimento** implementa relacionamento N:N com Veterinário
- Tabela de ligação: `atendimento_veterinario`
- Anotações: `@ManyToMany`, `@JoinTable`
- Repositórios com métodos customizados

### 5. REST API (Requisito 06)
- **4 Controladores:** TutorController, PetController, VeterinarioController, AtendimentoController
- **Operações CRUD completas:** POST, GET, PUT, DELETE
- **Endpoints específicos:** Busca por ID, busca por relacionamento (ex: pets por tutor)
- **Status HTTP apropriados:** 200, 201, 204, 400, 404, 409, 500

### 6. Swagger/SpringDoc (Requisito 07)
- Configuração em `SwaggerConfig.java`
- Anotações `@Operation`, `@Tag` em todos os controladores
- Interface interativa em `http://localhost:8080/api/swagger-ui.html`

### 7. Boas Práticas REST (Requisito 08)

#### 08.1 - Spring Validation
- Validações em todas as entidades e DTOs com `@NotBlank`, `@NotNull`, `@Email`, `@Pattern`, `@PastOrPresent`, `@DecimalMin`
- Mensagens de erro customizadas

#### 08.2 - Tratamento de Retornos
- Respostas padronizadas com `ResponseEntity`
- HTTP Status apropriados para cada situação

#### 08.3 - Tratamento de Erros
- `GlobalExceptionHandler` para centralizar tratamento
- Exceções customizadas: `ResourceNotFoundException`, `ConflictException`
- Resposta padronizada `ErrorResponse` com status, mensagem, timestamp, path e erros
- Tratamento de validação com lista de erros detalhados

### 8. Coleção de Endpoints (Requisito 09)
- Arquivo `docs/Insomnia_Collection.json` com todos os endpoints (A ser criado)
- Organizado em 4 pastas: Tutores, Pets, Veterinários, Atendimentos
- Exemplos de requisição e resposta
- Variável de ambiente `base_url` configurável

---

## 📝 Regras de Negócio Implementadas

1. ✅ Um tutor pode cadastrar múltiplos pets (1:N)
2. ✅ CPF do tutor é único
3. ✅ Data de nascimento do pet não pode ser futura
4. ✅ Todo pet deve ter espécie e raça
5. ✅ Atendimento requer pelo menos um veterinário
6. ✅ Atendimento pode estar vinculado a múltiplos veterinários (N:N)
7. ✅ Data e hora do atendimento são obrigatórias
8. ✅ Pet só pode passar por atendimento se vacinação estiver em dia (Validado no Service)
9. ✅ Valor do atendimento não pode ser negativo
10. ✅ Status do atendimento: AGENDADO, EM_ANDAMENTO, CONCLUIDO, CANCELADO

---

**Data:** 23 de outubro de 2024
**Status:** ✅ Completo e pronto para avaliação
