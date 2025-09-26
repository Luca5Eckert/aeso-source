package com.aeso.source.model.vaga.enumerator;

import java.util.List;

public enum TipoVaga {
    EFETIVO,
    ESTAGIO;

    public static List<TipoVaga> pegarLista() {
        return List.of(TipoVaga.values());
    }
}
