package com.aeso.source.view.menu.recrutador;

import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;
import com.aeso.source.view.menu.recrutador.vagas.MenuCriarVaga;
import com.aeso.source.view.menu.recrutador.empresa.MenuVisualizarEmpresasRelacionadas;
import com.aeso.source.view.menu.recrutador.vagas.MenuVizualizarVagasRelacionadas;

public class MenuPrincipalRecrutador extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuPrincipalRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada){
            case "0" -> new MenuGeral(getLeitor());
            case "1" -> new MenuCriarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), TagBeansUtil.pegarInstanciaDeTagController(), sessaoUsuario);
            case "2" -> new MenuVizualizarVagasRelacionadas(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario);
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
        System.out.println(" 1- Criar Vaga");
        System.out.println(" 2- Visualizar vagas");
        System.out.println(" 3- Empresas em que trabalha");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }
}
