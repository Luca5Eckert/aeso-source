package com.aeso.source.view.menu.administrador;

import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;
import com.aeso.source.view.menu.admin.empresa.MenuGerenciarEmpresas;
import com.aeso.source.view.menu.administrador.empresa.MenuGerenciarEmpresas;
import com.aeso.source.view.menu.administrador.recrutador.MenuGerenciarRecrutador;
import com.aeso.source.view.menu.recrutador.empresa.MenuVisualizarEmpresasRelacionadas;
import com.aeso.source.view.menu.recrutador.vagas.MenuCriarVaga;
import com.aeso.source.view.menu.recrutador.vagas.MenuVizualizarVagasRelacionadas;

public class MenuPrincipalAdministrator extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuPrincipalAdministrator(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada){
            case "0" -> new MenuGeral(getLeitor());
            case "1" -> new MenuGerenciarRecrutador(getLeitor(), sessaoUsuario);
            case "2" -> new MenuGerenciarEmpresas(getLeitor(), sessaoUsuario);
            case "3" -> new MenuVisualizarEmpresasRelacionadas(getLeitor(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), sessaoUsuario);
            default -> this;
        };

        setProximoMenu(menu);
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              MENU PRINCIPAL");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0- Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1- Gerenciar Recrutadores");
        System.out.println(" 2- Gerenciar Empresas");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }
}
