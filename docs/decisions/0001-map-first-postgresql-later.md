# ADR 0001: Map primeiro e PostgreSQL como extensao

- Status: aceito
- Data: 2026-08-12

## Contexto

O desafio original avalia explicitamente o design e a implementacao de um `Map` como
banco de dados. O esqueleto inicial havia sido gerado com JPA, PostgreSQL e Flyway para
ampliar o estudo, mas usar apenas banco relacional eliminaria um criterio obrigatorio.

## Decisao

A primeira entrega usara um repositorio em memoria baseado em `Map`. O dominio e os
casos de uso dependerao de uma fronteira de repositorio, nao da implementacao concreta.

PostgreSQL, JPA e Flyway serao adicionados em uma segunda fase como outro adapter de
saida. A implementacao em memoria continuara disponivel e testada para demonstrar o
cumprimento do desafio.

## Alternativas consideradas

- Somente PostgreSQL: melhor para praticar JPA, mas nao cumpre o criterio de `Map`.
- Somente `Map`: cumpre o desafio com menor escopo, mas nao explora persistencia real.
- Dois projetos ou modulos Maven: separa as solucoes, mas adiciona complexidade sem
  beneficio para um CRUD pequeno.

## Consequencias

- A fronteira de repositorio e uma abstracao justificada por duas implementacoes reais.
- A primeira fase inicia sem Docker nem banco de dados.
- A segunda fase deve preservar o comportamento dos casos de uso ao trocar o adapter.
- Configuracao por perfil ou composicao sera definida apenas quando o adapter JPA for
  introduzido.

## Condicao de revisao

Revisar esta decisao se o requisito de persistencia em `Map` for removido ou se o
projeto deixar de ser uma entrega de estudo baseada no desafio original.
