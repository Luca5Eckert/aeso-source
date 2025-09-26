package com.aeso.source.model.vaga.enumerator;

import java.util.List;

public enum ModeloDeTrabalho {
    REMOTO,
    HIBRIDO,
    PRESENCIAL;

    public static List<ModeloDeTrabalho> pegarLista() {
        return List.of(ModeloDeTrabalho.values());
    }
}
