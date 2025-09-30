package com.aeso.source.dto.vaga;

public record VagaListarResponse(long id,
                                 String titulo,
                                 String nomeEmpresa){

    @Override
    public String toString() {
        return titulo + "    (" + nomeEmpresa + ")";
    }
}


