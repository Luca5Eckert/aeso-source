package com.aeso.source.view.menu.recrutador.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.recrutador.vagas.MenuVisualizarCandidaturas;

import java.util.List;

public class MenuVisualizarCandidaturasRelacionadas extends Menu {

    private final CandidaturaController candidaturaController;
    private final SessaoUsuario sessaoUsuario;
    private final VagaResponse vagaResponse;



    public MenuVisualizarCandidaturasRelacionadas(Leitor leitor, CandidaturaController candidaturaController, SessaoUsuario sessaoUsuario, VagaResponse vagaResponse) {
        super(leitor);
        this.candidaturaController = candidaturaController;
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
            setProximoMenu(new MenuVisualizarCandidaturas(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, vagaResponse));
            return;
        }

        menuPrincipal(candidaturas);
    }


    public void menuPrincipal (List<VisualizarCandidaturasRelacionadasResponse> candidaturas){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" CANDIDATURAS RELACIONADAS");
        System.out.println("--------------------------------------------------------------------------------");

        int index = 1;
        for (VisualizarCandidaturasRelacionadasResponse candidatura : candidaturas) {
            System.out.printf("%d - %s (%s)%n", index++, candidatura.nomeCandidato(), candidatura.escolaridade());
        }

        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        if (escolha > 0 && escolha <= candidaturas.size()){
            VisualizarCandidaturasRelacionadasResponse visualizarCandidaturasRelacionadasResponse = candidaturas.get(escolha - 1);

            CandidaturaResponse candidaturaSelecionada = candidaturaController.buscarCandidaturaPorId(visualizarCandidaturasRelacionadasResponse.id());

            setProximoMenu(new MenuVisualizarCandidaturaEspecifica(getLeitor(), candidaturaController, sessaoUsuario, vagaResponse));
            visualizarDetalhesCandidatura(candidaturaSelecionada);
        } else {
            setProximoMenu(new MenuVisualizarCandidaturas(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, vagaResponse));
            setProximoMenu(devolverProximoMenu());
        }
    }

    private void visualizarDetalhesCandidatura(CandidaturaResponse candidatura) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Detalhes da Candidatura");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Nome: " + candidatura.curriculoCandidaturaResponse().nomeUsuario());
        System.out.println("Escolaridade: " + candidatura.curriculoCandidaturaResponse().escolaridade());
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println("1 - Visualizar curriculo");
        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        switch (escolha) {
            case 1 -> {
                System.out.println("| Mostrando curriculo da candidatura " + candidatura.curriculoCandidaturaResponse().escolaridade());
                setProximoMenu(new MenuVisualizarCandidaturasRelacionadas(getLeitor(), candidaturaController, sessaoUsuario, vagaResponse));
            }

            default -> {
                setProximoMenu(this);
            }
        }
    }
}
