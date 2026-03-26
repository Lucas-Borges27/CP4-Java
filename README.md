# 🛍️ Produtos-MS - Microsserviço de Gestão de Produtos

> **CP1 - Java Advanced**  
> Microsserviço para gerenciamento de catálogo de produtos com autenticação OAuth2 via GitHub e controle de acesso baseado em roles.

---

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura](#arquitetura)
- [Pré-requisitos](#pré-requisitos)
- [Configuração do Ambiente](#configuração-do-ambiente)
- [Como Executar](#como-executar)
- [Funcionalidades](#funcionalidades)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Segurança e Controle de Acesso](#segurança-e-controle-de-acesso)
- [Internacionalização](#internacionalização)
- [Banco de Dados](#banco-de-dados)

---

## 🎯 Sobre o Projeto

O **produtos-ms** é um microsserviço desenvolvido em Spring Boot para gestão de produtos comercializáveis. Ele faz parte de um ecossistema de microsserviços e segue os mesmos padrões arquiteturais do `vendas-ms`.

### Características Principais

- ✅ CRUD completo de produtos
- ✅ Autenticação OAuth2 com GitHub
- ✅ Controle de acesso baseado em roles (RBAC)
- ✅ Internacionalização (PT-BR e EN)
- ✅ Migrations com Flyway
- ✅ Interface responsiva com Thymeleaf e Tailwind CSS

---

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.x**
  - Spring Web
  - Spring Data JPA
  - Spring Security
  - Spring OAuth2 Client
- **Thymeleaf** (Template Engine)
- **MySQL 8.0** (Banco de dados)
- **Flyway** (Migrations)
- **Docker & Docker Compose**
- **Maven** (Gerenciamento de dependências)
- **Tailwind CSS** (Estilização)

---

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas:

```
┌─────────────────────────────────────┐
│         Camada de Apresentação      │
│    (Controllers + Thymeleaf Views)  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│         Camada de Serviço           │
│    (Business Logic + DTOs)          │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│      Camada de Persistência         │
│    (Repositories + Entities)        │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│         Banco de Dados MySQL        │
└─────────────────────────────────────┘
```

### Padrões Implementados

- **DTO Pattern**: Transferência de dados entre camadas
- **Repository Pattern**: Abstração de acesso a dados
- **Service Layer**: Lógica de negócio isolada
- **Dependency Injection**: Inversão de controle via Spring
- **PRG Pattern**: Post-Redirect-Get para evitar resubmissão de formulários

---

## 📦 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- **Java 17 ou superior**
- **Docker** e **Docker Compose**
- **Maven** (ou use o wrapper `./mvnw` incluído)
- **Git**
- Conta no **GitHub** (para autenticação OAuth2)

---

## ⚙️ Configuração do Ambiente

### 1. Configurar OAuth2 do GitHub

1. Acesse [GitHub Developer Settings](https://github.com/settings/developers)
2. Clique em **"New OAuth App"**
3. Preencha os dados:
   - **Application name**: `produtos-ms-local`
   - **Homepage URL**: `http://localhost:8080`
   - **Authorization callback URL**: `http://localhost:8080/login/oauth2/code/github`
4. Anote o **Client ID** e **Client Secret**

### 2. Configurar Variáveis de Ambiente

Crie um arquivo `application-local.properties` em `src/main/resources/`:

```properties
# OAuth2 GitHub
spring.security.oauth2.client.registration.github.client-id=SEU_CLIENT_ID_AQUI
spring.security.oauth2.client.registration.github.client-secret=SEU_CLIENT_SECRET_AQUI
```

**OU** configure via variáveis de ambiente:

```bash
export OAUTH_PRODUTOS_MS_CLIENT_ID_GIT=seu_client_id
export OAUTH_PRODUTOS_MS_SECRET_ID_GIT=seu_client_secret
```

### 3. Configurar Usuário Admin

Edite o arquivo `src/main/resources/db/migration/V3__seed_admin_user.sql`:

```sql
insert ignore into usuario(login) values('SEU_USERNAME_GITHUB');
insert ignore into usuarios_roles(login, role) values ('SEU_USERNAME_GITHUB', 'ROLE_PRODUTO');
```

---

## 🚀 Como Executar

### 1. Subir o Banco de Dados

```bash
cd produtos-ms
docker compose up -d
```

Isso iniciará um container MySQL na porta **3307**.

### 2. Compilar o Projeto

```bash
./mvnw clean install
```

### 3. Executar a Aplicação

```bash
./mvnw spring-boot:run
```

Ou com profile local:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

### 4. Acessar a Aplicação

Abra o navegador em: **http://localhost:8080**

Você será redirecionado para autenticação do GitHub.

---

## 🎨 Funcionalidades

### 📋 Listagem de Produtos

- Visualize todos os produtos cadastrados em uma tabela
- Exibe: código, nome, categoria e preço
- Mensagem informativa quando não há produtos
- Acesso: **Qualquer usuário autenticado**

### ➕ Cadastro de Produtos

- Formulário para criar novos produtos
- Campos: nome, descrição, preço e categoria
- Código UUID gerado automaticamente no fluxo de criação
- Acesso: **Apenas usuários com role PRODUTO**

### ✏️ Edição de Produtos

- Mesmo formulário do cadastro
- Busca produto existente ou cria novo (padrão "buscar ou criar")
- Acesso: **Apenas usuários com role PRODUTO**

### 🗑️ Exclusão de Produtos

- Confirmação via JavaScript antes de excluir
- Exclusão permanente do banco de dados
- Acesso: **Apenas usuários com role PRODUTO**

### 🌍 Troca de Idioma

- Suporte para Português (PT-BR) e Inglês (EN)
- Troca dinâmica via navbar
- Todos os textos internacionalizados

---

## 📁 Estrutura do Projeto

```
produtos-ms/
├── src/
│   ├── main/
│   │   ├── java/br/com/fiap/produtosms/
│   │   │   ├── configs/              # Configurações (Security, Web)
│   │   │   ├── controller/           # Controllers MVC
│   │   │   ├── dto/                  # Data Transfer Objects
│   │   │   ├── entities/             # Entidades JPA
│   │   │   ├── repositories/         # Repositories Spring Data
│   │   │   ├── service/              # Camada de serviço
│   │   │   └── utils/                # Utilitários
│   │   └── resources/
│   │       ├── db/migration/         # Scripts Flyway
│   │       ├── static/               # Arquivos estáticos (JS)
│   │       ├── templates/            # Views Thymeleaf
│   │       ├── application.properties
│   │       ├── messages.properties   # Textos PT-BR
│   │       └── messages_en.properties # Textos EN
│   └── test/                         # Testes
├── compose.yaml                      # Docker Compose
├── pom.xml                          # Dependências Maven
└── README.md                        # Este arquivo
```

---

## 🔐 Segurança e Controle de Acesso

### Autenticação

- **OAuth2** com GitHub
- Usuário autenticado automaticamente após login
- Dados do usuário (username e avatar) injetados nas views

### Autorização (Roles)

| Rota | Acesso Necessário |
|------|-------------------|
| `GET /produtos` | Qualquer usuário autenticado |
| `GET /produtos/novo` | Role `PRODUTO` |
| `GET /produtos/detalhe/{codigo}` | Role `PRODUTO` |
| `POST /produtos/salvar` | Role `PRODUTO` |
| `POST /produtos/excluir` | Role `PRODUTO` |

### Gerenciamento de Roles

As roles são gerenciadas diretamente no banco de dados:

```sql
-- Adicionar role PRODUTO a um usuário
INSERT INTO usuarios_roles(login, role) 
VALUES ('username_github', 'ROLE_PRODUTO');
```

### Página de Acesso Negado

Usuários sem permissão são redirecionados para `/403` com mensagem amigável.

---

## 🌍 Internacionalização

O sistema suporta múltiplos idiomas através de arquivos de propriedades:

- **Português**: `messages.properties`
- **Inglês**: `messages_en.properties`

### Trocar Idioma

Clique nos botões **PT** ou **EN** na navbar.

### Adicionar Novo Idioma

1. Crie arquivo `messages_{locale}.properties`
2. Traduza todas as chaves existentes
3. O sistema detectará automaticamente

---

## 💾 Banco de Dados

### Estrutura

#### Tabela: `produto`

| Campo | Tipo | Descrição |
|-------|------|-----------|
| codigo | BINARY(16) | UUID - Chave primária |
| nome | VARCHAR(255) | Nome do produto |
| descricao | VARCHAR(255) | Descrição detalhada |
| preco | DECIMAL(10,2) | Preço unitário |
| categoria | VARCHAR(255) | Categoria do produto |

#### Tabela: `usuario`

| Campo | Tipo | Descrição |
|-------|------|-----------|
| login | VARCHAR(255) | Username GitHub - PK |

#### Tabela: `usuarios_roles`

| Campo | Tipo | Descrição |
|-------|------|-----------|
| login | VARCHAR(255) | FK para usuario |
| role | VARCHAR(255) | Nome da role |

### Migrations

As migrations são executadas automaticamente pelo Flyway na inicialização:

1. **V1__create_usuario.sql** - Cria tabelas de usuário e roles
2. **V2__create_produto.sql** - Cria tabela de produtos
3. **V3__seed_admin_user.sql** - Insere usuário admin inicial

### Acessar o Banco

```bash
docker exec -it produtos-ms-mysql-1 mysql -uroot -proot produtosdb
```

---

## 🧪 Testando a Aplicação

### Cenário 1: Usuário SEM role PRODUTO

1. Faça login com GitHub
2. Acesse `/produtos` - ✅ Deve funcionar
3. Tente acessar `/produtos/novo` - ❌ Redirecionado para 403

### Cenário 2: Usuário COM role PRODUTO

1. Adicione sua role no banco:
   ```sql
   INSERT INTO usuarios_roles(login, role) 
   VALUES ('seu_username', 'ROLE_PRODUTO');
   ```
2. Faça logout e login novamente
3. Acesse `/produtos/novo` - ✅ Deve funcionar
4. Crie, edite e exclua produtos - ✅ Tudo funcionando

---

## 🐛 Troubleshooting

### Erro: "Table 'produtosdb.produto' doesn't exist"

**Solução**: As migrations não foram executadas. Verifique:
- Banco de dados está rodando: `docker ps`
- Configuração do Flyway está correta
- Reinicie a aplicação

### Erro: "OAuth2 authentication failed"

**Solução**: Verifique:
- Client ID e Secret estão corretos
- Callback URL no GitHub está configurada
- Variáveis de ambiente estão definidas

### Erro: "Access Denied (403)"

**Solução**: Seu usuário não tem a role necessária:
```sql
INSERT INTO usuarios_roles(login, role) 
VALUES ('seu_username', 'ROLE_PRODUTO');
```

---

## 📝 Notas Importantes

- ⚠️ **Não commite** credenciais do GitHub no repositório
- ⚠️ Se usar `application-local.properties`, adicione o arquivo ao `.gitignore` antes de commitar
- ⚠️ O banco de dados é **persistente** via Docker volumes
- ⚠️ Para resetar o banco: `docker compose down -v`

---

## 👨‍💻 Desenvolvimento

### Adicionar Nova Funcionalidade

1. Crie a migration em `db/migration/`
2. Atualize a entidade em `entities/`
3. Crie/atualize o DTO em `dto/`
4. Implemente a lógica no Service
5. Adicione rotas no Controller
6. Crie/atualize as views em `templates/`
7. Adicione textos em `messages*.properties`

### Boas Práticas Seguidas

- ✅ Imutabilidade nos DTOs (Java Records)
- ✅ Injeção de dependências via construtor
- ✅ Separação de responsabilidades (camadas)
- ✅ Princípio da inversão de dependência (interfaces)
- ✅ Transações explícitas com `@Transactional`
- ✅ Validações básicas no frontend
- ✅ Padrão PRG para evitar resubmissão

---

## 📚 Referências

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security OAuth2](https://spring.io/guides/tutorials/spring-boot-oauth2/)
- [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- [Flyway Documentation](https://flywaydb.org/documentation/)

---

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos como parte do CP1 de Java Advanced.

---

## ✨ Autor

Desenvolvido seguindo os padrões arquiteturais do curso de Java Advanced - FIAP

**Data de entrega**: 27/03/2026
