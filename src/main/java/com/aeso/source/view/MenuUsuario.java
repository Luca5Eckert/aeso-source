package com.aeso.source.view;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.UsuarioAdicionarRequest;
import com.aeso.source.model.Usuario;

public class MenuUsuario {

    private final UsuarioController usuarioController;

    public MenuUsuario(UsuarioController usuarioController) {
        this.usuarioController = usuarioController;
    }

    //chama menu para exibir informações
    //envia dto com dados para controller adicionar usuario
    public void executar() {
        System.out.println("MENU USUÁRIO");
        usuarioController.adicionarUsuario(new UsuarioAdicionarRequest());
    }
}
