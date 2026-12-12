# Lab 07 — Java Classes and Data I/O Streams

This lab explores persistence through buffered byte streams and typed binary streams using a detective-themed case and location tracking application.

```mermaid
flowchart LR
 A[Sherlock object] --> B[Text byte stream]
 A --> C[Typed data stream]
 B --> D[sherlockBytes.txt]
 C --> E[Sherlock.txt]
 D --> F[Read bytes and display]
 E --> G[Read UTF int and doubles]
```

The buffered stream exercise writes a serialized case to SavedFile.txt and reads it back. The location example saves name, age, landmark, latitude and longitude using both textual bytes and primitive data types. The report observes that the text representation is readable while binary values require matching typed reads.

The report repeats the Driver under the Case heading, so the independently identifiable Sherlock implementation is the source example for this portfolio.

[Back to portfolio](../README.md)
