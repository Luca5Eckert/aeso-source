package com.aeso.source.view.menu.administrador.empresa;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.admin.empresa.MenuVisualizarEmpresa;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuListarEmpresas extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final EmpresaController empresaController;
    private List<EmpresaResponse> empresasCache;

    public MenuListarEmpresas(Leitor leitor, SessaoUsuario sessaoUsuario, EmpresaController empresaController) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.empresaController = empresaController;
    }

    @Override
    public void executarMenu() {
        if (empresasCache == null) {
            empresasCache = empresaController.pegarEmpresas();
        }

        String entrada = chamarMenu(empresasCache);

        if (verificarSeUsuarioEscolheuEmpresa(entrada, empresasCache)) {
            return;
        }

        switch (entrada.trim().toUpperCase()) {
            case "0" -> setProximoMenu(new MenuGerenciarEmpresas(getLeitor(), sessaoUsuario));
            case "R" -> recarregarEmpresas();
            default -> setProximoMenu(this);
        }
    }

    private void recarregarEmpresas() {
        this.empresasCache = empresaController.pegarEmpresas();
        setProximoMenu(this);
    }

    private String chamarMenu(List<EmpresaResponse> empresas) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                            LISTA DE EMPRESAS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" R - Recarregar");
        System.out.println("\n Digite o número da empresa para ver mais detalhes:");
        System.out.println("--------------------------------------------------------------------------------");

        ConsoleUtil.imprimirLista(empresas);

        System.out.println("--------------------------------------------------------------------------------");
        return getLeitor().nextLine();
    }

    private boolean verificarSeUsuarioEscolheuEmpresa(String entrada, List<EmpresaResponse> empresas) {
        if (!NumberUtils.isCreatable(entrada)) return false;

        int index = Integer.parseInt(entrada) - 1;

        if (index >= 0 && index < empresas.size()) {
            var empresaResponse = empresas.get(index);
            setProximoMenu(new MenuVisualizarEmpresa(getLeitor(), sessaoUsuario, empresaController, empresaResponse, this));
            return true;
        }
        return false;
    }
}