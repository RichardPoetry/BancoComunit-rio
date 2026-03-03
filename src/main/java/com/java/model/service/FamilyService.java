package com.java.model.service;

import com.java.model.dao.FamilyDAO;
import com.java.model.entity.FamilyEntity;
import java.util.List;

public class FamilyService {
    private final FamilyDAO familyDAO = new FamilyDAO();

    public void cadastrarFamilia(FamilyEntity familia) {
        familyDAO.inserir(familia);
    }

    public List<FamilyEntity> listarFamilias() {
        return familyDAO.listar();
    }

    public FamilyEntity buscarPorId(Long id) {
        return familyDAO.listar().stream().filter(f -> f.getId().equals(id)).findFirst().orElse(null);
    }
}
