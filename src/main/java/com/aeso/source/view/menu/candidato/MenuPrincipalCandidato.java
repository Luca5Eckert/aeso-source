package com.aeso.source.view.menu.candidato;

import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;
import com.aeso.source.view.menu.candidato.candidatura.MenuCandidatura;
import com.aeso.source.view.menu.candidato.curriculo.MenuCurriculo;
import com.aeso.source.view.menu.candidato.tag.MenuTagCandidato;
import com.aeso.source.view.menu.candidato.vaga.MenuVagasCandidatos;

import java.util.HashMap;

public class MenuPrincipalCandidato extends Menu {

    private final SessaoUsuario sessaoUsuario;

    public MenuPrincipalCandidato(Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada){
            case "0" -> new MenuGeral(getLeitor());
            case "1" -> new MenuVagasCandidatos(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, new Filtro(new HashMap<>()));
            case "2" -> new MenuCurriculo(getLeitor(), CurriculoBeansUtil.pegarCurriculoController(), sessaoUsuario);
            case "3" -> new MenuCandidatura(getLeitor(), sessaoUsuario, CandidaturaBeansUtil.pegarCandidaturaController());
            case "4" -> new MenuTagCandidato(getLeitor(), sessaoUsuario, TagBeansUtil.pegarInstanciaDeTagController());
            default -> this;
        };

        setProximoMenu(menu);
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              MENU PRINCIPAL");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0- Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1- Vagas");
        System.out.println(" 2- Curriculos");
        System.out.println(" 3- Candidaturas");
        System.out.println(" 4- Preferências");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }
}
