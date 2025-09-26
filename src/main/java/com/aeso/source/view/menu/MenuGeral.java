package com.aeso.source.view.menu;

import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.infrastructure.util.beans.AutenticacaoBeansUtil;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.autenticacao.MenuCadastro;
import com.aeso.source.view.menu.autenticacao.MenuLogin;

public class MenuGeral extends Menu {

    public MenuGeral(Leitor leitor) {
        super(leitor);
    }

    @Override
    public void executarMenu() {
        var entrada = chamarMenu();

        var menu = switch (entrada){
            case "1" -> new MenuLogin(getLeitor(), AutenticacaoBeansUtil.pegarAutenticacaoController());
            case "2" -> new MenuCadastro(getLeitor(), AutenticacaoBeansUtil.pegarAutenticacaoController());
            case "0" -> null;
            default -> this;
        };

        setProximoMenu(menu);
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                   GERAL");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Iniciar sessão");
        System.out.println(" 2 - Cadastrar-se ");
        System.out.println(" 0 - Sair");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }

}
