# 🎓 Sistema de Gestão de Cursos

## 🎯 Descrição

O **Sistema de Gestão de Cursos** é uma aplicação backend robusta desenvolvida em Spring Boot que oferece uma solução completa para gerenciamento de cursos online. O sistema permite que professores criem e gerenciem cursos, enquanto alunos podem se matricular e acessar o conteúdo educacional.

### ✨ Diferenciais

- **Arquitetura Modular**: Organização clara por domínios (cursos, usuários, estudantes)
- **Segurança Robusta**: Autenticação JWT com controle de roles (PROFESSOR/ALUNO)
- **Migração de Banco**: Flyway para versionamento de schema
- **Validação Completa**: Validação de dados com Bean Validation
- **Testes Automatizados**: Cobertura de testes com JUnit e Spring Security Test
- **Containerização**: Docker Compose para ambiente de desenvolvimento

## 🚀 Funcionalidades

### 👥 Gestão de Usuários

- Cadastro de usuários (professores e alunos)
- Validação de email e senha
- Controle de roles e permissões

### 📚 Gestão de Cursos

- Criação de cursos por professores
- Definição de título e descrição
- Associação automática com instrutor

### 📖 Gestão de Módulos

- Organização de conteúdo em módulos
- Ordenação sequencial de módulos
- Associação com cursos específicos

### 🎓 Matrículas

- Sistema de matrícula de alunos em cursos
- Controle de relacionamentos aluno-curso
- Validação de matrículas

### 🔐 Autenticação e Autorização

- Autenticação JWT para professores e alunos
- Controle de acesso baseado em roles
- Endpoints protegidos por perfil de usuário

## 🏗️ Arquitetura e Tecnologias

### Stack Tecnológica

| Categoria           | Tecnologia                   | Versão |
| ------------------- | ---------------------------- | ------ |
| **Linguagem**       | Java                         | 17     |
| **Framework**       | Spring Boot                  | 3.5.3  |
| **Banco de Dados**  | PostgreSQL                   | 16.4   |
| **ORM**             | Hibernate/JPA                | -      |
| **Migração**        | Flyway                       | -      |
| **Segurança**       | Spring Security + JWT        | -      |
| **Validação**       | Bean Validation              | -      |
| **Build Tool**      | Maven                        | -      |
| **Testes**          | JUnit + Spring Security Test | -      |
| **Containerização** | Docker Compose               | 3.8    |

### Arquitetura

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Controllers   │    │   Use Cases     │    │   Repositories  │
│                 │    │                 │    │                 │
│ - AuthController│    │ - CreateAuth    │    │ - UserRepository│
│ - CourseController│  │ - CreateCourse  │    │ - CourseRepository│
│ - UserController│    │ - CreateUser    │    │ - ModuleRepository│
│ - StudentController│ │ - CreateEnrollment│  │ - EnrollmentRepository│
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
                    ┌─────────────────┐
                    │   PostgreSQL    │
                    │   Database      │
                    └─────────────────┘
```

## 📋 Pré-requisitos

- **Java 17** ou superior
- **Maven 3.6+**
- **Docker** e **Docker Compose**
- **PostgreSQL 16.4** (opcional, pode usar Docker)

## 🛠️ Instalação

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/gestao_cursos.git
cd gestao_cursos
```

### 2. Configure o ambiente

#### Opção A: Usando Docker (Recomendado)

```bash
# Inicie o banco de dados PostgreSQL
docker-compose up -d postgres

# Aguarde alguns segundos para o banco inicializar
sleep 10
```

#### Opção B: PostgreSQL Local

Se você preferir usar PostgreSQL local:

1. Instale PostgreSQL 16.4
2. Crie um banco de dados: `db_gestao_cursos`
3. Configure as credenciais no `application.properties`

### 3. Execute a aplicação

```bash
# Compile e execute o projeto
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## ⚙️ Configuração

### Variáveis de Ambiente

O projeto utiliza as seguintes configurações padrão:

```properties
# Banco de Dados
spring.datasource.url=jdbc:postgresql://localhost:5432/db_gestao_cursos
spring.datasource.username=admin
spring.datasource.password=admin

# JPA/Hibernate
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Flyway
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
```

### Configurações de Segurança

- **JWT Secret**: Configurado internamente
- **Expiração do Token**: Padrão do Spring Security
- **Roles**: `PROFESSOR` e `ALUNO`

## 🚀 Executando o Projeto

### Desenvolvimento

```bash
# Modo desenvolvimento com hot reload
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Produção

```bash
# Build do projeto
./mvnw clean package

# Executar JAR
java -jar target/gestao_cursos-0.0.1-SNAPSHOT.jar
```
### Padrões Utilizados

- **Clean Architecture**: Separação clara entre camadas (Controllers → Use Cases → Repositories)
- **Use Cases**: Lógica de negócio isolada e reutilizável
- **Repository Pattern**: Acesso a dados abstraído através de interfaces
- **DTO Pattern**: Transferência de dados estruturada entre camadas
- **Exception Handling**: Tratamento centralizado de erros com respostas padronizadas

### Princípios SOLID Aplicados

- **Single Responsibility**: Cada classe tem uma única responsabilidade bem definida
- **Open/Closed**: Sistema extensível através de interfaces sem modificar código existente
- **Liskov Substitution**: Implementações podem ser substituídas sem quebrar o contrato
- **Interface Segregation**: Interfaces específicas para cada necessidade
- **Dependency Inversion**: Dependências de alto nível não dependem de baixo nível

### Sobre o Projeto

Este projeto foi desenvolvido como **projeto de aprendizado** para praticar e consolidar conhecimentos em:
- **Java 17** e **Spring Boot 3.5.3**
- **Clean Architecture** e princípios SOLID
- **Spring Security** com autenticação JWT
- **Testes automatizados** com JUnit e Spring Security Test
- **Boas práticas** de desenvolvimento backend

## 👨‍💻 Autor

**Gustavo Henrique**
