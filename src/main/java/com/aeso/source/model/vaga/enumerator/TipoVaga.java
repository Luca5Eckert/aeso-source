package com.aeso.source.model.vaga.enumerator;

import java.util.List;

public enum TipoVaga {
    EFETIVO,
    ESTAGIARIO;

    public static List<TipoVaga> pegarLista() {
        return List.of(TipoVaga.values());
    }

    public static TipoVaga pegar(int i) {
        if(!(i >= 0 && i < TipoVaga.values().length)){
            throw new RuntimeException(" Opção sem correspondência");
        }
        return TipoVaga.values()[i];
    }
}
