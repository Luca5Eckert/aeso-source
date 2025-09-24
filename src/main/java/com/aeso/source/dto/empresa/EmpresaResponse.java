package com.aeso.source.dto.empresa;

import com.aeso.source.model.empresa.valueobject.Nome;

public record EmpresaResponse (long id, Nome nome, String localizacao) {
}
