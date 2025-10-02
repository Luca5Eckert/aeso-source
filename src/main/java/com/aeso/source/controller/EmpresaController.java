package com.aeso.source.controller;

import com.aeso.source.dto.empresa.EmpresaAdicionarRequest;
import com.aeso.source.dto.empresa.EmpresaAtualizarRequest;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.model.empresa.valueobject.Nome;
import com.aeso.source.service.empresa.EmpresaService;
import com.aeso.source.service.empresa.mapper.EmpresaMapper;

import java.util.List;

public class EmpresaController {

    private final EmpresaService empresaService;
    private final EmpresaMapper empresaMapper;

    public EmpresaController(EmpresaService empresaService, EmpresaMapper empresaMapper) {
        this.empresaService = empresaService;
        this.empresaMapper = empresaMapper;
    }

    public void adicionar (EmpresaAdicionarRequest empresaAdicionarRequest){
        var empresa = empresaMapper.toEntity(empresaAdicionarRequest);
        empresaService.adicionarEmpresa(empresa);
    }

    public EmpresaResponse buscarPorNome(String nome) {
        var empresa = empresaService.buscarEmpresaPorNome(nome);
        return empresaMapper.toResponse(empresa);
    }

    public EmpresaResponse buscarPorId(long id) {
        var empresa = empresaService.buscarEmpresaPorId(id);
        return empresaMapper.toResponse(empresa);
    }

    public void deletarPorId(long id) {
        empresaService.deletarPorId(id);
    }

    public void deletarPorNome(String nome) {
        empresaService.deletarEmpresaPorNome(nome);
    }

    public EmpresaResponse atualizarEmpresa(EmpresaAtualizarRequest empresaAtualizarRequest) {
        var empresa = empresaMapper.toEntity(empresaAtualizarRequest);

        empresaService.atualizarEmpresa(empresa);

        return empresaMapper.toResponse(empresa);
    }

    public List<EmpresaResponse> pegarEmpresas() {
        var empresa = empresaService.buscarEmpresas();
        return empresa.stream().map(empresaMapper::toResponse).toList();
    }

    public List<EmpresaResponse> pegarEmpresaIdUsuario (long id) {
        var empresa = empresaService.buscarEmpresaIdUsuario(id);
        return empresa.stream().map(empresaMapper::toResponse).toList();
    }

    public List<EmpresaResponse> pegarEmpresasNaoAssociadas(long idUsuario) {
        var empresas = empresaService.pegarEmpresasNaoAssociadas(idUsuario);
        return empresas.stream().map(empresaMapper::toResponse).toList();
    }
}
