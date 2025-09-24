package com.aeso.source.model.tag;

public class Tag {

    private final String valor;

    public Tag(String valor) {
        if (valor == null || valor.isEmpty()) {
            throw new IllegalArgumentException("A tag não pode ser nula");
        }
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

}
