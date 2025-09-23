package com.aeso.source.controller;

import com.aeso.source.dto.empresa.EmpresaAdicionarRequest;
import com.aeso.source.service.empresa.EmpresaService;
import com.aeso.source.service.empresa.mapper.EmpresaMapper;

public class EmpresaController {

    private final EmpresaService empresaService;
    private final EmpresaMapper empresaMapper;

    public EmpresaController(EmpresaService empresaService, EmpresaMapper empresaMapper) {
        this.empresaService = empresaService;
        this.empresaMapper = empresaMapper;
    }

}
