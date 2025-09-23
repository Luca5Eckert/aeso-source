package com.aeso.source.dto;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public class CurriculoAtualizarRequest {
    private long id;
    private String formacao;
    private Escolaridade escolaridade;
    private String descricao;

    // Getters e Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getFormacao() { return formacao; }
    public void setFormacao(String formacao) { this.formacao = formacao; }
    public Escolaridade getEscolaridade() { return escolaridade; }
    public void setEscolaridade(Escolaridade escolaridade) { this.escolaridade = escolaridade; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}