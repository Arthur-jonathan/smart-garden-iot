package br.edu.fatecgru.dao;


import br.edu.fatecgru.model.LeituraPlanta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.util.ConnectionFactory;

public class LeituraDAO {

    public void salvar(LeituraPlanta leitura) throws SQLException {
        String sql = "INSERT INTO historico_umidade (nome_planta, valor_sensor, status_solo) VALUES (?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, leitura.getNomePlanta());
            stmt.setInt(2, leitura.getValorSensor());
            stmt.setString(3, leitura.getStatusSolo());
            stmt.executeUpdate();
        }
    }

    public List<LeituraPlanta> listarTodos() throws SQLException {
        List<LeituraPlanta> lista = new ArrayList<>();
        String sql = "SELECT * FROM historico_umidade ORDER BY id DESC";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                br.edu.fatecgru.model.LeituraPlanta leitura = new br.edu.fatecgru.model.LeituraPlanta();
                leitura.setId(rs.getInt("id"));
                leitura.setNomePlanta(rs.getString("nome_planta"));
                leitura.setValorSensor(rs.getInt("valor_sensor"));
                leitura.setStatusSolo(rs.getString("status_solo"));
                leitura.setDataRegistro(rs.getTimestamp("data_registro"));
                lista.add(leitura);
            }
        }
        return lista;
    }
}

