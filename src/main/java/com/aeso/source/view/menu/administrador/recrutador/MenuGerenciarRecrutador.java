package com.aeso.source.view.menu.administrador.recrutador;

import com.aeso.source.infrastructure.util.beans.UsuarioBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.administrador.MenuPrincipalAdministrator;

public class MenuGerenciarRecrutador extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuGerenciarRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada) {
            case "0" -> new MenuPrincipalAdministrator(getLeitor(), sessaoUsuario);
            case "1" -> new MenuListarRecrutadores(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController());
            case "2" -> new MenuCadastrarRecrutador(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController());
            default -> this;
        };

        setProximoMenu(menu);
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                       GERENCIAMENTO DE RECRUTADORES");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0- Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1- Listar todos os recrutadores");
        System.out.println(" 2- Cadastrar novo recrutador");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }
}