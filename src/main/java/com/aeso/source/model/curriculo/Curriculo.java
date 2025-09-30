package com.aeso.source.model.curriculo;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.usuario.Usuario;

public class Curriculo {

    private long id;
    private Usuario usuario;
    private String formacao;
    private Escolaridade escolaridade;
    private String descricao;


    public Curriculo(long id, Usuario usuario, String formacao, Escolaridade escolaridade, String descricao) {
        this.id = id;
        this.usuario = usuario;
        this.formacao = formacao;
        this.escolaridade = escolaridade;
        this.descricao = descricao;
    }

    public Curriculo() {
        this.id = -1;
    }

    public Curriculo(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
