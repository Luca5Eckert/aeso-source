package com.aeso.source.view.menu.administrador.empresa;

import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.administrador.MenuPrincipalAdministrator;

public class MenuGerenciarEmpresas extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuGerenciarEmpresas(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada) {
            case "0" -> new MenuPrincipalAdministrator(getLeitor(), sessaoUsuario); // Volta para o menu admin
            case "1" -> new MenuListarEmpresas(getLeitor(), sessaoUsuario, EmpresaBeansUtil.pegarInstanciaEmpresaController());
            case "2" -> new MenuCadastrarEmpresa(getLeitor(), sessaoUsuario, EmpresaBeansUtil.pegarInstanciaEmpresaController(), this);
            default -> this;
        };

        setProximoMenu(menu);
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                         GERENCIAMENTO DE EMPRESAS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0- Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1- Listar todas as empresas");
        System.out.println(" 2- Cadastrar nova empresa");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }
}