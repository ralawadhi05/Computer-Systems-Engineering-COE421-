# Computer Systems Engineering — COE421L

**Java | Object-Oriented Design | Multithreading | Software Design Patterns**

A software engineering laboratory portfolio from the American University of Sharjah (AUS), Fall 2026. The work progresses from Java data structures and object-oriented modeling to concurrency, event-driven systems and interchangeable software behaviors.

## Laboratory portfolio

| Lab | Implementation | Engineering focus |
| --- | --- | --- |
| [02](Lab-02/) | Introduction to Eclipse and Java | Console programs, Scanner, variables, conditions and loops |
| [03](Lab-03/) | Java and requirements | Arrays, collections, object-oriented modeling and requirements |
| [04](Lab-04/) | Arduino and LilyPad | Sensors, actuators, digital and analog interfaces |
| [05](Lab-05/) | Use cases and Java hierarchies | UML, inheritance and capability interfaces |
| [06](Lab-06/) | XBee and accelerometer | ZigBee, ADC acquisition and wireless telemetry |
| [07](Lab-07/) | Java classes and data streams | Buffered file I/O and typed binary persistence |
| [08](Lab-08/) | XBee Java communication | jSSC serial integration and binary status encoding |
| [09](Lab-09/) | Concurrent vault simulation | Runnable, threads, synchronization and shared state |
| [10](Lab-10/) | Observer and Strategy patterns | Interfaces, event notifications and runtime behavior selection |
| [11](Lab-11/) | Software testing | Equivalence classes, boundary analysis, coverage and V-model |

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

## Embedded systems and wireless integration

```mermaid
flowchart LR
    S[Analog sensors] --> A[LilyPad Arduino]
    A --> X[XBee end device]
    X -->|ZigBee| C[XBee coordinator]
    C --> J[Java desktop application]
    J --> U[Console and diagnostics]
```

The hardware laboratories cover sensor acquisition, digital I/O, servo control, wireless serial communication and compact status messages. Java applications connect the embedded system to desktop software through serial communication.

## Data persistence and software quality

The file I/O laboratory explores buffered streams and typed serialization. The testing laboratory applies equivalence partitioning and boundary value analysis to software behavior, linking requirements to systematic verification.

## Requirements engineering

The laboratory work distinguishes functional requirements (what a system must do) from non-functional requirements (how well it must operate). Case studies cover fitness tracking and healthcare appointment systems, including usability, security, reliability, interoperability and scalability.

## Running the Java examples

Use a JDK and compile from the repository root. The Java source examples are organized by lab and package. Compile each independent example separately; selected laboratory pages provide execution commands. Eclipse users can create a Java project and import the corresponding source directory while retaining package names.

## Featured hardware-software project

[Guard the Vault — Arcade Game](https://github.com/ralawadhi05/Guard-The-Vault-Arcade-Game) is the dedicated repository for the course's integrated arcade system, combining Java gameplay, physical controls and microcontroller-based hardware.

## Academic context

Rouda Alawadhi — Computer Engineering, American University of Sharjah. The laboratory reports were submitted jointly with Haleema Saud. The repository covers all ten reports in the supplied archive (Labs 02–11) through technical summaries, original explanatory diagrams and selected source implementations. Source transcriptions have not been independently recompiled. Lab 05 classes were consolidated into one Java file for convenient compilation. Original assessment sheets and student IDs are kept private.
