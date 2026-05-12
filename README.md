# 🐾 Clínica Vet API

API REST para gerenciamento de uma clínica veterinária, desenvolvida com foco em arquitetura limpa, segurança com JWT, testes automatizados e documentação via Swagger.

---

# 🚀 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- H2 Database
- Swagger / OpenAPI
- Gradle
- JUnit 5
- MockK
- MockMvc

---

# 📂 Estrutura do Projeto

```bash
src/main/java/com/clinicavet
│
├── entity/
│   ├── TutorRequest / TutorResponse
│   ├── PetRequest / PetResponse
│   ├── VetRequest / VetResponse
│   ├── VetPetRequest / VetPetResponse
│   └── ReportRequest / ReportResponse
│
├── enums/
│   ├── Errors
│   ├── PetStatus
│   └── VetSpecialty
│
├── model/
│   ├── TutorModel
│   ├── PetModel
│   ├── VetModel
│   ├── VetPetModel
│   └── ReportModel
│
├── repository/
│   └── Interfaces JpaRepository com queries customizadas
│
├── exception/
│   ├── NotFoundException
│   ├── BadRequestException
│   ├── ConflictException
│   ├── AuthenticationException
│   └── Global ControllerAdvice
│
├── response/
│   ├── ErrorResponse
│   └── FieldErrorResponse
│
├── security/
│   ├── JwtUtil
│   ├── AuthenticationFilter
│   ├── AuthorizationFilter
│   ├── UserDetailsServiceImpl
│   ├── UserTutorDetails
│   └── SecurityConfig
│
├── service/
│   ├── Interfaces
│   └── Implementações de:
│       ├── Tutor
│       ├── Pet
│       ├── Vet
│       ├── VetPet
│       └── Report
│
├── controller/
│   ├── Controllers REST
│   └── SwaggerConfig
│
└── tests/
    ├── Unitários
    └── Integração
```

---

# 🔐 Segurança

A aplicação utiliza autenticação e autorização com JWT (JSON Web Token).

Funcionalidades implementadas:

- Login autenticado
- Geração de token JWT
- Filtros de autenticação e autorização
- Controle de acesso via Spring Security
- Swagger configurado com Bearer Token

---

# 📖 Documentação da API

Após iniciar a aplicação, acesse:

```bash
http://localhost:8080/swagger-ui/index.html
```

---

# 🧪 Testes

## ✅ Testes Unitários

Implementados utilizando:

- JUnit 5
- MockK

### Classes testadas:

```bash
TutorServiceImplTest
PetServiceImplTest
VetServiceImplTest
ReportServiceImplTest
```

---

## ✅ Testes Integrados

Implementados utilizando:

- MockMvc
- Spring Boot Test

### Controllers testados:

```bash
TutorControllerIntegrationTest
PetControllerIntegrationTest
VetControllerIntegrationTest
```

---

# ⚙️ Como Executar o Projeto

## IntelliJ IDEA

1. Descompacte o arquivo ZIP
2. Abra a pasta `clinica-vet` como projeto Gradle
3. O IntelliJ irá baixar automaticamente todas as dependências
4. Execute a aplicação normalmente

---

# 🗄️ Banco de Dados

A aplicação utiliza:

- H2 Database em memória

Console H2:

```bash
http://localhost:8080/h2-console
```

Configuração padrão:

```bash
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password:
```

---

# ▶️ Executando via Terminal

```bash
./gradlew bootRun
```

Ou no Windows:

```bash
gradlew.bat bootRun
```

---

# 📌 Funcionalidades da API

- Cadastro de tutores
- Cadastro de pets
- Cadastro de veterinários
- Relacionamento veterinário ↔ pet
- Geração de relatórios
- Autenticação JWT
- Tratamento global de exceções
- Documentação Swagger
- Testes automatizados

---

# 👨‍💻 Autor

Projeto desenvolvido para fins de estudo e prática com Spring Boot, arquitetura REST e segurança com JWT.
