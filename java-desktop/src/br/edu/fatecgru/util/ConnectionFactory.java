package br.edu.fatecgru.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/horta_inteligente";
    private static final String USER = "root";
    private static final String PASS = ""; // Padrão do XAMPP é vazio

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
