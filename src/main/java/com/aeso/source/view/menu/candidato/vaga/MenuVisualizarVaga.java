package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

import java.time.format.DateTimeFormatter;

public class MenuVisualizarVaga extends Menu {

    private final VagaController vagaController;
    private final VagaResponse vagaResponse;
    private final SessaoUsuario sessaoUsuario;
    private final Filtro filtro;

    private final Filtro filtro;

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public MenuVisualizarVaga(Leitor leitor, VagaController vagaController, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario, Filtro filtro) {
        super(leitor);
        this.vagaController = vagaController;
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
        this.filtro = filtro;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        Menu menu = switch (entrada.trim().toUpperCase()){
            case "0" -> new MenuVagasCandidatos(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, filtro);
            case "1" -> new MenuCandidatarVaga(getLeitor(), vagaResponse, sessaoUsuario, CurriculoBeansUtil.pegarCurriculoController(), CandidaturaBeansUtil.pegarCandidaturaController(), filtro);
            default -> this;
        };

        setProximoMenu(menu);
    }


    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                 VAGAS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Título: " +vagaResponse.titulo());
        System.out.println(" Descrição: " + ConsoleUtil.formatarTexto(vagaResponse.descricao(), 0, 80));
        System.out.println(" Empresa: " + vagaResponse.empresa().getNome());
        System.out.println("\n Modelo de trabalho: " + vagaResponse.modeloDeTrabalho());
        System.out.println(" Tipo vaga: " + vagaResponse.tipoVaga());
        System.out.println("\n Data publicação: " + vagaResponse.dataPublicacao().format(FORMATADOR_DATA));
        System.out.println(" Aberto até: " + vagaResponse.abertaAte());

        System.out.println("\n Requisitos: ");
        vagaResponse.requisitos().forEach(tag -> System.out.println(" " + tag.getValor()));
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println(" 1- CANDIDATAR-SE");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }
}
