package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;

import java.util.List;

public class MenuVisualizarEmpresasRelacionadas extends Menu {

    private final EmpresaController empresaController;
    private final SessaoUsuario sessaoUsuario;

    protected MenuVisualizarEmpresasRelacionadas(Leitor leitor, EmpresaController empresaController, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.empresaController = empresaController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println("                                 EMPRESAS RELACIONADAS                                    ");
        System.out.println("--------------------------------------------------------------------------------------------");

        long idRecrutador = sessaoUsuario.getIdSessao();

        List<EmpresaResponse> empresas = empresaController.pegarEmpresaIdUsuario(idRecrutador);

        if (empresas.isEmpty()) {
            System.out.println("| Nenhuma empresa encontrada associada ao seu usuário.");
        } else {
            System.out.println("| Total de empresas encontradas: ");
            System.out.println("--------------------------------------------------------------------------------------------");

            ConsoleUtil.imprimirLista(empresas);
        }

        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println("| Digite qualquer tecla para voltar ao Menu Geral.");
        getLeitor().nextLine();

        setProximoMenu(new MenuGeral(getLeitor()));
    }

    public static void main(String[] args) {
        Menu menu = new MenuVisualizarEmpresasRelacionadas(new Leitor(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), new SessaoUsuario(3));
        menu.executarMenu();
    }
}