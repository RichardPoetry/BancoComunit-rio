package com.java.model.service;

import com.java.model.dao.FoodDAO;
import com.java.model.entity.FoodEntity;
import java.util.List;

public class FoodService {
    private final FoodDAO foodDAO = new FoodDAO();

    public void cadastrarAlimento(FoodEntity alimento) {
        foodDAO.inserir(alimento);
    }

    public void cadastrarAlimento(String nome, String categoria, int quantidade, String dataValidade) {
        java.sql.Date data = java.sql.Date.valueOf(dataValidade);
        FoodEntity alimento = new FoodEntity(null, nome, categoria, quantidade, data);
        foodDAO.inserir(alimento);
    }

    public FoodEntity buscarPorId(Long id) {
        return foodDAO.listar().stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public List<FoodEntity> listarAlimentos() {
        return foodDAO.listar();
    }
}
