package com.aeso.source;

import com.aeso.source.view.Leitor;
import com.aeso.source.view.MenuManager;
import com.aeso.source.view.MenuProvider;
import com.aeso.source.view.menu.MenuGeral;

public class AesoSourceApplication {

    //inicia fluxo do sistema com menu
    public static void main(String[] args) {

        Leitor leitor = new Leitor();
        MenuProvider menuProvider = new MenuProvider(new MenuGeral(leitor));

        MenuManager menuManager = new MenuManager(menuProvider);
        menuManager.iniciarFluxo();

    }
}