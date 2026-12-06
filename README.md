# Sistema de Gestao de Funcionarios

API de estudo para cadastrar, consultar, atualizar e excluir funcionarios.

## Objetivo

O projeto parte de um desafio tecnico que avalia Java, modelagem de uma persistencia
baseada em `Map`, contratos OpenAPI, validacao, tratamento de erros e qualidade de
codigo. A implementacao sera incremental para permitir estudo e revisao em cada etapa.
O foco e aprender o basico solicitado, sem requisitos de producao, seguranca avancada
ou acesso simultaneo.

## Status

- [x] **Checkpoint 1 — Dominio `Funcionario`**: entidade imutavel com guard
  clauses (`NullPointerException` para null, `IllegalArgumentException` para
  vazio/branco/salario invalido), `withId` para atribuicao de id apos salvamento.
  15 testes em `FuncionarioTest`.
- [x] **Checkpoint 2 — Fronteira do repositorio + `infra/memory`**: interface
  `FuncionarioRepository` em `application` (save, findById, findAll, deleteById);
  `FuncionarioMapRepository` em `infra/memory` com `ConcurrentHashMap` e
  `AtomicLong` para geracao de id segura em concorrencia.
  7 testes em `FuncionarioMapRepositoryTest`.
- [x] **Checkpoint 3 — Casos de uso**: `FuncionarioService` e `FuncionarioNaoEncontradoException`
  em `application`. 8 testes em `FuncionarioServiceTest`.
- [x] **Checkpoint 4 — API HTTP**: `FuncionarioController` e DTOs com Bean Validation em
  `api`. 7 testes em `FuncionarioControllerTest`.
- [x] **Checkpoint 5 — Erros**: `ApiExceptionHandler` com `ProblemDetail` (400, 404 e 500).
  4 testes novos em `FuncionarioControllerTest`.
- [x] **Checkpoint 6 — Contrato OpenAPI**: anotacoes no controller e `openapi.yaml`.
- [x] **Checkpoint 7 — Revisao final**.

## Stack

| Area | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.1.x |
| API | Spring MVC, Bean Validation e Springdoc OpenAPI 3.1.x |
| Persistencia | `Map` em memoria |
| Build | Maven Wrapper 3.9.16 |
| Testes | JUnit, Mockito e Spring MVC Test |

A persistencia sera somente em `Map`. PostgreSQL, JPA, Flyway, Docker e
Testcontainers estao fora do escopo; nao ha segunda fase planejada.

## Pre-requisitos

- JDK 21
- Git

Nao e necessario instalar Maven globalmente.

## Executar

No PowerShell:

```powershell
./mvnw.cmd spring-boot:run
```

Com a aplicacao rodando:

- OpenAPI: `http://localhost:8080/v3/api-docs`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

O contrato tambem esta salvo em [`openapi.yaml`](openapi.yaml). Ao mudar a API,
gere-o novamente a partir de `http://localhost:8080/v3/api-docs.yaml`.

## Endpoints

| Verbo | URL | Sucesso | Erros |
|---|---|---|---|
| `POST` | `/funcionarios` | 201 | 400 |
| `GET` | `/funcionarios` | 200 | |
| `GET` | `/funcionarios/{id}` | 200 | 400, 404 |
| `PUT` | `/funcionarios/{id}` | 200 | 400, 404 |
| `DELETE` | `/funcionarios/{id}` | 204 | 400, 404 |

Erros seguem o formato `ProblemDetail`. Erros inesperados retornam 500 sem detalhes internos.

## Premissas

O documento do desafio nao define regras de validacao. Foi assumido que:

- todos os campos sao obrigatorios;
- o salario deve ser maior que zero;
- o telefone nao tem formato fixo;
- a atualizacao substitui todos os dados (`PUT`).

## Limitacoes conhecidas

- Os dados ficam em memoria e se perdem ao encerrar a aplicacao.
- No contrato, o salario aparece com `minimum: 0`, mas a API rejeita zero.
- O schema `ProblemDetail` do contrato nao detalha o campo `errors`.

## Verificar

```powershell
./mvnw.cmd verify
```

## Arquitetura

O codigo e organizado pela capacidade de funcionario. O dominio nao depende de
Spring, HTTP ou persistencia. A interface de repositorio existente separa as operacoes
de armazenamento dos detalhes do `Map`.

```text
com.wakanda.desafiosimples/
  funcionario/
    domain/
    application/
    api/
    infra/
      memory/
```

O repositorio atual usa `ConcurrentHashMap` e `AtomicLong`, mas concorrencia nao e
requisito do estudo. Nao serao exigidos mecanismos ou testes adicionais para isso.

As decisoes estruturais ficam em [`docs/decisions`](docs/decisions/).
