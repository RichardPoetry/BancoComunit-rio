package com.java.controller;

import com.java.model.entity.DistributionEntity;
import com.java.model.service.DistributionService;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class DistributionController {

    private final DistributionService distributionService = new DistributionService();
    private final Scanner scanner = new Scanner(System.in);

    public void registerDistribution() {
        System.out.print("ID da família: ");
        Long familiaId = scanner.nextLong();
        System.out.print("ID do alimento: ");
        Long alimentoId = scanner.nextLong();
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        scanner.nextLine(); // Limpa buffer
        System.out.print("Data da distribuição (yyyy-mm-dd): ");
        String dataStr = scanner.nextLine();
        Date data = java.sql.Date.valueOf(dataStr);
        DistributionEntity distribuicao = new DistributionEntity(null, familiaId, alimentoId, quantidade, data);
        boolean sucesso = distributionService.registrarDistribuicao(distribuicao);
        if (sucesso) {
            System.out.println("Distribuição registrada com sucesso!");
        } else {
            System.out.println("Erro: quantidade insuficiente de alimento ou dados inválidos.");
        }
    }

    public boolean registrarDistribuicao(long familiaId, long alimentoId, int quantidade) {
        return distributionService.registrarDistribuicao(familiaId, alimentoId, quantidade);
    }

    public List<DistributionEntity> listarDistribuicoes() {
        return distributionService.listarDistribuicoes();
    }
}
