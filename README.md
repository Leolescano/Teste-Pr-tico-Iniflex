# Teste Prático - Iniflex

## Candidato
Leonardo Lescano

## Descrição
Este projeto é uma solução para o teste prático de programação da Iniflex. O objetivo é criar um sistema em Java para gerenciar uma lista de funcionários, realizando diversas operações como inserção, remoção, atualização de salários, agrupamento por função e impressão de relatórios.

## Requisitos

### 1. Classe Pessoa
- Atributos:
    - `nome` (String)
    - `dataNascimento` (LocalDate)

### 2. Classe Funcionário
- Herda da classe `Pessoa`.
- Atributos:
    - `salario` (BigDecimal)
    - `funcao` (String)

### 3. Classe Principal
- Executa as seguintes ações:
    - **3.1:** Inserir todos os funcionários da tabela.
    - **3.2:** Remover o funcionário "João" da lista.
    - **3.3:** Imprimir todos os funcionários com as seguintes formatações:
        - Data: `dd/mm/aaaa`
        - Valor numérico: separador de milhar com ponto e decimal com vírgula.
    - **3.4:** Aumentar o salário de todos os funcionários em 10%.
    - **3.5:** Agrupar os funcionários por função em um `MAP`.
    - **3.6:** Imprimir os funcionários agrupados por função.
    - **3.8:** Imprimir os funcionários que fazem aniversário nos meses 10 e 12.
    - **3.9:** Imprimir o funcionário com a maior idade (nome e idade).
    - **3.10:** Imprimir a lista de funcionários em ordem alfabética.
    - **3.11:** Imprimir o total dos salários dos funcionários.
    - **3.12:** Imprimir quantos salários mínimos cada funcionário ganha (salário mínimo: R$1212.00).
