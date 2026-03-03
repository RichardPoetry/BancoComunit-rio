package com.java.controller;

import com.java.model.entity.FamilyEntity;
import com.java.model.service.FamilyService;

import java.util.List;
import java.util.Scanner;

public class FamilyController {
    private final FamilyService familyService = new FamilyService();
    private final Scanner scanner = new Scanner(System.in);

    public void addFamily() {
        System.out.print("Nome do responsável: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade de membros: ");
        int membros = scanner.nextInt();
        System.out.print("Renda mensal: ");
        double renda = scanner.nextDouble();
        scanner.nextLine(); // Limpa buffer
        FamilyEntity familia = new FamilyEntity(null, nome, membros, renda);
        familyService.cadastrarFamilia(familia);
        System.out.println("Família cadastrada com sucesso!");
    }

    public List<FamilyEntity> getFamily() {
        return familyService.listarFamilias();
    }

    public FamilyEntity buscarPorId(Long id) {
        return familyService.buscarPorId(id);
    }
}
