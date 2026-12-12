# Lab 06 — XBee Wireless Communication and Accelerometer

The report archived under Lab 6 carries the internal heading “Lab Assignment #8.” This portfolio follows the archive filename to distinguish it from the Java/XBee integration lab.

The experiments explore ADXL335 three-axis analog readings, minimum and maximum sample values, serial bridging and transmission through XBee modules using ZigBee.

```mermaid
flowchart LR
 A[ADXL335 X Y Z] --> B[LilyPad ADC]
 B --> C[SoftwareSerial 9600 baud]
 C --> D[XBee transmitter]
 D -->|ZigBee| E[XBee coordinator]
 E --> F[Receiving computer]
```

The telemetry sketch reads A3, A2 and A1 and transmits labeled raw ADC samples at 100 ms intervals, with simultaneous local serial output.

[Back to portfolio](../README.md)
