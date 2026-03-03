package com.java.model.dao;

import com.java.model.entity.FamilyEntity;
import com.java.configuration.persistence.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FamilyDAO {
    public void inserir(FamilyEntity familia) {
        String sql = "INSERT INTO FAMILIA (nome_responsavel, quantidade_membros, renda_mensal) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, familia.getNomeResponsavel());
            stmt.setInt(2, familia.getQuantidadeMembros());
            stmt.setDouble(3, familia.getRendaMensal());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) familia.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir família", e);
        }
    }

    public List<FamilyEntity> listar() {
        List<FamilyEntity> familias = new ArrayList<>();
        String sql = "SELECT * FROM FAMILIA";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                FamilyEntity familia = new FamilyEntity();
                familia.setId(rs.getLong("id"));
                familia.setNomeResponsavel(rs.getString("nome_responsavel"));
                familia.setQuantidadeMembros(rs.getInt("quantidade_membros"));
                familia.setRendaMensal(rs.getDouble("renda_mensal"));
                familias.add(familia);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar famílias", e);
        }
        return familias;
    }
}

