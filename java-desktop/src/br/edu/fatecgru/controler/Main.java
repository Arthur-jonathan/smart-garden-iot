package br.edu.fatecgru.controler;



import br.edu.fatecgru.dao.LeituraDAO;
import br.edu.fatecgru.view.TelaPrincipalView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaPrincipalView tela = new TelaPrincipalView();
            LeituraDAO dao = new LeituraDAO();
            
            // O Controller assume o comando ligando a Tela ao DAO
            new HortaController(tela, dao);
            
            tela.setVisible(true);
        });
    }
}