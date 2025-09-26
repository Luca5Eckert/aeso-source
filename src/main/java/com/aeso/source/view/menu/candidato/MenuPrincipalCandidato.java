package com.aeso.source.view.menu.candidato;

import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;

public class MenuPrincipalCandidato extends Menu {

    public MenuPrincipalCandidato(Leitor leitor) {
        super(leitor);
    }

    @Override
    public void executarMenu() {
        System.out.println("Bem vindo candidato");
    }
}
