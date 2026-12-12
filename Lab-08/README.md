# Lab 08 — XBee Java Communication

The laboratory integrates a LilyPad Arduino, XBee modules and an Eclipse Java application using the jSSC serial library.

## Communication pipeline

```mermaid
flowchart LR
 A[Java console] <-->|jSSC serial| B[XBee coordinator]
 B <-->|ZigBee| C[XBee end device]
 C <-->|SoftwareSerial| D[LilyPad Arduino]
 E[Accelerometer] --> D
```

Experiments include a serial echo application, streaming three-axis sensor readings and a compact binary status protocol. A start command sends byte 0x01 to enable sensor acquisition. The status byte uses bit 7 for enabled state and the low three bits for movement flags.

| Bit | Purpose |
| --- | --- |
| 7 | Acquisition enabled |
| 2–0 | Three movement indicators |
| 6–3 | Unused in the described status format |

The Java receiver extracts flags using bitwise masks. Serial communication and compact data encoding connect embedded sensing with desktop software.

[Back to portfolio](../README.md)
