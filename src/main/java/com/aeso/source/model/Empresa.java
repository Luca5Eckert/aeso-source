package com.aeso.source.model;

public class Empresa {

    private long id;
    private String nome;
    private String localização;

    public Empresa() {
        this.id = 0;
        this.nome = "";
        this.localização = "";
    }

    public Empresa(long id, String nome, String localização) {
        this.id = id;
        this.nome = nome;
        this.localização = localização;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalização() {
        return localização;
    }

    public void setLocalização(String localização) {
        this.localização = localização;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
