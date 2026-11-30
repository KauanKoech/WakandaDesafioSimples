# ADR 0001: Persistencia somente em Map

- Status: aceito
- Data: 2026-08-12
- Revisado em: 2026-09-08

## Contexto

O desafio avalia Java, armazenamento em `Map`, contratos OpenAPI, validacao,
tratamento de erros e qualidade de codigo. O objetivo e aprender esses conceitos
em pequenos checkpoints. Em 2026-09-08, o estudante retirou a extensao PostgreSQL
do escopo e confirmou que nao ha requisitos de producao ou acesso simultaneo.

## Decisao

A persistencia sera exclusivamente em `Map`, sem segunda fase com banco relacional.
PostgreSQL, JPA, Flyway, Docker e Testcontainers ficam fora do escopo.
A interface de repositorio existente separa as operacoes de armazenamento dos
detalhes do mapa. Manter o estudo limitado ao basico pedido no desafio.

## Alternativas consideradas

- Somente `Map`: escolhida por cumprir o desafio e manter o foco no aprendizado.
- `Map` seguido de PostgreSQL: planejamento anterior, retirado do escopo pelo estudante.

## Consequencias

- Os dados ficam em memoria e sao perdidos ao encerrar a aplicacao.
- Nao adicionar infraestrutura de banco, seguranca avancada ou testes de concorrencia.
- `ConcurrentHashMap` e `AtomicLong` existentes nao tornam concorrencia um requisito.
- Validacao, tratamento de erros e testes do comportamento basico continuam no estudo.

## Condicao de revisao

Revisar somente se o estudante pedir explicitamente uma mudanca de escopo.
