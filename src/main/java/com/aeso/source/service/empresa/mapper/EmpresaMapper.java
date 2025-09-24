package com.aeso.source.service.empresa.mapper;

import com.aeso.source.dto.empresa.EmpresaAdicionarRequest;
import com.aeso.source.dto.empresa.EmpresaAtualizarRequest;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.empresa.valueobject.Nome;

public class EmpresaMapper {

    public Empresa toEntity(EmpresaAdicionarRequest empresaAdicionarRequest){
        Empresa empresa = new Empresa();

        Nome nome = new Nome(empresaAdicionarRequest.nome());

        empresa.setNome(nome);
        empresa.setLocalizacao(empresaAdicionarRequest.localizacao());

        return empresa;
    }

    public Empresa toEntity(EmpresaAtualizarRequest empresaAtualizarRequest){
        Empresa empresa = new Empresa(empresaAtualizarRequest.id());

        Nome nome = new Nome(empresaAtualizarRequest.nome());

        empresa.setNome(nome);
        empresa.setLocalizacao(empresaAtualizarRequest.localizacao());

        return empresa;
    }

    public EmpresaResponse toResponse(Empresa empresa){
        return new EmpresaResponse(empresa.getId(),empresa.getNome(),empresa.getLocalizacao());
    }
}
