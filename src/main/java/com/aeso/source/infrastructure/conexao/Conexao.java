package com.aeso.source.infrastructure.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL = "jdbc:mysql://yamabiko.proxy.rlwy.net:18782/railway?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String SENHA = "OJyUHmGGjhyayNuTFVpSCYFsgXnfHuAu";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL,USER,SENHA);
    }

    public static void main(String[] args) {
        try (Connection conn = Conexao.conectar()) {
            if (conn != null) {
                System.out.println("Conexão realizada com sucesso!");
            } else {
                System.out.println("Falha na conexão.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

