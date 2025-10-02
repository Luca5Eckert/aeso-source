package com.aeso.source.view.menu.administrador.usuario;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuListarUsuarios extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final UsuarioController usuarioController;
    private List<UsuarioResponse> usuariosCache;

    public MenuListarUsuarios(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.usuarioController = usuarioController;
    }

    @Override
    public void executarMenu() {
        if (usuariosCache == null) {
            usuariosCache = usuarioController.pegarUsuarios();
        }

        String entrada = chamarMenu(usuariosCache);

        if (verificarSeUsuarioEscolheuUsuario(entrada, usuariosCache)) {
            return;
        }

        switch (entrada.trim().toUpperCase()) {
            case "0" -> setProximoMenu(new MenuGerenciarUsuarios(getLeitor(), sessaoUsuario));
            case "R" -> recarregarUsuarios();
            default -> setProximoMenu(this);
        }
    }

    private void recarregarUsuarios() {
        this.usuariosCache = usuarioController.pegarUsuarios();
        setProximoMenu(this);
    }

    private String chamarMenu(List<UsuarioResponse> usuarios) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                          LISTA DE USUARIOS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" R - Recarregar");
        System.out.println("\n Digite o número do usuario para ver mais detalhes:");
        System.out.println("--------------------------------------------------------------------------------");

        ConsoleUtil.imprimirLista(usuarios);

        System.out.println("--------------------------------------------------------------------------------");
        return getLeitor().nextLine();
    }

    private boolean verificarSeUsuarioEscolheuUsuario(String entrada, List<UsuarioResponse> usuarios) {
        if (!NumberUtils.isCreatable(entrada)) return false;

        int index = Integer.parseInt(entrada) - 1;

        if (index >= 0 && index < usuarios.size()) {
            var usuarioResponse = usuarios.get(index);

            setProximoMenu(new MenuVisualizarUsuario(getLeitor(), sessaoUsuario, usuarioController, usuarioResponse, this));
            return true;
        }
        return false;
    }
}