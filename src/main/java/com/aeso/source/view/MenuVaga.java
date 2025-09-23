package com.aeso.source.view;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.vaga.VagaAdicionarRequest;

import java.util.SortedMap;

public class MenuVaga {

    private final VagaController vagaController;

    public MenuVaga(VagaController vagaController) {
        this.vagaController = vagaController;
    }

    public void executar(){
        System.out.println("MENU VAGA");
        vagaController.adicionarVaga(new VagaAdicionarRequest());
    }
}
