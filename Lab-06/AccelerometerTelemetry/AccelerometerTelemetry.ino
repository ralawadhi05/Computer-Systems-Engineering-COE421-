#include <SoftwareSerial.h>
const int xpin = A3;
const int ypin = A2;
const int zpin = A1;
SoftwareSerial mySerial(10, 11);

void setup() {
  Serial.begin(9600);
  mySerial.begin(9600);
}

void loop() {
  int x = analogRead(xpin);
  int y = analogRead(ypin);
  int z = analogRead(zpin);

  mySerial.print("X: "); mySerial.print(x);
  mySerial.print("\tY: "); mySerial.print(y);
  mySerial.print("\tZ: "); mySerial.println(z);

  Serial.print("X: "); Serial.print(x);
  Serial.print("\tY: "); Serial.print(y);
  Serial.print("\tZ: "); Serial.println(z);

  delay(100);
}
