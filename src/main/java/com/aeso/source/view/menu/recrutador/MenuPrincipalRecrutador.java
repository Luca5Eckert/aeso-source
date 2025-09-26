package com.aeso.source.view.menu.recrutador;

import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuPrincipalRecrutador extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuPrincipalRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        System.out.println("Bem vindo Recrutador");

    }
}
