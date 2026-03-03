package com.java.model.dao;

import com.java.model.entity.FoodEntity;
import com.java.configuration.persistence.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDAO {
    public void inserir(FoodEntity alimento) {
        String sql = "INSERT INTO ALIMENTO (nome, categoria, quantidade_disponivel, data_validade) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, alimento.getNome());
            stmt.setString(2, alimento.getCategoria());
            stmt.setInt(3, alimento.getQuantidadeDisponivel());
            stmt.setDate(4, new java.sql.Date(alimento.getDataValidade().getTime()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) alimento.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir alimento", e);
        }
    }

    public List<FoodEntity> listar() {
        List<FoodEntity> alimentos = new ArrayList<>();
        String sql = "SELECT * FROM ALIMENTO";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                FoodEntity alimento = new FoodEntity();
                alimento.setId(rs.getLong("id"));
                alimento.setNome(rs.getString("nome"));
                alimento.setCategoria(rs.getString("categoria"));
                alimento.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
                alimento.setDataValidade(rs.getDate("data_validade"));
                alimentos.add(alimento);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar alimentos", e);
        }
        return alimentos;
    }

    public void update(FoodEntity alimento) {
        String sql = "UPDATE ALIMENTO SET nome=?, categoria=?, quantidade_disponivel=?, data_validade=? WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, alimento.getNome());
            stmt.setString(2, alimento.getCategoria());
            stmt.setInt(3, alimento.getQuantidadeDisponivel());
            stmt.setDate(4, new java.sql.Date(alimento.getDataValidade().getTime()));
            stmt.setLong(5, alimento.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar alimento", e);
        }
    }
}
