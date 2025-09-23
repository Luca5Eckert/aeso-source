package com.aeso.source.model.curriculo;


import com.aeso.source.model.Usuario;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public class Curriculo {

    private long id;
    private Usuario usuario_id;
    private String formacao;
    private Escolaridade escolaridade;
    private String descricao;


    public Curriculo(long id, Usuario usuario_id, String formacao, Escolaridade escolaridade, String descricao) {
        this.id = id;
        this.usuario_id = usuario_id;
        this.formacao = formacao;
        this.escolaridade = escolaridade;
        this.descricao = descricao;
    }

    public Curriculo() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Usuario getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(Usuario usuario_id) {
        this.usuario_id = usuario_id;
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    public Escolaridade getEscolaridade() {
        return escolaridade;
    }

    public void setEscolaridade(Escolaridade escolaridade) {
        this.escolaridade = escolaridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

}
