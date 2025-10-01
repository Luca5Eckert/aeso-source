package com.aeso.source.view.menu.recrutador.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

import java.util.List;

public class MenuVisualizarCandidaturaEspecifica extends Menu {

    private final CandidaturaController candidaturaController;
    private final SessaoUsuario sessaoUsuario;
    private final VagaResponse vagaResponse;

    public MenuVisualizarCandidaturaEspecifica(Leitor leitor, CandidaturaController candidaturaController, SessaoUsuario sessaoUsuario, VagaResponse vagaResponse) {
        super(leitor);
        this.candidaturaController = candidaturaController;
        this.sessaoUsuario = sessaoUsuario;
        this.vagaResponse = vagaResponse;
    }

    @Override
    public void executarMenu() {

    }

    public void menuPrincipal (List<VisualizarCurriculoResponse> curriculos){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              CANDIDATURA");
        System.out.println("--------------------------------------------------------------------------------");

        int index = 1;

        curriculos.forEach(System.out::println);


    }
}
