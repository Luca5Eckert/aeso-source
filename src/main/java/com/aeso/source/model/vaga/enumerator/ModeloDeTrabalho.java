package com.aeso.source.model.vaga.enumerator;

import java.util.List;

public enum ModeloDeTrabalho {
    REMOTO,
    HIBRIDO,
    PRESENCIAL;

    public static List<ModeloDeTrabalho> pegarLista() {
        return List.of(ModeloDeTrabalho.values());
    }

    public static ModeloDeTrabalho pegar(int i) {
        if(!(i >= 0 && i < ModeloDeTrabalho.values().length)){
            throw new RuntimeException(" Opção sem correspondência");
        }
        return ModeloDeTrabalho.values()[i];
    }
}
