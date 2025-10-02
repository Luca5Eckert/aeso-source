package com.aeso.source.view.menu.administrador.empresa;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaAtualizarRequest;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.model.empresa.valueobject.Nome;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuEditarEmpresa extends Menu {

    private final EmpresaController empresaController;
    private final EmpresaResponse empresaOriginal;

    public MenuEditarEmpresa(Leitor leitor, SessaoUsuario sessaoUsuario, EmpresaController empresaController, EmpresaResponse empresaOriginal) {
        super(leitor);
        this.empresaController = empresaController;
        this.empresaOriginal = empresaOriginal;
    }

    @Override
    public void executarMenu() {
        var empresaAtualizarRequest = chamarMenu();

        if (empresaAtualizarRequest == null) {
            System.out.println("\n| Edição cancelada.");
            return;
        }

        empresaController.atualizarEmpresa(empresaAtualizarRequest);
        System.out.println("\n| Empresa atualizada com sucesso!");

    }

    private EmpresaAtualizarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                             EDITAR EMPRESA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Pressione ENTER para manter o valor atual. Digite '0' para cancelar.");

        System.out.println("\nNome atual: " + empresaOriginal.nome().value());
        System.out.print("Novo nome: ");
        String novoNomeStr = getLeitor().nextLine();

        if (novoNomeStr.equals("0")) return null;
        String novoNome = novoNomeStr.isBlank() ? empresaOriginal.nome().value() : novoNomeStr;

        System.out.println("\nLocalização atual: " + empresaOriginal.localizacao());
        System.out.print("Nova localização: ");
        String novaLocalizacao = getLeitor().nextLine();

        novaLocalizacao = novoNomeStr.isBlank() ? empresaOriginal.nome().value() : novaLocalizacao;

        return new EmpresaAtualizarRequest(empresaOriginal.id(), novoNome, novaLocalizacao);
    }
}