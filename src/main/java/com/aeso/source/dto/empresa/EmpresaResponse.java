package com.aeso.source.dto.empresa;

import com.aeso.source.model.empresa.valueobject.Nome;

public record EmpresaResponse (long id, Nome nome, String localizacao) {

    //To String usado no filtro, não modificar
    @Override
    public String toString() {
        return " " + nome.value();
    }
}
