package com.aeso.source.view.filtro;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.controller.TagController;

public class FiltroContexto {
    private final TagController tagController;
    private final EmpresaController empresaController;

    public FiltroContexto(TagController tagController, EmpresaController empresaController) {
        this.tagController = tagController;
        this.empresaController = empresaController;
    }

    public TagController getTagController() {
        return tagController;
    }

    public EmpresaController getEmpresaController() {
        return empresaController;
    }
}