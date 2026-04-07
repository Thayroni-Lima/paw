# Exercício Primeira Prova — Programação Avançada para Web

**Curso:** Ciência da Computação
**Disciplina:** Programação Avançada para Web
**Período Letivo:** 2026.1

---

## Estrutura de Pastas

```
exercicioprimeiraprova/
├── exercicio1/   → Cálculo de compra (sem banco de dados)
├── exercicio2/   → Sistema de biblioteca (Spring Boot + JPA + MySQL)
└── README.md
```

---

## Pré-requisitos

- Java 21 ou superior
- Maven (ou usar a IDE com suporte a Maven)
- MySQL 8.x rodando na porta **3306** *(somente para o Exercício 2)*
- IntelliJ IDEA ou Eclipse (recomendado)

---

## Exercício 1 — Cálculo de Compra

> Utiliza Spring Boot + Thymeleaf (não utiliza banco de dados)

### Como rodar

1. Abra a pasta `exercicioprimeiraprova\exercicio1` na IDE
2. Aguarde o Maven baixar as dependências
3. Execute a classe principal:
   ```
   src/main/java/com/prova/exercicio1/Exercicio1Application.java
   ```
   ou
   ```
   mvn clean spring-boot:run #na raíz do projeto
   ```
4. Acesse no navegador:
   ```
   http://localhost:8080/compra
   ```

### Como usar

- Informe o **código do produto** (1 a 40) e a **quantidade**
- Clique em **Calcular**
- A tabela com Preço Unitário, Preço Total, Desconto e Preço Final aparece na mesma página

---

## Exercício 2 — Sistema de Biblioteca

> Utiliza Spring Boot + Thymeleaf + JPA + MySQL.

### Passo 1 — Criar o banco de dados

Conecte-se ao MySQL e execute:

```sql
CREATE DATABASE biblioteca_db;
```

### Passo 2 — Configurar usuário e senha

Abra o arquivo:

```
exercicioprimeiraprova\exercicio2\src\main\resources\application.properties
```

Ajuste as linhas abaixo com as credenciais do seu MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca_db?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```

> A tabela `livros` é criada automaticamente pelo Hibernate ao subir a aplicação. Não é necessário rodar nenhum script SQL.

### Passo 3 — Rodar o projeto

1. Abra a pasta `exercicioprimeiraprova\exercicio2` na IDE
2. Aguarde o Maven baixar as dependências
3. Execute a classe principal:
   ```
   src/main/java/com/prova/exercicio2/Exercicio2Application.java
   ```
4. Acesse no navegador:
   ```
   http://localhost:8080/livros
   ```

### Rotas disponíveis

| URL | Descrição |
|-----|-----------|
| `http://localhost:8080/livros` | Redireciona para a listagem |
| `http://localhost:8080/livros/cadastrar` | Formulário de cadastro de livro |
| `http://localhost:8080/livros/listar` | Lista todos os livros cadastrados |

---

## Observação

Os dois projetos utilizam a **porta 8080**. Rode um de cada vez, ou altere a porta de um deles em seu `application.properties`:

```properties
server.port=8081
```
