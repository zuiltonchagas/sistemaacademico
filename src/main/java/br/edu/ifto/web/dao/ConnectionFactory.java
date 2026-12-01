package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static String env(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor == null || valor.isBlank() ? padrao : valor;
    }

    public Connection getConnection() {
        String host = env("DB_HOST", "localhost");
        String port = env("DB_PORT", "5432");
        String database = env("DB_NAME", "web1");
        String user = env("DB_USER", "aluno");
        String password = env("DB_PASSWORD", "aluno123");
        String url = "jdbc:postgresql://" + host + ":" + port + "/" + database;

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados", e);
        }
    }
}
