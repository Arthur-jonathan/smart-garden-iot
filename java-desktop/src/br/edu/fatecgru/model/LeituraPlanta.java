package br.edu.fatecgru.model;



import java.sql.Timestamp;

public class LeituraPlanta {
    private int id;
    private String nomePlanta;
    private int valorSensor;
    private String statusSolo;
    private Timestamp dataRegistro;

    public LeituraPlanta() {}

    public LeituraPlanta(String nomePlanta, int valorSensor) {
        this.nomePlanta = nomePlanta;
        this.valorSensor = valorSensor;
        this.statusSolo = calcularStatus(valorSensor);
    }

    // Regra de negócio: Converte o número do Arduino em um status legível
    public static String calcularStatus(int valor) {
        if (valor > 800) {
            return "SECO (Regar!)";
        } else if (valor > 400) {
            return "IDEAL";
        } else {
            return "ENCHARCADO";
        }
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomePlanta() { return nomePlanta; }
    public void setNomePlanta(String nomePlanta) { this.nomePlanta = nomePlanta; }

    public int getValorSensor() { return valorSensor; }
    public void setValorSensor(int valorSensor) { 
        this.valorSensor = valorSensor;
        this.statusSolo = calcularStatus(valorSensor);
    }

    public String getStatusSolo() { return statusSolo; }
    public void setStatusSolo(String statusSolo) { this.statusSolo = statusSolo; }

    public Timestamp getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(Timestamp dataRegistro) { this.dataRegistro = dataRegistro; }
}