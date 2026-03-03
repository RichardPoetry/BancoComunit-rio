package com.java.model.service;

import com.java.model.dao.DistributionDAO;
import com.java.model.dao.FoodDAO;
import com.java.model.entity.DistributionEntity;
import com.java.model.entity.FoodEntity;
import java.util.List;

public class DistributionService {
    private final DistributionDAO distributionDAO = new DistributionDAO();
    private final FoodDAO foodDAO = new FoodDAO();

    public boolean registrarDistribuicao(DistributionEntity distribuicao) {
        // Buscar alimento para verificar estoque
        List<FoodEntity> alimentos = foodDAO.listar();
        FoodEntity alimento = alimentos.stream()
            .filter(a -> a.getId().equals(distribuicao.getAlimentoId()))
            .findFirst().orElse(null);
        if (alimento == null || alimento.getQuantidadeDisponivel() < distribuicao.getQuantidade()) {
            return false;
        }
        // Atualizar estoque
        alimento.setQuantidadeDisponivel(alimento.getQuantidadeDisponivel() - distribuicao.getQuantidade());
        // Atualizar alimento no banco
        foodDAO.update(alimento);
        // Persistir distribuição
        distributionDAO.inserir(distribuicao);
        return true;
    }

    public boolean registrarDistribuicao(long familiaId, long alimentoId, int quantidade) {
        DistributionEntity distribuicao = new DistributionEntity();
        distribuicao.setFamiliaId(familiaId);
        distribuicao.setAlimentoId(alimentoId);
        distribuicao.setQuantidade(quantidade);
        distribuicao.setData(new java.util.Date());
        return registrarDistribuicao(distribuicao);
    }

    public List<DistributionEntity> listarDistribuicoes() {
        return distributionDAO.listar();
    }
}
