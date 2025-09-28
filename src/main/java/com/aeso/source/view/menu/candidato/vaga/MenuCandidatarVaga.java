package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuCandidatarVaga extends Menu {
    protected MenuCandidatarVaga(Leitor leitor) {
        super(leitor);
    }

    public MenuCandidatarVaga(Leitor leitor, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario) {
        super(leitor);
    }

    @Override
    public void executarMenu() {

    }
}
