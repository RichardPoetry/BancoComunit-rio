package com.java.controller;

import com.java.model.entity.FoodEntity;
import com.java.model.service.FoodService;
import java.util.List;
import java.util.Scanner;

public class FoodController {
    private final FoodService foodService = new FoodService();
    private final Scanner scanner = new Scanner(System.in);

    public void cadastrarAlimento(String nome, String categoria, int quantidade, String dataValidade) {
        foodService.cadastrarAlimento(nome, categoria, quantidade, dataValidade);
    }

    public List<FoodEntity> listarAlimentos() {
        return foodService.listarAlimentos();
    }

    public FoodEntity buscarPorId(Long id) {
        return foodService.buscarPorId(id);
    }
}
