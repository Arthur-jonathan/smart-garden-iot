# Smart Garden IoT — Monitoramento Inteligente de Umidade

Sistema IoT voltado à eficiência e sustentabilidade (ESG) que integra **Arduino (C++)**, aplicação **Java (MVC/DAO)** e banco de dados **MySQL** para leitura e registro contínuo da umidade do solo em plantas.

> **Portfólio 3D Interativo:** [arthur-jonathan.github.io](https://arthur-jonathan.github.io/)

## Estrutura do Projeto
- `arduino/sistema-plantacao.ino`: leitura analógica do sensor de umidade (pino `A0`) com transmissão serial a 9600 bps.
- `java-desktop/`: aplicação Java estruturada em **MVC + DAO** (`HortaController`, `LeituraDAO`, `LeituraPlanta`, `ConnectionFactory` e `TelaPrincipalView`) para persistência e visualização das leituras no MySQL.

## Tecnologias
- Arduino (C / C++) & Sensor de Umidade
- Java (JDBC, MVC, DAO, Swing)
- MySQL (`horta_inteligente`)
