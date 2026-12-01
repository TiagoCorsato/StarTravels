# StarTravels

## Requisitos

- **Java 17 ou superior** (JDK). O código usa `switch` com `->`, que não existe no Java 8 nem no 11.

Para conferir a versão instalada:

```
java -version
```

## Como compilar e rodar

Todos os comandos devem ser executados na pasta principal do projeto (a que contém `src`, `bin` e `.vscode`).

Compilar:

```
javac -d bin src/*.java
```

Rodar:

```
java -cp bin src.App
```

A pasta `bin` já vem com o projeto compilado para Java 17. Se você tiver Java 17 ou superior, basta rodar o segundo comando.

## Rodando pelo VS Code

1. Abra a pasta principal do projeto no VS Code (não a pasta `src`).
2. Abra `src/App.java` e clique em **Run**.

Se precisar usar um JDK específico, descomente a linha `java.jdt.ls.java.home` em `.vscode/settings.json` e coloque o caminho do JDK da sua máquina.

## Estrutura

```
src/      código-fonte (pacote src)
bin/      classes compiladas
.vscode/  configuração do VS Code
```
