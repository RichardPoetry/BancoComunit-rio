package com.java.view;

import com.java.controller.FamilyController;
import com.java.controller.FoodController;
import com.java.controller.DistributionController;
import com.java.model.entity.FamilyEntity;
import com.java.model.entity.FoodEntity;
import com.java.model.entity.DistributionEntity;
import java.util.List;
import java.util.Scanner;

public class MenuView {
    private final FamilyController familyController = new FamilyController();
    private final FoodController foodController = new FoodController();
    private final DistributionController distributionController = new DistributionController();
    private final Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\nMenu Principal:");
            System.out.println("1 - Cadastrar Família");
            System.out.println("2 - Listar Famílias");
            System.out.println("3 - Cadastrar Alimento");
            System.out.println("4 - Listar Alimentos");
            System.out.println("5 - Registrar Distribuição");
            System.out.println("6 - Relatórios");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1: cadastrarFamilia(); break;
                case 2: listarFamilias(); break;
                case 3: cadastrarAlimento(); break;
                case 4: listarAlimentos(); break;
                case 5: registrarDistribuicao(); break;
                case 6: relatorio(); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarFamilia() {
        familyController.addFamily();
        System.out.println("Família cadastrada com sucesso!");
    }

    private void listarFamilias() {
        List<FamilyEntity> familias = familyController.getFamily();
        System.out.println("\nFamílias:");
        for (FamilyEntity f : familias) {
            System.out.printf("ID: %d | Responsável: %s | Membros: %d | Renda: %.2f\n",
                f.getId(), f.getNomeResponsavel(), f.getQuantidadeMembros(), f.getRendaMensal());
        }
    }

    private void cadastrarAlimento() {
        System.out.print("Nome do alimento: ");
        String nome = scanner.nextLine();
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();
        System.out.print("Quantidade disponível: ");
        int quantidade = scanner.nextInt();
        System.out.print("Data de validade (yyyy-mm-dd): ");
        String data = scanner.next();
        scanner.nextLine();
        foodController.cadastrarAlimento(nome, categoria, quantidade, data);
        System.out.println("Alimento cadastrado com sucesso!");
    }

    private void listarAlimentos() {
        List<FoodEntity> alimentos = foodController.listarAlimentos();
        System.out.println("\nAlimentos:");
        for (FoodEntity a : alimentos) {
            System.out.printf("ID: %d | Nome: %s | Categoria: %s | Quantidade: %d | Validade: %s\n",
                a.getId(), a.getNome(), a.getCategoria(), a.getQuantidadeDisponivel(), a.getDataValidade());
        }
    }

    private void registrarDistribuicao() {
        System.out.print("ID da família: ");
        long familiaId = scanner.nextLong();
        System.out.print("ID do alimento: ");
        long alimentoId = scanner.nextLong();
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();
        boolean sucesso = distributionController.registrarDistribuicao(familiaId, alimentoId, quantidade);
        if (sucesso) {
            System.out.println("Distribuição registrada com sucesso!");
        } else {
            System.out.println("Erro: quantidade insuficiente de alimento ou dados inválidos.");
        }
    }

    private void relatorio() {
        List<DistributionEntity> distribuicoes = distributionController.listarDistribuicoes();
        System.out.println("\nRelatório de Distribuições:");
        for (DistributionEntity d : distribuicoes) {
            FamilyEntity familia = familyController.buscarPorId(d.getFamiliaId());
            FoodEntity alimento = foodController.buscarPorId(d.getAlimentoId());
            System.out.printf("Família: %s | Alimento: %s | Categoria: %s | Quantidade: %d | Data: %s\n",
                familia != null ? familia.getNomeResponsavel() : "N/A",
                alimento != null ? alimento.getNome() : "N/A",
                alimento != null ? alimento.getCategoria() : "N/A",
                d.getQuantidade(), d.getData());
        }
    }
}

