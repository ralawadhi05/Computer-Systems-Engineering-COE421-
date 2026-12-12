# Lab 03 — Java and Requirements Engineering

This laboratory explores three approaches to modeling data and behavior in Java, followed by functional and non-functional requirements analysis.

## Applications

| Program | Design |
| --- | --- |
| Coffee ordering with arrays | Parallel arrays for coffee, cookie quantity and total bill |
| Coffee ordering with objects | An Order class and ArrayList of customer orders |
| Character model | Abstract Individual base class, Avenger and Civilian subclasses |

```mermaid
classDiagram
    class Order {
        String coffee
        int cookies
        +calculateBill() double
        +toString() String
    }
    class lab3p2 {
        +main(String[] args)
    }
    lab3p2 --> Order : stores in ArrayList
```

The billing calculation combines a fixed coffee price with the quantity of cookies. The character model demonstrates abstract methods, constructor chaining and overridden behavior.

## Requirements engineering

Case studies explore workout tracking, wearable integration and personalized analytics, as well as appointment scheduling, reminders and authorized medical-record access. Quality attributes include security, privacy, reliability, usability, interoperability and availability.

## Run from repository root

```sh
javac -d out Lab-03/src/lab3/*.java Lab-03/src/lab3part2/*.java Lab-03/src/Main.java
java -cp out lab3.lab3q1
java -cp out lab3part2.lab3p2
java -cp out Main
```

[Back to portfolio](../README.md)
