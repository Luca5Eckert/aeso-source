package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;

import java.util.List;

public class MenuVizualizarVagasRelacionadas extends Menu {


    private final EmpresaController empresaController;

    public MenuVizualizarVagasRelacionadas(Leitor leitor, EmpresaController empresaController) {
        super(leitor);
        this.empresaController = empresaController;
    }

    @Override
    public void executarMenu() {

    }


}
