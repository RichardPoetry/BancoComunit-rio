package com.java.model.dao;

import com.java.model.entity.DistributionEntity;
import com.java.configuration.persistence.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DistributionDAO {
    public void inserir(DistributionEntity distribuicao) {
        String sql = "INSERT INTO DISTRIBUICAO (familia_id, alimento_id, quantidade, data) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, distribuicao.getFamiliaId());
            stmt.setLong(2, distribuicao.getAlimentoId());
            stmt.setInt(3, distribuicao.getQuantidade());
            stmt.setDate(4, new java.sql.Date(distribuicao.getData().getTime()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) distribuicao.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir distribuição", e);
        }
    }

    public List<DistributionEntity> listar() {
        List<DistributionEntity> distribuicoes = new ArrayList<>();
        String sql = "SELECT * FROM DISTRIBUICAO";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                DistributionEntity distribuicao = new DistributionEntity();
                distribuicao.setId(rs.getLong("id"));
                distribuicao.setFamiliaId(rs.getLong("familia_id"));
                distribuicao.setAlimentoId(rs.getLong("alimento_id"));
                distribuicao.setQuantidade(rs.getInt("quantidade"));
                distribuicao.setData(rs.getDate("data"));
                distribuicoes.add(distribuicao);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar distribuições", e);
        }
        return distribuicoes;
    }
}
