package com.aeso.source.view;

import com.aeso.source.view.menu.Menu;

public class MenuProvider {

    private Menu menu;

    public MenuProvider(Menu menu){
        this.menu = menu;
    }

    public void executarMenu(){
        try {

            menu.executarMenu();
            menu = menu.devolverProximoMenu();

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());;
        }

    }

    public boolean verificarContinuidade(){
        return menu != null;
    }

}
