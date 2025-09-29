package com.aeso.source.model.empresa;

import com.aeso.source.model.empresa.valueobject.Nome;

public class Empresa {

    private long id;
    private Nome nome;
    private String localizacao;


    public Empresa(long id, Nome nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public Empresa(){
        this.id = -1;
    }

    public Empresa(long id){
        this.id = id;
    }

    public Empresa(Nome nomeEmpresa) {
        this.id = -1;
        this.nome = nomeEmpresa;
    }

    public Nome getNome() {
        return nome;
    }

    public void setNome(Nome nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}