package com.aeso.source.view.menu.autenticacao;

import com.aeso.source.controller.AutenticacaoController;
import com.aeso.source.dto.autenticacao.UsuarioLoginRequest;
import com.aeso.source.infrastructure.util.beans.AutenticacaoBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;
import com.aeso.source.view.menu.administrador.MenuPrincipalAdministrator;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;
import com.aeso.source.view.menu.recrutador.MenuPrincipalRecrutador;

public class MenuLogin extends Menu {

    private final AutenticacaoController autenticacaoController;

    public MenuLogin(Leitor leitor, AutenticacaoController autenticacaoController) {
        super(leitor);
        this.autenticacaoController = autenticacaoController;
    }

    @Override
    public void executarMenu() {
        var usuarioLoginRequest = chamarMenu();

        if(usuarioLoginRequest == null){
            System.out.println("| Cancelando login.. ");
            setProximoMenu(new MenuGeral(getLeitor()));
            return;
        }

        var usuarioLoginResponse = autenticacaoController.login(usuarioLoginRequest);

        System.out.println("| Login realizado com sucesso");

        System.out.println("--------------------------------------------------------------------------------");

        SessaoUsuario sessaoUsuario = new SessaoUsuario(usuarioLoginResponse.usuarioId());

        Menu menu = switch(usuarioLoginResponse.tipoUsuario()){
            case CANDIDATO -> new MenuPrincipalCandidato(getLeitor(), sessaoUsuario);
            case RECRUTADOR -> new MenuPrincipalRecrutador(getLeitor(), sessaoUsuario);
            case ADMINISTRADOR -> new MenuPrincipalAdministrator(getLeitor(), sessaoUsuario);
        };

        setProximoMenu(menu);

    }

    private UsuarioLoginRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                LOGIN");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite os dados para fazer o login: ( digite 0 para cancelar operação ) ");

        System.out.print("\n Email: ");
        String email = getLeitor().nextLine();

        if(email.equals("0")) return null;

        System.out.print(" Senha: ");
        String senha = getLeitor().nextLine();

        return new UsuarioLoginRequest(email, senha);

    }

}
