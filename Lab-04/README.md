# Lab 04 — Arduino and LilyPad Devices

Hands-on microcontroller interfacing using the Arduino IDE, LilyPad board and FTDI serial connection.

| Area | Engineering focus |
| --- | --- |
| LED and button | Digital output and input |
| Temperature sensor | ADC readings and conversion to temperature |
| Light sensor | Comparing readings under different illumination |
| Servo | Control signal and actuator movement |
| String processing | Parsing textual input |

```mermaid
flowchart LR
 B[Button] --> M[LilyPad Arduino]
 T[Temperature sensor] --> M
 L[Light sensor] --> M
 M --> LED[LED]
 M --> S[Servo]
 M --> PC[Serial monitor]
```

The experiments connect sensor inputs to software processing and physical outputs, establishing the foundation for integrated embedded systems.

[Back to portfolio](../README.md)
