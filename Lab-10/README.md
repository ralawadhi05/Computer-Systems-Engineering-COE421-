# Lab 10 — Observer and Strategy Design Patterns

Two Java applications explore event-driven architecture and interchangeable runtime behavior.

## Observer pattern

The subject, Eren, runs on a separate thread and periodically transforms, consuming five energy units per transformation. Registered observers receive the updated energy through the ErenObserver interface. Friend, Titan and TeamLeader provide distinct responses; UI centralizes console messages.

```mermaid
sequenceDiagram
    participant E as Eren
    participant F as Friend
    participant T as Titan
    participant L as TeamLeader
    E->>E: Transform and update energy
    E->>F: update(energy)
    E->>T: update(energy)
    E->>L: update(energy)
    E->>E: Revert to human form
```

## Strategy pattern

Chandler holds a Humor strategy and selects among three implementations every three seconds. Each implementation encapsulates its own behavior, illustrating composition and delegation rather than a long conditional inside the context.

| Strategy | Responsibility |
| --- | --- |
| SarcasmHumor | Sarcastic response |
| WitHumor | Witty response |
| SelfDeprecationHumor | Self-deprecating response |

## Run from repository root

```sh
javac -d out Lab-10/src/lab10/*.java Lab-10/src/lab10p3/*.java
java -cp out lab10.Driver
java -cp out lab10p3.Driver
```

The Observer demonstration runs until the energy is depleted. The Strategy demonstration continuously selects behaviors; stop it with Ctrl+C. The examples illustrate the design patterns; production thread lifecycle and concurrent observer registration would require additional synchronization.

[Back to portfolio](../README.md)
