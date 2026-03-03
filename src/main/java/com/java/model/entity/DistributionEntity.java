package com.java.model.entity;

import java.util.Date;

public class DistributionEntity {
    private Long id;
    private Long familiaId;
    private Long alimentoId;
    private int quantidade;
    private Date data;

    public DistributionEntity() {}

    public DistributionEntity(Long id, Long familiaId, Long alimentoId, int quantidade, Date data) {
        this.id = id;
        this.familiaId = familiaId;
        this.alimentoId = alimentoId;
        this.quantidade = quantidade;
        this.data = data;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getFamiliaId() { return familiaId; }
    public void setFamiliaId(Long familiaId) { this.familiaId = familiaId; }
    public Long getAlimentoId() { return alimentoId; }
    public void setAlimentoId(Long alimentoId) { this.alimentoId = alimentoId; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
}
