package com.aeso.source.view.filtro;

public record FiltroParaApagar(String chave, String valor) {

    @Override
    public String toString() {
        return  " " + chave + " : " + valor;
    }
}
