package com.aeso.source.view.menu.autenticao;

import com.aeso.source.controller.AutenticacaoController;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;

public class MenuLogin extends Menu {

    private final AutenticacaoController autenticacaoController;

    public MenuLogin(Leitor leitor, AutenticacaoController autenticacaoController) {
        super(leitor);
        this.autenticacaoController = autenticacaoController;
    }

    @Override
    public void executarMenu() {
    }
}
