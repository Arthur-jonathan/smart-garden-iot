const int pinoSensor = A0;

void setup() {
  Serial.begin(9600);
}

void loop() {
  int umidade = analogRead(pinoSensor);
  Serial.println(umidade);
  delay(1000);
}