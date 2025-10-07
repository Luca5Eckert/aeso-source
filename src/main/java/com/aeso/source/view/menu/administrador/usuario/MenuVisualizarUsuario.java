package com.aeso.source.view.menu.administrador.usuario;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.UsuarioBeansUtil;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.administrador.empresa.MenuListarEmpresas;

import java.time.format.DateTimeFormatter;

public class MenuVisualizarUsuario extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final UsuarioController usuarioController;
    private final UsuarioResponse usuarioResponse;

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuVisualizarUsuario(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController, UsuarioResponse usuarioResponse) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.usuarioController = usuarioController;
        this.usuarioResponse = usuarioResponse;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada.trim().toUpperCase()) {
            case "0" -> new MenuListarUsuarios(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController());
            case "1" -> new MenuEditarUsuario(getLeitor(), sessaoUsuario, usuarioController, usuarioResponse, devolverProximoMenu());
            case "2" -> deletarUsuario();
            case "3" -> adicionarEmpresa();
            default -> this;
        };

        setProximoMenu(menu);
    }

    private Menu deletarUsuario() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Confirmar exclusão do usuário: " + usuarioResponse.id());
        System.out.println(" 1 - Sim");
        System.out.println(" 2 - Não");
        System.out.println("--------------------------------------------------------------------------------");

        int confirmacao = getLeitor().nextInt();

        switch (confirmacao){
            case 1 -> {
                usuarioController.deletarPorId(usuarioResponse.id());
                System.out.println("| Usuario deletado com sucesso");
            }
            case 2 -> System.out.println("| Operação cancelada com sucesso");
        }

        return new MenuListarUsuarios(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController());
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                        DETALHES DO USUÁRIO");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" ID: " + usuarioResponse.id());
        System.out.println(" Nome: " + usuarioResponse.nome());
        System.out.println(" Email: " + usuarioResponse.email());
        System.out.println("\n CPF: " + usuarioResponse.cpf() );
        System.out.println(" Ano Aniversário em: " + usuarioResponse.dataNascimento().format(FORMATADOR_DATA));
        System.out.println("\n Tipo: " + usuarioResponse.tipo());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Editar");
        System.out.println(" 2 - Excluir");
        if(usuarioResponse.tipo() == TipoUsuario.RECRUTADOR) System.out.println(" 3 - Adicionar a uma empresa");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }

    private Menu adicionarEmpresa() {
        if(usuarioResponse.tipo() == TipoUsuario.RECRUTADOR){
            return new MenuAdicionarEmpresaAssociada(getLeitor(), sessaoUsuario, usuarioResponse, UsuarioBeansUtil.pegarInstanciaUsuarioController(), devolverProximoMenu(), EmpresaBeansUtil.pegarInstanciaEmpresaController());
        }
        return this;
    }
}
