package com.java.model.entity;

import java.util.Date;

public class FoodEntity {
    private Long id;
    private String nome;
    private String categoria;
    private int quantidadeDisponivel;
    private Date dataValidade;

    public FoodEntity() {}

    public FoodEntity(Long id, String nome, String categoria, int quantidadeDisponivel, Date dataValidade) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.dataValidade = dataValidade;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(int quantidadeDisponivel) { this.quantidadeDisponivel = quantidadeDisponivel; }
    public Date getDataValidade() { return dataValidade; }
    public void setDataValidade(Date dataValidade) { this.dataValidade = dataValidade; }
}

