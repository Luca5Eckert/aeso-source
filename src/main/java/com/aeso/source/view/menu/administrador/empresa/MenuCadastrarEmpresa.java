package com.aeso.source.view.menu.administrador.empresa;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.dto.empresa.EmpresaAdicionarRequest;
import com.aeso.source.model.empresa.valueobject.Nome;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuCadastrarEmpresa extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final EmpresaController empresaController;

    public MenuCadastrarEmpresa(Leitor leitor, SessaoUsuario sessaoUsuario, EmpresaController empresaController, Menu proximoMenu) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.empresaController = empresaController;
        setProximoMenu(proximoMenu);
    }

    @Override
    public void executarMenu() {
        var empresaAdicionar = chamarMenu();

        if(empresaAdicionar == null){
            System.out.println("| Operação cancelada");
            return;
        }

        empresaController.adicionar(empresaAdicionar);
        System.out.println("\n| Empresa cadastrada com sucesso!");

    }

    private EmpresaAdicionarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                         CADASTRAR NOVA EMPRESA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite os dados para cancelar a operação: ( 0 para cancelar operação )");

        System.out.print(" Digite o nome da empresa: ");
        String nome = getLeitor().nextLine();

        if(nome.equals("0")) return null;

        System.out.print(" Digite a localização (Cidade, Estado | Ex: São paulo - SP): ");
        String localizacao = getLeitor().nextLine();

        return new EmpresaAdicionarRequest(nome, localizacao);
    }
}