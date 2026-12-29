package br.edu.fatecgru.controler;

import com.fazecast.jSerialComm.SerialPort;
import br.edu.fatecgru.dao.LeituraDAO;
import br.edu.fatecgru.model.LeituraPlanta;
import br.edu.fatecgru.view.TelaPrincipalView;

import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class HortaController {
    private TelaPrincipalView view;
    private LeituraDAO dao;
    private int ultimoValorLido = 0;
    private long ultimoSalvamentoAuto = 0;

    public HortaController(TelaPrincipalView view, LeituraDAO dao) {
        this.view = view;
        this.dao = dao;

        this.view.adicionarListenerSalvar(e -> salvarLeituraManual());
        this.view.adicionarListenerAtualizar(e -> atualizarTabela());

        atualizarTabela();
        iniciarLeituraArduino("COM11");
    }

    private void iniciarLeituraArduino(String nomePorta) {
        SerialPort porta = SerialPort.getCommPort(nomePorta);
        porta.setBaudRate(9600);
        porta.setComPortTimeouts(SerialPort.TIMEOUT_SCANNER, 0, 0);

        if (porta.openPort()) {
            Thread threadSerial = new Thread(() -> {
                Scanner scanner = new Scanner(porta.getInputStream());
                while (scanner.hasNextLine()) {
                    try {
                        String linha = scanner.nextLine().trim();
                        int valor = Integer.parseInt(linha);
                        ultimoValorLido = valor;
                        String status = LeituraPlanta.calcularStatus(valor);

                        SwingUtilities.invokeLater(() -> {
                            view.atualizarLeituraTela(valor, status);
                        });

                        if (view.isAutoSalvarAtivo()) {
                            long agora = System.currentTimeMillis();
                            if (agora - ultimoSalvamentoAuto >= 10000) {
                                ultimoSalvamentoAuto = agora;
                                salvarSilenciosamente();
                            }
                        }
                    } catch (NumberFormatException ex) {
                        // Ignora ruídos ou linhas incompletas no início da transmissão
                    }
                }
                scanner.close();
            });
            threadSerial.setDaemon(true);
            threadSerial.start();
        } else {
            view.atualizarLeituraTela(0, "ERRO NA PORTA " + nomePorta);
            view.exibirMensagem("Não foi possível abrir a porta " + nomePorta + ".\nFeche o Monitor Serial da IDE do Arduino!");
        }
    }

    private void salvarLeituraManual() {
        if (view.getNomePlanta().isEmpty()) {
            view.exibirMensagem("Digite o nome da planta antes de salvar!");
            return;
        }
        try {
            LeituraPlanta novaLeitura = new LeituraPlanta(view.getNomePlanta(), ultimoValorLido);
            dao.salvar(novaLeitura);
            atualizarTabela();
            view.exibirMensagem("Estado da planta salvo no banco com sucesso!");
        } catch (SQLException ex) {
            view.exibirMensagem("Erro ao salvar no MySQL: " + ex.getMessage());
        }
    }

    private void salvarSilenciosamente() {
        try {
            String nome = view.getNomePlanta().isEmpty() ? "Planta Sem Nome" : view.getNomePlanta();
            LeituraPlanta novaLeitura = new LeituraPlanta(nome, ultimoValorLido);
            dao.salvar(novaLeitura);
            SwingUtilities.invokeLater(this::atualizarTabela);
        } catch (SQLException ex) {
            System.err.println("Erro no auto-save: " + ex.getMessage());
        }
    }

    public void atualizarTabela() {
        try {
            List<LeituraPlanta> historico = dao.listarTodos();
            DefaultTableModel modelo = view.getModeloTabela();
            modelo.setRowCount(0);

            for (LeituraPlanta item : historico) {
                modelo.addRow(new Object[]{
                    item.getId(),
                    item.getNomePlanta(),
                    item.getValorSensor(),
                    item.getStatusSolo(),
                    item.getDataRegistro()
                });
            }
        } catch (SQLException ex) {
            view.exibirMensagem("Erro ao carregar dados do MySQL (Verifique o XAMPP): " + ex.getMessage());
        }
    }
}