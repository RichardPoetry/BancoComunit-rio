package com.java.model.entity;

import java.util.Date;

public class FamilyEntity {
    private Long id;
    private String nomeResponsavel;
    private int quantidadeMembros;
    private double rendaMensal;

    public FamilyEntity() {}

    public FamilyEntity(Long id, String nomeResponsavel, int quantidadeMembros, double rendaMensal) {
        this.id = id;
        this.nomeResponsavel = nomeResponsavel;
        this.quantidadeMembros = quantidadeMembros;
        this.rendaMensal = rendaMensal;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeResponsavel() { return nomeResponsavel; }
    public void setNomeResponsavel(String nomeResponsavel) { this.nomeResponsavel = nomeResponsavel; }
    public int getQuantidadeMembros() { return quantidadeMembros; }
    public void setQuantidadeMembros(int quantidadeMembros) { this.quantidadeMembros = quantidadeMembros; }
    public double getRendaMensal() { return rendaMensal; }
    public void setRendaMensal(double rendaMensal) { this.rendaMensal = rendaMensal; }
}

