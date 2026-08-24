# Sistema de Gestao de Funcionarios

API de estudo para cadastrar, consultar, atualizar e excluir funcionarios.

## Objetivo

O projeto parte de um desafio tecnico que avalia Java, modelagem de uma persistencia
baseada em `Map`, contratos OpenAPI, validacao, tratamento de erros e qualidade de
codigo. A implementacao sera incremental para permitir estudo e revisao em cada etapa.

## Status

- [x] **Checkpoint 1 — Dominio `Funcionario`**: entidade imutavel com guard
  clauses (`NullPointerException` para null, `IllegalArgumentException` para
  vazio/branco/salario invalido), `withId` para atribuicao de id apos salvamento.
  15 testes em `FuncionarioTest`.
- [x] **Checkpoint 2 — Fronteira do repositorio + `infra/memory`**: interface
  `FuncionarioRepository` em `application` (save, findById, findAll, deleteById);
  `FuncionarioMapRepository` em `infra/memory` com `ConcurrentHashMap` e
  `AtomicLong` para geracao de id segura em concorrencia.
- [ ] **Proximo passo**: testes do `FuncionarioMapRepository` (6 testes listados
  no exercicio do checkpoint 2).
- [ ] **Checkpoint 3**: casos de uso do CRUD na camada `application`.

## Stack

| Area | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.1.x |
| API | Spring MVC, Bean Validation e Springdoc OpenAPI 3.1.x |
| Persistencia inicial | `Map` em memoria |
| Build | Maven Wrapper 3.9.16 |
| Testes | JUnit, Mockito e Spring MVC Test |

PostgreSQL, JPA, Flyway, Docker e Testcontainers serao adicionados somente na segunda
fase, como extensao da persistencia obrigatoria em memoria.

## Pre-requisitos

- JDK 21
- Git

Nao e necessario instalar Maven globalmente.

## Executar

No PowerShell:

```powershell
./mvnw.cmd spring-boot:run
```

Quando a API estiver implementada, o Springdoc publicara:

- OpenAPI: `http://localhost:8080/v3/api-docs`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Verificar

```powershell
./mvnw.cmd verify
```

## Arquitetura planejada

O codigo sera organizado pela capacidade de funcionario. O dominio nao dependera de
Spring, HTTP ou persistencia. Uma fronteira de repositorio permitira manter a entrega
obrigatoria em `Map` e acrescentar PostgreSQL/JPA posteriormente.

```text
com.wakanda.desafiosimples/
  funcionario/
    domain/
    application/
    api/
    infra/
      memory/
```

Na segunda fase sera acrescentado `infra/jpa/`, sem substituir nem ocultar a
implementacao em memoria.

## Etapas de estudo

1. Modelar o dominio `Funcionario` e suas invariantes.
2. Definir o repositorio e implementar a persistencia baseada em `Map`.
3. Implementar os casos de uso do CRUD.
4. Expor a API HTTP com DTOs e validacao.
5. Padronizar erros com `ProblemDetail`.
6. Publicar e verificar o contrato OpenAPI.
7. Revisar testes, arquitetura e qualidade.
8. Adicionar PostgreSQL/JPA/Flyway como segunda implementacao.

As decisoes estruturais ficam em [`docs/decisions`](docs/decisions/).
