package com.aeso.source.view.menu.recrutador.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.recrutador.vagas.MenuVisualizarVagaEspecifica;

import java.util.List;

public class MenuVisualizarCandidaturasRelacionadas extends Menu {

    private final CandidaturaController candidaturaController;
    private final CurriculoController curriculoController;
    private final SessaoUsuario sessaoUsuario;
    private final VagaResponse vagaResponse;

    public MenuVisualizarCandidaturasRelacionadas(Leitor leitor, CandidaturaController candidaturaController, CurriculoController curriculoController, SessaoUsuario sessaoUsuario, VagaResponse vagaResponse) {
        super(leitor);
        this.candidaturaController = candidaturaController;
        this.curriculoController = curriculoController;
        this.sessaoUsuario = sessaoUsuario;
        this.vagaResponse = vagaResponse;
    }


    @Override
    public void executarMenu() {
        List<VisualizarCandidaturasRelacionadasResponse> candidaturas  = candidaturaController.pegarCandidaturasPorVaga(vagaResponse.id());

        if (candidaturas.isEmpty()) {
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("                 Nenhuma candidatura encontrada para suas vaga.");
            System.out.println("--------------------------------------------------------------------------------");
            setProximoMenu(new MenuVisualizarVagaEspecifica(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, vagaResponse));
            return;
        }

        chamarMenuPrincipal(candidaturas);
    }


    public void chamarMenuPrincipal (List<VisualizarCandidaturasRelacionadasResponse> candidaturas){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" CANDIDATURAS RELACIONADAS");
        System.out.println("--------------------------------------------------------------------------------");

        int index = 1;
        for (VisualizarCandidaturasRelacionadasResponse candidatura : candidaturas) {
            System.out.printf("%d - %s (%s)%n", index++, candidatura.nomeCandidato(), candidatura.escolaridade());
        }

        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        if (escolha > 0 && escolha <= candidaturas.size()) {
            VisualizarCandidaturasRelacionadasResponse visualizarCandidaturasRelacionadasResponse = candidaturas.get(escolha - 1);

            var candidaturaSelecionada = curriculoController.pegarCurriculo(visualizarCandidaturasRelacionadasResponse.id());

            setProximoMenu(new MenuVisualizarCandidaturaEspecifica(getLeitor(), candidaturaController, sessaoUsuario, candidaturaSelecionada, CurriculoBeansUtil.pegarCurriculoController(), vagaResponse));

            return;
        }

        setProximoMenu(new MenuVisualizarVagaEspecifica(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, vagaResponse));

    }

}
