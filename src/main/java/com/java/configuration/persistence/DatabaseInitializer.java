package com.java.configuration.persistence;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {


    private static final String INIT_SCRIPT =
            "CREATE TABLE IF NOT EXISTS FAMILIA (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY," +
                    "nome_responsavel VARCHAR(255) NOT NULL," +
                    "quantidade_membros INT NOT NULL," +
                    "renda_mensal DOUBLE NOT NULL);" +

                    "CREATE TABLE IF NOT EXISTS ALIMENTO (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY," +
                    "nome VARCHAR(255) NOT NULL," +
                    "categoria VARCHAR(255) NOT NULL," +
                    "quantidade_disponivel INT NOT NULL," +
                    "data_validade DATE NOT NULL);" +

                    "CREATE TABLE IF NOT EXISTS DISTRIBUICAO (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY," +
                    "familia_id BIGINT NOT NULL," +
                    "alimento_id BIGINT NOT NULL," +
                    "quantidade INT NOT NULL," +
                    "data DATE NOT NULL," +
                    "CONSTRAINT fk_familia FOREIGN KEY (familia_id) REFERENCES FAMILIA(id)," +
                    "CONSTRAINT fk_alimento FOREIGN KEY (alimento_id) REFERENCES ALIMENTO(id));";

    public static void initializeDatabase() {
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement()) {
            for (String sql : INIT_SCRIPT.split(";")) {
                if (!sql.trim().isEmpty()) {
                    stmt.execute(sql);
                }
            }
            System.out.println("Tabelas criadas/verificadas com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}

