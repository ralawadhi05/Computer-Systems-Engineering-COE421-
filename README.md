# Computer Systems Engineering — COE421L

**Java | Object-Oriented Design | Multithreading | Software Design Patterns**

A software engineering laboratory portfolio from the American University of Sharjah (AUS), Fall 2026. The work progresses from Java data structures and object-oriented modeling to concurrency, event-driven systems and interchangeable software behaviors.

## Laboratory portfolio

| Lab | Implementation | Engineering focus |
| --- | --- | --- |
| [03](Lab-03/) | Coffee ordering and character modeling | Arrays, ArrayList, classes, inheritance, abstraction, polymorphism and requirements |
| [09](Lab-09/) | Concurrent vault simulation | Runnable, threads, synchronization and shared state |
| [10](Lab-10/) | Observer and Strategy patterns | Interfaces, event notifications, composition and runtime behavior selection |

## Object-oriented architecture

The character model in Lab 3 uses an abstract parent class and specialized subclasses.

```mermaid
classDiagram
    class Individual {
        <<abstract>>
        #String name
        #int age
        #String gender
        +speak()
        +performAction()
    }
    class Avenger {
        -String power
        +speak()
        +performAction()
    }
    class Civilian {
        +speak()
        +performAction()
    }
    Individual <|-- Avenger
    Individual <|-- Civilian
```

The coffee ordering application also demonstrates the transition from parallel arrays to a collection of Order objects, grouping data and billing behavior into one reusable class.

## Concurrent systems

The vault simulation uses multiple Runnable workers accessing one shared balance through a synchronized method. The balance check and deduction occur within the same critical section.

```mermaid
flowchart LR
    A[Worker 1] --> V[Synchronized Vault.steal]
    B[Worker 2] --> V
    C[Worker 3] --> V
    D[Worker 4] --> V
    V --> E[Shared balance]
```

## Software design patterns

### Observer

The Observer implementation models a subject that notifies registered observers when its energy changes during a transformation. Each observer implements its own response through a common interface.

```mermaid
classDiagram
    class Eren {
        +addObserver()
        +run()
        -notifyObservers()
    }
    class ErenObserver {
        <<interface>>
        +update(int energy)
    }
    Eren --> ErenObserver : notifies
    ErenObserver <|.. Friend
    ErenObserver <|.. Titan
    ErenObserver <|.. TeamLeader
```

### Strategy

The Strategy exercise models interchangeable humor behaviors through a common interface, allowing the context to select a behavior at runtime.

```mermaid
classDiagram
    class Humor {
        <<interface>>
        +makeJoke()
    }
    class Chandler {
        -Humor humor
        +setHumor(Humor humor)
    }
    Chandler --> Humor : delegates
    Humor <|.. SarcasmHumor
    Humor <|.. WitHumor
    Humor <|.. SelfDeprecationHumor
```

## Requirements engineering

The laboratory work distinguishes functional requirements (what a system must do) from non-functional requirements (how well it must operate). Case studies cover fitness tracking and healthcare appointment systems, including usability, security, reliability, interoperability and scalability.

## Running the Java examples

Use a JDK and compile from the repository root. Each laboratory page provides its own commands. Eclipse users can create a Java project and import the corresponding source directory while retaining package names.

## Featured hardware-software project

[Guard the Vault — Arcade Game](https://github.com/ralawadhi05/Guard-The-Vault-Arcade-Game) is the dedicated repository for the course's integrated arcade system, combining Java gameplay, physical controls and microcontroller-based hardware.

## Academic context

Rouda Alawadhi — Computer Engineering, American University of Sharjah. The laboratory reports were submitted jointly with Haleema Saud. The repository presents selected implementations and original explanatory diagrams; source transcriptions have not been independently recompiled. Original assessment sheets and student IDs are kept private.
