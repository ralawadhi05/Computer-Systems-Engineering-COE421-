# Lab 09 — Multithreading

A concurrent Java simulation in which four workers repeatedly attempt transactions against a shared vault.

## Concurrency design

The Vault class encapsulates a starting balance of 10,000. Its synchronized transaction method checks the balance and deducts funds under the same monitor lock. Each Magician implements Runnable, starts a worker thread and attempts five randomly sized transactions, with a short pause between attempts.

```mermaid
sequenceDiagram
    participant W as Worker thread
    participant V as Vault monitor
    W->>V: steal(name, amount)
    activate V
    alt Sufficient balance
        V->>V: Deduct amount
    else Insufficient balance
        V->>V: Leave balance unchanged
    end
    V-->>W: Print transaction outcome
    deactivate V
```

## Run from repository root

```sh
javac -d out Lab-09/src/lab8/*.java
java -cp out lab8.PortfolioDemo
```

The PortfolioDemo entry point was added for this repository; the original instructor-supplied driver is not redistributed. The source package name lab8 is retained from the lab report.

[Back to portfolio](../README.md)
