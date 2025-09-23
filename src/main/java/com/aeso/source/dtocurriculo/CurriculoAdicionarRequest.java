package com.aeso.source.dtocurriculo;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public class CurriculoAdicionarRequest {
    private String formacao;
    private Escolaridade escolaridade;
    private String descricao;

    public String getFormacao() { return formacao; }
    public void setFormacao(String formacao) { this.formacao = formacao; }
    public Escolaridade getEscolaridade() { return escolaridade; }
    public void setEscolaridade(Escolaridade escolaridade) { this.escolaridade = escolaridade; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}