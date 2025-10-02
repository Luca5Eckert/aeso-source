package com.aeso.source.view.menu.administrador.empresa;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaAtualizarRequest;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.admin.empresa.MenuVisualizarEmpresa;

public class MenuEditarEmpresa extends Menu {

    private final EmpresaController empresaController;
    private final EmpresaResponse empresaOriginal;
    private final SessaoUsuario sessaoUsuario;

    public MenuEditarEmpresa(Leitor leitor, EmpresaController empresaController, EmpresaResponse empresaOriginal, SessaoUsuario sessaoUsuario, Menu proximoMenu) {
        super(leitor);
        this.empresaController = empresaController;
        this.empresaOriginal = empresaOriginal;
        this.sessaoUsuario = sessaoUsuario;
        setProximoMenu(proximoMenu);
    }


    @Override
    public void executarMenu() {
        var empresaAtualizarRequest = chamarMenu();

        if (empresaAtualizarRequest == null) {
            System.out.println("\n| Edição cancelada.");
            setProximoMenu(new MenuVisualizarEmpresa(getLeitor(), sessaoUsuario, EmpresaBeansUtil.pegarInstanciaEmpresaController(), empresaOriginal));
            return;
        }

        empresaController.atualizarEmpresa(empresaAtualizarRequest);
        System.out.println("\n| Empresa atualizada com sucesso!");

        setProximoMenu(new MenuVisualizarEmpresa(getLeitor(), sessaoUsuario, EmpresaBeansUtil.pegarInstanciaEmpresaController(), empresaOriginal));

    }

    private EmpresaAtualizarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                             EDITAR EMPRESA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Pressione ENTER para manter o valor atual. Digite '0' para cancelar.");

        System.out.println("\n Nome atual: " + empresaOriginal.nome().value());
        System.out.print(" Novo nome: ");
        String novoNomeStr = getLeitor().nextLine();

        if (novoNomeStr.equals("0")) return null;
        String novoNome = novoNomeStr.isBlank() ? empresaOriginal.nome().value() : novoNomeStr;

        System.out.println("\n Localização atual: " + empresaOriginal.localizacao());
        System.out.print(" Nova localização: ");
        String novaLocalizacao = getLeitor().nextLine();

        novaLocalizacao = novoNomeStr.isBlank() ? empresaOriginal.nome().value() : novaLocalizacao;

        return new EmpresaAtualizarRequest(empresaOriginal.id(), novoNome, novaLocalizacao);
    }
}