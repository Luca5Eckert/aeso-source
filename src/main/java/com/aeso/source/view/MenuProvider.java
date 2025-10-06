package com.aeso.source.view;

import com.aeso.source.exception.TratadorExcecoes;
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

        } catch (Exception e) {
            System.out.println(TratadorExcecoes.tratarExcecao(e));
        }

    }

    public boolean verificarContinuidade(){
        return menu != null;
    }

}
