package com.aeso.source.service.filtro.enumerator;

public enum TipoFiltro {
    MODELO_DE_TRABALHO("modelo_de_trabalho"),
    TIPO_VAGA("tipo_vaga");

    final String nome;

    TipoFiltro(String nome){
        this.nome = nome;
    }

}
