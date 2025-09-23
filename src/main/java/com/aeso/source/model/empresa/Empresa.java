package com.aeso.source.model.empresa;

public class Empresa {

    private long id;
    private String nome;
    private String localizacao;

    public Empresa() {
        this.id = 0;
        this.nome = "";
        this.localizacao = "";
    }

    public Empresa(long id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalização(String localizacao) {
        this.localizacao = localizacao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}