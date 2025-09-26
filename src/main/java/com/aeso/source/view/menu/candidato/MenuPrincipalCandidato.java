package com.aeso.source.view.menu.candidato;

import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuPrincipalCandidato extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuPrincipalCandidato(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        System.out.println("Bem vindo candidato");
    }
}
