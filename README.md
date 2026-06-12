# Simulador de Escalonamento de Processos com Threads em Java

## Descrição

Este projeto implementa um simulador de escalonamento de processos utilizando programação concorrente em Java. O objetivo é demonstrar conceitos fundamentais de Sistemas Operacionais, como concorrência, sincronização, exclusão mútua, escalonamento de CPU e execução em arquiteturas multicore.

Cada processo é representado por uma thread e compete pelo acesso a uma região crítica compartilhada, simulada por um contador global protegido por mecanismos de sincronização.

---

## Objetivos

O simulador foi desenvolvido para demonstrar:

- Criação e gerenciamento de threads;
- Concorrência entre processos;
- Exclusão mútua em regiões críticas;
- Utilização de semáforos;
- Filas compartilhadas;
- Escalonamento de CPU;
- Execução em múltiplos núcleos;
- Sincronização entre threads.

---

## Algoritmos de Escalonamento Implementados

### FIFO (First In, First Out)

Os processos são executados na mesma ordem em que chegam à fila de prontos.

### SJF (Shortest Job First)

Os processos com menor tempo de execução possuem prioridade na escolha.

Em caso de empate no tempo de execução, o processo com menor tempo de chegada é escolhido primeiro.

---

## Estrutura do Projeto

### Processo

Cada processo possui:

- Identificador (`ID`)
- Tempo de chegada
- Tempo de execução
- Prioridade
- Estado atual

Estados possíveis:

```java
READY
RUNNING
WAITING
FINISHED
```

---

### Núcleo

Representa um núcleo de processamento.

Responsabilidades:

- Verificar disponibilidade;
- Receber processos escalonados;
- Executar processos em uma thread;
- Liberar o semáforo ao término da execução.

---

### Escalonador

Executado em uma thread independente.

Responsável por:

- Monitorar a fila de prontos;
- Selecionar processos;
- Encontrar núcleos livres;
- Encaminhar processos para execução.

Foram implementadas duas versões:

- `EscalonadorFIFO`
- `EscalonadorSJF`

---

### Filas Compartilhadas

O sistema utiliza três filas compartilhadas.

#### Fila de Prontos

Armazena processos aptos para execução.

#### Fila de Espera

Implementada para atender aos requisitos do trabalho.

Na versão atual não é utilizada, pois os processos executam até o final sem bloqueios.

#### Fila de Finalizados

Armazena os processos que concluíram sua execução.

---

### Região Crítica

A região crítica é representada pela classe:

```java
ContadorCritico
```

Todos os processos tentam incrementar o mesmo contador compartilhado.

O acesso é protegido através de:

```java
public synchronized int incrementarValor()
```

garantindo exclusão mútua e evitando condições de corrida.

---

## Funcionamento da Simulação

### Entrada do Usuário

Ao iniciar a aplicação, o usuário informa:

1. Quantidade de processos;
2. Quantidade de núcleos;
3. Algoritmo de escalonamento.

Exemplo:

```text
Quantos processos voce deseja criar?
100

Quantos nucleos voce deseja criar?
8

Que tipo de escalonador deve ser utilizado?
FIFO
```

---

### Criação dos Processos

Cada processo recebe:

- ID único;
- Tempo de chegada;
- Tempo de execução aleatório;
- Prioridade aleatória.

Faixas utilizadas:

| Atributo | Valor |
|-----------|--------|
| Tempo de execução | 5 a 250 |
| Prioridade | 0 a 99 |

---

### Execução

Quando um processo é escalonado:

1. Seu estado muda para `RUNNING`;
2. Incrementa o contador compartilhado durante seu tempo de execução;
3. Aguarda um período proporcional ao seu tempo de execução;
4. Altera seu estado para `FINISHED`;
5. É inserido na fila de finalizados.

---

## Fluxo de Estados

```text
READY
  |
  v
RUNNING
  |
  v
FINISHED
```

---

## Arquitetura do Sistema

```text
                +------------------+
                | Gerador de       |
                | Processos        |
                +--------+---------+
                         |
                         v
                +------------------+
                | Fila READY       |
                +--------+---------+
                         |
                         v
                +------------------+
                | Escalonador      |
                +--------+---------+
                         |
        +----------------+----------------+
        |                                 |
        v                                 v
   +---------+                      +---------+
   | Núcleo  |                      | Núcleo  |
   +----+----+                      +----+----+
        |                                 |
        +----------------+----------------+
                         |
                         v
                +------------------+
                | Processo         |
                +--------+---------+
                         |
                         v
                +------------------+
                | Contador         |
                | Compartilhado    |
                +--------+---------+
                         |
                         v
                +------------------+
                | FINALIZADOS      |
                +------------------+
```

---

## Tecnologias Utilizadas

- Java
- Threads (`Runnable`)
- Semáforos (`Semaphore`)
- BlockingQueue
- LinkedBlockingQueue
- Programação Concorrente

---

## Exemplo de Saída

```text
P0 iniciado.
P1 iniciado.
P2 iniciado.

P0 encerrado apos 50 iteracoes.
FINALIZADOS = 1

P1 encerrado apos 100 iteracoes.
FINALIZADOS = 2

P2 encerrado apos 150 iteracoes.
FINALIZADOS = 3

Resultado final do contador: 300
```

---

## Como Executar

1. Compile o projeto:

```bash
javac *.java
```

2. Execute a aplicação:

```bash
java CchSo
```

3. Informe:
   - Quantidade de processos;
   - Quantidade de núcleos;
   - Algoritmo de escalonamento (`FIFO` ou `SJF`).

---

O projeto foi desenvolvido na IDE NetBeans com Java 11+ e utiliza apenas bibliotecas padrão da linguagem.
