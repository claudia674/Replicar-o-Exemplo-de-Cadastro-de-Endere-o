package com.example.cadastroendereco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL {

    // DICA: Se o MySQL estiver no seu computador e você usar o emulador, use o IP 10.0.2.2
    private static final String URL = "jdbc:mysql://10.0.2.2:3307/banco_turma_manha320";
    private static final String USUARIO = "root";
    private static final String SENHA = "senac";

    public static Connection conectar() throws SQLException {
        Connection con = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC não encontrado", e);
        }
        return con;
    }
}
