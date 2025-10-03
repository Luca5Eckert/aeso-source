package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.candidato.curriculo.MenuCurriculo;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuCandidatarVaga extends Menu {

    private final VagaResponse vagaResponse;
    private final SessaoUsuario sessaoUsuario;
    private final CurriculoController curriculoController;
    private final CandidaturaController candidaturaController;

    private final Filtro filtro;


    protected MenuCandidatarVaga(Leitor leitor, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario, CurriculoController curriculoController, CandidaturaController candidaturaController, Filtro filtro) {
        super(leitor);
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
        this.curriculoController = curriculoController;
        this.candidaturaController = candidaturaController;
        this.filtro = filtro;
    }


    @Override
    public void executarMenu() {
        var lista = curriculoController.pegarCurriculoIdUsuario(sessaoUsuario.getIdSessao());

        var entrada = chamarMenu(lista);

        switch(entrada.toUpperCase()){
            case "0" -> setProximoMenu(new MenuVisualizarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), vagaResponse, sessaoUsuario, filtro));
            case "A" -> adicionarCurriculo();
            default -> pegarCurriculo(lista, entrada);
        };

    }

    private String chamarMenu(List<CurriculoResponse> lista) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CANDIDATAR-SE" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Vaga: " + vagaResponse.titulo());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" A - Adicionar curriculo ");
        System.out.println(" Escolha um curriculo para a vaga: ");

        ConsoleUtil.imprimirLista(lista);

        return getLeitor().nextLine();

    }

    private void pegarCurriculo(List<CurriculoResponse> lista, String entrada) {

        if(verificarSeUsuarioEscolheuCurriculo(entrada, lista)){
            var idCurriculo = lista.get(Integer.parseInt(entrada) - 1).id();

            var candidaturaAdicionarRequest = new CandidaturaAdicionarRequest(idCurriculo, vagaResponse.id());

            candidaturaController.adicionar(candidaturaAdicionarRequest, sessaoUsuario.getIdSessao());

            System.out.println("| Candidatura adicionada com sucesso");

            setProximoMenu(new MenuVisualizarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), vagaResponse, sessaoUsuario, filtro));

            return;
        }

        setProximoMenu(this);
    }

    private void adicionarCurriculo() {
        new MenuCurriculo(getLeitor(), curriculoController, sessaoUsuario).adicionarCurriculo();

        setProximoMenu(this);
    }

    private boolean verificarSeUsuarioEscolheuCurriculo(String entrada, List<?> lista) {
        if(!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        return num <= lista.size() && num > 0;
    }

    public static void main(String[] args) {

    }


}
