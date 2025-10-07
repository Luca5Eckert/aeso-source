package com.aeso.source.model.candidatura.enumerator;

import java.util.List;

public enum EstadoCandidatura {
    EM_ENVIO,
    EM_ANALISE,
    ACEITA,
    RECUSADA;

    public static List<EstadoCandidatura> pegarValores() {
        return List.of(EstadoCandidatura.values());
    }

    public static EstadoCandidatura pegarValor(int i) {
        if(i < 0 || i >= EstadoCandidatura.values().length){
            throw new RuntimeException(" Valor sem correspondência");
        }
        return EstadoCandidatura.values()[i];
    }
}
