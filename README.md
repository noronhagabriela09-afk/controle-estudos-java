
# Controle de Estudos em Java

Programa de terminal em Java para registrar e acompanhar sessões de estudo. Projeto pessoal de estudos de backend, construído para praticar orientação a objetos, listas e operações de CRUD.

## O que faz

- Cadastra sessões de estudo com tema, data, minutos e anotação
- Lista todas as sessões cadastradas
- Calcula o total de minutos estudados
- Filtra sessões por tema
- Remove uma sessão da lista

## Tecnologias

- Java
- MySQL (versão do mesmo CRUD em SQL, com tabela `sessoes`, consultas com `WHERE`, `SUM` e `GROUP BY`)

## Como executar

1. Abra o projeto no IntelliJ IDEA (ou outra IDE Java)
2. Execute a classe `Main`, dentro da pasta `src`
3. A saída aparece no terminal, com as sessões cadastradas, o total de minutos, o filtro por tema e a remoção

## Estrutura

- `src/SessaoEstudo.java` — classe que representa uma sessão de estudo, com atributos, construtor, getters e `toString`
- `src/Main.java` — ponto de entrada do programa, com a lista de sessões e as operações

## Próximos passos

- Menu interativo no terminal para cadastrar sessões digitando os dados
- Conectar o Java ao MySQL para persistir as sessões no banco
- Evoluir para uma API REST com Spring Boot