# Gerenciamento de Memória e Recursividade

**Trabalho de Estruturas de Dados 2 — Unipê — Prof. Ed**
**Integrantes:** Joao Vitor Dias e Miguel da Silva Dias
**Vídeo:** 

## Sobre o tema
Demonstração prática em Java de:
- **Call stack** (pilha de chamadas): como cada chamada recursiva empilha um *stack frame*.
- **Heap vs. Stack**: onde ficam primitivos, referências e objetos.
- **Recursividade**: caso base, caso recursivo, `StackOverflowError`, memoização e comparação com iteração.

## Estrutura
```
src/
├── Main.java             # menu interativo da demonstração
├── Recursividade.java    # fatorial, Fibonacci, soma, inverter, potência, busca binária, Hanói
├── PilhaDeChamadas.java  # raio-X da call stack e StackOverflowError
└── HeapVsStack.java      # passagem por valor, referências, heap e Garbage Collector
```

## Como compilar e executar
Requisito: **JDK 17 ou superior** (`javac -version` para conferir).

```bash
# 1) clonar o repositório
git clone https://github.com/JV-433/Gerenciamento-De-Memoria-E-Recursividade.git
cd Gerenciamento-De-Memoria-E-Recursividade

# 2) compilar
javac -d out src/*.java

# 3) executar
java -cp out Main
```

> No Windows, se os acentos aparecerem errados, rode `chcp 65001` antes de executar.

## O que cada opção do menu mostra
| Opção | Demonstra |
|---|---|
| 1 | Fatorial empilhando e desempilhando, com indentação por profundidade |
| 2 | Frames reais da JVM naquele instante |
| 3 | `StackOverflowError` por recursão sem caso base |
| 4 | Primitivo vs. objeto, referências, uso de heap e Garbage Collector |
| 5 | Fibonacci(40): ~331 milhões de chamadas vs. 79 com memoização |
| 6 | Recursivo vs. iterativo |
| 7 | Soma de array, inverter string, potência rápida, busca binária, Torre de Hanói |

## Complexidades
| Algoritmo | Tempo | Espaço (pilha) |
|---|---|---|
| Fatorial recursivo | O(n) | O(n) |
| Fatorial iterativo | O(n) | O(1) |
| Fibonacci ingênuo | O(2^n) | O(n) |
| Fibonacci memoizado | O(n) | O(n) |
| Potência rápida | O(log n) | O(log n) |
| Busca binária recursiva | O(log n) | O(log n) |
| Torre de Hanói | O(2^n) | O(n) |
