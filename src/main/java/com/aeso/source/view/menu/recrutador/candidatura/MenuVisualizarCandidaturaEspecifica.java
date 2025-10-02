package com.aeso.source.view.menu.recrutador.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.CandidaturaAlterarStatusRequest;
import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

public class MenuVisualizarCandidaturaEspecifica extends Menu {

    private final CandidaturaController candidaturaController;
    private final SessaoUsuario sessaoUsuario;
    private final VisualizarCurriculoResponse visualizarCurriculoResponse;
    private final CurriculoController curriculoController;
    private final VagaResponse vagaResponse;

    public MenuVisualizarCandidaturaEspecifica(Leitor leitor, CandidaturaController candidaturaController, SessaoUsuario sessaoUsuario, VisualizarCurriculoResponse visualizarCurriculoResponse, CurriculoController curriculoController, VagaResponse vagaResponse) {
        super(leitor);
        this.candidaturaController = candidaturaController;
        this.sessaoUsuario = sessaoUsuario;
        this.visualizarCurriculoResponse = visualizarCurriculoResponse;
        this.curriculoController = curriculoController;
        this.vagaResponse = vagaResponse;
    }

    @Override
    public void executarMenu() {
        String entrada = chamarMenuPrincipal();

        Menu menu = switch (entrada.toUpperCase()){
            case "0" -> voltar();
            case "1" -> editarEstadoCandidatura();
            default -> this;
        };

        setProximoMenu(menu);
    }

    private Menu editarEstadoCandidatura() {
        var tiposEstadosCandidaturas = EstadoCandidatura.pegarValores();
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Para qual estado deseja alterar ( Atual: " + visualizarCurriculoResponse.estadoCandidatura() + " ) :");

        ConsoleUtil.imprimirLista(tiposEstadosCandidaturas);

        int escolha = getLeitor().nextInt();

        System.out.println("--------------------------------------------------------------------------------");

        EstadoCandidatura estadoCandidatura = EstadoCandidatura.pegarValor(escolha - 1);

        var candidaturaAlterarEstadoRequest = new CandidaturaAlterarStatusRequest(visualizarCurriculoResponse.idCandidatura(), estadoCandidatura);
        candidaturaController.alterarEstadoCandidatura(candidaturaAlterarEstadoRequest, sessaoUsuario.getIdSessao());

        System.out.println("| Alterado com sucesso");

        return new MenuVisualizarCandidaturaEspecifica(getLeitor(), candidaturaController, sessaoUsuario, curriculoController.pegarCurriculo(visualizarCurriculoResponse.idCandidatura()), CurriculoBeansUtil.pegarCurriculoController(), vagaResponse);
    }

    private Menu voltar() {
        System.out.println("| Voltando ");
        return new MenuVisualizarCandidaturasRelacionadas(getLeitor(), CandidaturaBeansUtil.pegarCandidaturaController(), CurriculoBeansUtil.pegarCurriculoController(), sessaoUsuario, vagaResponse);
    }

    public String chamarMenuPrincipal (){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              CANDIDATURA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println(" Título Vaga: " + visualizarCurriculoResponse.tituloVaga());
        System.out.println(" Nome candidato: " + visualizarCurriculoResponse.nomeUsuario());
        System.out.println("\n Formação: " + visualizarCurriculoResponse.formacao());
        System.out.println(" Escolariedade: " + visualizarCurriculoResponse.escolaridade());
        System.out.println(" Descrição: " + ConsoleUtil.formatarTexto(visualizarCurriculoResponse.descricao(), 0, 80));
        System.out.println("\n Estado da Candidatura: " + visualizarCurriculoResponse.estadoCandidatura());

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Editar Estado Candidatura");
        System.out.println("--------------------------------------------------------------------------------");


        return getLeitor().nextLine();

    }
}
