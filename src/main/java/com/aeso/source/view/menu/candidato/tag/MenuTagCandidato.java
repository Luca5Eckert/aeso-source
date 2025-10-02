package com.aeso.source.view.menu.candidato.tag;

import com.aeso.source.controller.TagController;
import com.aeso.source.dto.tag.TagAdicionarRequest;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuTagCandidato extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final TagController tagController;

    public MenuTagCandidato(Leitor leitor, SessaoUsuario sessaoUsuario, TagController tagController) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.tagController = tagController;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        switch(entrada.toUpperCase()){
            case "0" -> sair();
            case "1" -> visualizarTags();
            case "2" -> adicionarTag();
        }


    }

    private void adicionarTag() {
        var tags = tagController.buscarTags();

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               PREFERÊNCIA" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Selecione para adicionar: ");

        ConsoleUtil.imprimirLista(tags);

        System.out.println("--------------------------------------------------------------------------------");

        String entrada = getLeitor().nextLine();

        if(verificarSeUsuarioSelecionouTag(entrada, tags)){
            var tag = tags.get(Integer.parseInt(entrada)-1);
            tagController.adicionarAssociacaoTagUsuario(tag.toString(), sessaoUsuario.getIdSessao());
            System.out.println(" Preferência adicionada com sucesso");
        }

        setProximoMenu(this);

    }

    private void visualizarTags() {
        var tags = tagController.buscarTagsAssociadasEmUsuario(sessaoUsuario.getIdSessao());

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               TAGS" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite o número de uma tag para apagar: ");

        ConsoleUtil.imprimirLista(tags);

        System.out.println("--------------------------------------------------------------------------------");

        String entrada = getLeitor().nextLine();

        if(verificarSeUsuarioSelecionouTag(entrada, tags)){
            var tag = tags.get(Integer.parseInt(entrada)-1);
            tagController.deletarAssociacaoComUsuario(tag.toString(), sessaoUsuario.getIdSessao());
            System.out.println(" Tag apagada com sucesso");
        }

        setProximoMenu(this);
    }

    private boolean verificarSeUsuarioSelecionouTag(String entrada, List<?> lista) {
        if(!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        return num <= lista.size() && num > 0;
    }

    private void sair() {
        System.out.println(" Voltando");
        setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               PREFERÊNCIA" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0- Sair");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1- Visualizar preferências associadas");
        System.out.println(" 2- Adicionar preferências");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }

}
