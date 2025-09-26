package com.aeso.source.view.menu.recrutador;

import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;

public class MenuPrincipalRecrutador extends Menu {

    public MenuPrincipalRecrutador(Leitor leitor) {
        super(leitor);
    }

    @Override
    public void executarMenu() {
        System.out.println("Bem vindo Recrutador");

    }
}
