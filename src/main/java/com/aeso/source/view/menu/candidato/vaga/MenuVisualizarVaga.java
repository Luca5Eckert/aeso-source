package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuVisualizarVaga extends Menu {

    private final VagaController vagaController;
    private final VagaResponse vagaResponse;
    private final SessaoUsuario sessaoUsuario;

    public MenuVisualizarVaga(Leitor leitor, VagaController vagaController, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.vagaController = vagaController;
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {

    }
}
