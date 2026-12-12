# Lab 05 — Use Cases and Java Hierarchies

This lab combines software modeling with Java inheritance and interfaces. Library management and restaurant ordering scenarios illustrate actor interactions and system responsibilities.

## Object-oriented hierarchy

```mermaid
classDiagram
 Individual <|-- Avenger
 Avenger <|-- IronMan
 Avenger <|-- Hulk
 Avenger <|-- Thor
 Avenger <|-- BlackWidow
 TechnologicallyAdvanced <|.. IronMan
 SuperStrong <|.. Hulk
 SuperStrong <|.. Thor
 MysticallyPowered <|.. Thor
 HighlyAgile <|.. BlackWidow
```

The abstract Individual class defines common behavior; Avenger extends it, and specialized classes implement capability interfaces. Thor demonstrates implementing multiple interfaces.

## Use case modeling

The library scenario models borrowing, reservation, return and overdue fines. The restaurant scenario models ordering, kitchen preparation, service, payment and sales records.

[Back to portfolio](../README.md)
