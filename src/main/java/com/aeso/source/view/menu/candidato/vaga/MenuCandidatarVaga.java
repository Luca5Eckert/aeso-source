package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuCandidatarVaga extends Menu {

    private final VagaResponse vagaResponse;
    private final SessaoUsuario sessaoUsuario;

    protected MenuCandidatarVaga(Leitor leitor, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
    }


    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CANDIDATAR-SE" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Vaga: " + vagaResponse.titulo());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Escolha um curriculo para a vaga: ");

        return null;
    }
}
