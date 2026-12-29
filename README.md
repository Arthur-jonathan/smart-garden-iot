<div align="center">
  <h1>Smart Garden IoT — Monitoramento Inteligente de Umidade</h1>
  <p><strong>Solução IoT integrando hardware Arduino (C++), aplicação desktop Java (arquitetura MVC + DAO) e banco de dados MySQL para monitoramento contínuo de solo.</strong></p>

  <p>
    <img src="https://img.shields.io/badge/Arduino_C%2B%2B-00979D?style=flat-square&logo=arduino&logoColor=white" alt="Arduino" />
    <img src="https://img.shields.io/badge/Java_(MVC_%2F_DAO)-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/MySQL_(JDBC)-4479A1?style=flat-square&logo=mysql&logoColor=white" alt="MySQL" />
    <img src="https://img.shields.io/badge/IoT_%26_ESG-166534?style=flat-square" alt="IoT ESG" />
  </p>

  <p>
    <a href="https://arthur-jonathan.github.io/demos/smart-garden.html">
      <img src="https://img.shields.io/badge/Simular_Hardware_IoT_no_Navegador-131a29?style=for-the-badge&logo=googlechrome&logoColor=c1f17b" alt="Demo Smart Garden" />
    </a>
  </p>

  <img src="https://raw.githubusercontent.com/Arthur-jonathan/Arthur-jonathan/main/assets/smart-garden-iot.svg" alt="Smart Garden IoT Preview" width="100%" />
</div>

---

## Sobre o Projeto

O **Smart Garden IoT** une minha formação em **Automação Industrial (IFSP)** com **Engenharia de Software (ADS — FATEC)** em um projeto voltado à eficiência hídrica e sustentabilidade: um sensor analógico monitora a umidade do solo no **Arduino**, transmite as leituras via porta serial (`9600 bps`) e uma aplicação **Java Desktop** estruturada em **MVC + DAO** processa, exibe e armazena o histórico no **MySQL**.

## Arquitetura Hardware + Software

```text
smart-garden-iot/
├── arduino/
│   └── sistema-plantacao.ino             # Leitura analógica (pino A0), conversão percentual e Serial 9600 bps
└── java-desktop/src/br/edu/fatecgru/
    ├── controler/
    │   ├── Main.java                     # Inicialização da aplicação
    │   └── HortaController.java          # Orquestração entre eventos da View, leituras e persistência
    ├── dao/
    │   └── LeituraDAO.java               # Operações CRUD via JDBC PreparedStatement
    ├── model/
    │   └── LeituraPlanta.java            # Entidade de domínio (umidade, status, timestamp)
    ├── util/
    │   └── ConnectionFactory.java        # Gerenciamento centralizado de conexão MySQL
    └── view/
        └── TelaPrincipalView.java        # Interface gráfica Swing para supervisão em tempo real
```

## Como Executar

1. **Firmware:** carregue `arduino/sistema-plantacao.ino` na placa Arduino via Arduino IDE com o sensor conectado à porta analógica `A0`.
2. **Banco de Dados:** crie o schema `horta_inteligente` no **MySQL** e valide as credenciais em `ConnectionFactory.java`.
3. **Aplicação Supervisória:** compile e execute `br.edu.fatecgru.controler.Main` na sua IDE Java com o driver `mysql-connector-j`.

> Sem Arduino em mãos? Teste o sensor FC-28, o Serial Monitor e a gravação automática em tabela no **[Simulador IoT Interativo](https://arthur-jonathan.github.io/demos/smart-garden.html)**.

---

<div align="center">
  <sub>Desenvolvido por <strong>Arthur Lima</strong> · <a href="https://arthur-jonathan.github.io/">Portfólio 3D</a> · <a href="https://www.linkedin.com/in/arthur-jonathan-lima/">LinkedIn</a></sub>
</div>
