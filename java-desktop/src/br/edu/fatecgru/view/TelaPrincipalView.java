package br.edu.fatecgru.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class TelaPrincipalView extends JFrame {
    private JPanel contentPane;
    private JTextField txtNomePlanta;
    private JLabel lblValorSensor;
    private JLabel lblStatusSolo;
    private JProgressBar barraUmidade;
    private JButton btnSalvar;
    private JButton btnAtualizar;
    private JCheckBox chkAutoSalvar;
    private JTable tabelaHistorico;
    private DefaultTableModel modeloTabela;

    public TelaPrincipalView() {
        setTitle("Smart Garden - Monitoramento MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 680, 500);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new BorderLayout(10, 10));
        setContentPane(contentPane);

        // --- PAINEL SUPERIOR (CONTROLES E TEMPO REAL) ---
        JPanel painelTopo = new JPanel();
        painelTopo.setLayout(new GridLayout(4, 2, 10, 10));
        painelTopo.setBorder(BorderFactory.createTitledBorder("Monitoramento em Tempo Real (Arduino COM8)"));
        contentPane.add(painelTopo, BorderLayout.NORTH);

        painelTopo.add(new JLabel("Nome da Planta:"));
        txtNomePlanta = new JTextField("Samambaia");
        painelTopo.add(txtNomePlanta);

        painelTopo.add(new JLabel("Leitura Bruta (0 a 1023):"));
        lblValorSensor = new JLabel("Conectando...");
        lblValorSensor.setFont(new Font("Tahoma", Font.BOLD, 14));
        painelTopo.add(lblValorSensor);

        painelTopo.add(new JLabel("Estado da Terra:"));
        lblStatusSolo = new JLabel("AGUARDANDO...");
        lblStatusSolo.setFont(new Font("Tahoma", Font.BOLD, 14));
        painelTopo.add(lblStatusSolo);

        painelTopo.add(new JLabel("Nível de Água Estimado:"));
        barraUmidade = new JProgressBar(0, 100);
        barraUmidade.setStringPainted(true);
        painelTopo.add(barraUmidade);

        // --- PAINEL CENTRAL (TABELA DO BANCO DE DADOS) ---
        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.setBorder(BorderFactory.createTitledBorder("Histórico no Banco de Dados (MySQL)"));
        contentPane.add(painelCentro, BorderLayout.CENTER);

        modeloTabela = new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "Planta", "Leitura Sensor", "Status", "Data / Hora"}
        );
        tabelaHistorico = new JTable(modeloTabela);
        painelCentro.add(new JScrollPane(tabelaHistorico), BorderLayout.CENTER);

        // --- PAINEL INFERIOR (BOTÕES DE AÇÃO) ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        contentPane.add(painelBotoes, BorderLayout.SOUTH);

        chkAutoSalvar = new JCheckBox("Auto-Salvar a cada 10s");
        painelBotoes.add(chkAutoSalvar);

        btnSalvar = new JButton("Salvar Estado Atual");
        btnSalvar.setBackground(new Color(200, 255, 200));
        painelBotoes.add(btnSalvar);

        btnAtualizar = new JButton("Recarregar Banco");
        painelBotoes.add(btnAtualizar);
    }

    // Métodos para o Controller ler e atualizar a View
    public String getNomePlanta() { return txtNomePlanta.getText().trim(); }
    public boolean isAutoSalvarAtivo() { return chkAutoSalvar.isSelected(); }
    public DefaultTableModel getModeloTabela() { return modeloTabela; }

    public void atualizarLeituraTela(int valor, String status) {
        lblValorSensor.setText(String.valueOf(valor));
        lblStatusSolo.setText(status);

        // No sensor FC-28, 1023 é totalmente seco (0% água) e ~200 é na água (100% água)
        int porcentagemAgua = (int) Math.max(0, Math.min(100, ((1023.0 - valor) / 700.0) * 100));
        barraUmidade.setValue(porcentagemAgua);

        if (status.contains("SECO")) {
            lblStatusSolo.setForeground(Color.RED);
        } else if (status.contains("IDEAL")) {
            lblStatusSolo.setForeground(new Color(0, 150, 0));
        } else {
            lblStatusSolo.setForeground(Color.BLUE);
        }
    }

    public void exibirMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    // Listeners para o Controller escutar os cliques
    public void adicionarListenerSalvar(ActionListener listener) {
        btnSalvar.addActionListener(listener);
    }

    public void adicionarListenerAtualizar(ActionListener listener) {
        btnAtualizar.addActionListener(listener);
    }
}