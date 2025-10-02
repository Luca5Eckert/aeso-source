package com.aeso.source.view.menu.admin.empresa;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaResponse; // Supondo a existência deste DTO
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.administrador.empresa.MenuEditarEmpresa;

public class MenuVisualizarEmpresa extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final EmpresaController empresaController;
    private final EmpresaResponse empresaResponse;

    public MenuVisualizarEmpresa(Leitor leitor, SessaoUsuario sessaoUsuario, EmpresaController empresaController, EmpresaResponse empresaResponse, Menu proximoMenu) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.empresaController = empresaController;
        this.empresaResponse = empresaResponse;
        setProximoMenu(proximoMenu);
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada.trim().toUpperCase()) {
            case "0" -> devolverProximoMenu();
            case "1" ->
                    new MenuEditarEmpresa(getLeitor(), empresaController, empresaResponse, sessaoUsuario, this);
            case "2" -> deletarEmpresa();
            default -> this;
        };

        setProximoMenu(menu);
    }

    private Menu deletarEmpresa() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Confirmar exclusão do recrutador: " + empresaResponse.id());
        System.out.println(" 1 - Sim");
        System.out.println(" 2 - Não");
        System.out.println("--------------------------------------------------------------------------------");

        int confirmacao = getLeitor().nextInt();

        switch (confirmacao) {
            case 1 -> {
                empresaController.deletarPorId(empresaResponse.id());
                System.out.println("| Recrutador deletado com sucesso");
            }
            case 2 -> System.out.println("| Operação cancelada com sucesso");
        }

        return this;
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                         DETALHES DA EMPRESA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" ID: " + empresaResponse.id());
        System.out.println(" Nome: " + empresaResponse.nome());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Editar");
        System.out.println(" 2 - Excluir");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }
}