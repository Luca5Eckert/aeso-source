package com.aeso.source.model.usuario.enumerator;

import java.util.List;

public enum TipoUsuario {
    CANDIDATO,
    RECRUTADOR,
    ADMINISTRADOR;

    public static List<TipoUsuario> pegarTodos() {
        return List.of(TipoUsuario.values());
    }

    public static TipoUsuario pegar(int i) {
        if(i < 0 || i > TipoUsuario.values().length){
            throw new RuntimeException(" Opção de Tipo Usuário sem correspondência");
        }
        return TipoUsuario.values()[i];
    }
}
