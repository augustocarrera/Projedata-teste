# Teste Pratico Java - Projedata

Projeto desenvolvido para o teste pratico de programacao.

## Tecnologias

- Java 21
- API padrao do Java (sem bibliotecas externas)

## Estrutura

- src/Pessoa.java
- src/Funcionario.java
- src/Principal.java
- src/App.java

## Requisitos Atendidos

1. Classe Pessoa com nome e data de nascimento.
2. Classe Funcionario herdando Pessoa, com salario e funcao.
3. Classe Principal executando os itens solicitados:

- Insercao de todos os funcionarios na ordem da tabela.
- Remocao do funcionario Joao.
- Impressao de todos os funcionarios com:
	- data no formato dd/MM/yyyy;
	- salario com separador de milhar ponto e decimal virgula.
- Aplicacao de aumento salarial de 10%.
- Agrupamento de funcionarios por funcao em Map.
- Impressao dos funcionarios agrupados por funcao.
- Impressao dos funcionarios aniversariantes dos meses 10 e 12.
- Impressao do funcionario com maior idade (nome e idade).
- Impressao em ordem alfabetica.
- Impressao do total dos salarios.
- Impressao de quantos salarios minimos cada funcionario recebe (salario minimo de R$1212,00).

## Como Compilar e Executar

No terminal, dentro da pasta do projeto:

```powershell
javac -d bin src\*.java
java -cp bin App
```

## Observacoes

- O arquivo Principal.class e os demais .class sao gerados automaticamente pelo compilador Java.
- O codigo fonte para avaliacao esta nos arquivos .java dentro de src.
