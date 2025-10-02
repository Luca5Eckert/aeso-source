package com.aeso.source.view.menu.administrador.recrutador;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuVisualizarRecrutador extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final UsuarioController recrutadorController;
    private final UsuarioResponse recrutadorResponse;

    public MenuVisualizarRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController recrutadorController, UsuarioResponse recrutadorResponse, Menu proximoMenu) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.recrutadorController = recrutadorController;
        this.recrutadorResponse = recrutadorResponse;
        setProximoMenu(proximoMenu);
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada.trim().toUpperCase()) {
            case "0" -> devolverProximoMenu();
            case "1" -> new MenuEditarRecrutador(getLeitor(), sessaoUsuario, recrutadorController, recrutadorResponse);
            case "2" -> deletarRecrutador();
            default -> this;
        };

        setProximoMenu(menu);
    }

    private Menu deletarRecrutador() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Confirmar exclusão do recrutador: " + recrutadorResponse.id());
        System.out.println(" 1 - Sim");
        System.out.println(" 2 - Não");
        System.out.println("--------------------------------------------------------------------------------");

        int confirmacao = getLeitor().nextInt();

        switch (confirmacao){
            case 1 -> {
                recrutadorController.deletarPorId(recrutadorResponse.id());
                System.out.println("| Recrutador deletado com sucesso");
            }
            case 2 -> System.out.println("| Operação cancelada com sucesso");
        }

        return this;
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                        DETALHES DO RECRUTADOR");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" ID: " + recrutadorResponse.id());
        System.out.println(" Nome: " + recrutadorResponse.nome());
        System.out.println(" Email: " + recrutadorResponse.email());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Editar");
        System.out.println(" 2 - Adicionar Empresa a Recrutador");
        System.out.println(" 2 - Excluir");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }
}
