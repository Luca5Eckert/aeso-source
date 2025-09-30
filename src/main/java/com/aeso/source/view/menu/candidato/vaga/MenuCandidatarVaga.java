package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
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


    protected MenuCandidatarVaga(Leitor leitor, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario, CurriculoController curriculoController, CandidaturaController candidaturaController, Menu menu) {
        super(leitor);
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
        this.curriculoController = curriculoController;
        this.candidaturaController = candidaturaController;
        setProximoMenu(menu);
    }


    @Override
    public void executarMenu() {
        var curriculoAdicionarRequest = chamarMenu();

        if(curriculoAdicionarRequest == null) {
            setProximoMenu(new MenuVisualizarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), vagaResponse, sessaoUsuario, devolverProximoMenu()));
            return;
        }

        candidaturaController.adicionar(curriculoAdicionarRequest, sessaoUsuario.getIdSessao());

        System.out.println(" | Candidatado com sucesso para vaga");

    }

    private CandidaturaAdicionarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CANDIDATAR-SE" );
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Vaga: " + vagaResponse.titulo());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" Escolha um curriculo para a vaga: ");
        var curriculoEscolhido = pegarCurriculo();

        if(curriculoEscolhido == null) return null;

        return new CandidaturaAdicionarRequest(curriculoEscolhido.id(), vagaResponse.id());
    }

    private CurriculoResponse pegarCurriculo() {
        var lista = curriculoController.pegarCurriculoIdUsuario(sessaoUsuario.getIdSessao());

        ConsoleUtil.imprimirLista(lista);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite um número de um curriculo: ");
        System.out.println(" A - Adicionar outro curriculo");

        String entrada = getLeitor().nextLine();

        if(verificarSeUsuarioEscolheuCurriculo(entrada, lista)){
            return lista.get(Integer.parseInt(entrada) - 1);
        }

        return switch(entrada.toUpperCase()){
            case "A" -> adicionarCurriculo();
            case "O" -> null;
            default -> null;
        };

    }

    private CurriculoResponse adicionarCurriculo() {
        new MenuCurriculo(getLeitor(), curriculoController, sessaoUsuario).executarMenu();

        setProximoMenu(this);

        return pegarCurriculo();
    }

    private boolean verificarSeUsuarioEscolheuCurriculo(String entrada, List<?> lista) {
        if(!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        return num <= lista.size() && num > 0;
    }

    public static void main(String[] args) {

    }

}
