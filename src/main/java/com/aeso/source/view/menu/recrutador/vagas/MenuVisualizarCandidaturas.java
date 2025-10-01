package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.MenuManager;
import com.aeso.source.view.MenuProvider;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.recrutador.candidatura.MenuVisualizarCandidaturasRelacionadas;

import java.util.List;

public class MenuVisualizarCandidaturas extends Menu {

    private final VagaController vagaController;
    private final SessaoUsuario sessaoUsuario;
    private final VagaResponse vagaSelecionada;

    public MenuVisualizarCandidaturas(Leitor leitor, VagaController vagaController, SessaoUsuario sessaoUsuario, VagaResponse vagaSelecionada) {
        super(leitor);
        this.vagaController = vagaController;
        this.sessaoUsuario = sessaoUsuario;
        this.vagaSelecionada = vagaSelecionada;
    }


    @Override
    public void executarMenu() {
        visualizarDetalhesVagas(vagaSelecionada);
    }

    private void visualizarDetalhesVagas(VagaResponse vaga) {
        while (true) {
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("Detalhes da Vaga");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("Título: " + vaga.titulo());
            System.out.println("Empresa: " + vaga.empresa().getNome().value());
            System.out.println("Descrição: " + vaga.descricao());
            System.out.println("Tipo: " + vaga.tipoVaga().name());
            System.out.println("--------------------------------------------------------------------------------");

            System.out.println("1 - Visualizar candidaturas associadas");
            System.out.println("0 - Voltar");

            int escolha = getLeitor().nextInt();

            if (escolha == 1) {
                setProximoMenu(new MenuVisualizarCandidaturasRelacionadas(getLeitor(), CandidaturaBeansUtil.pegarCandidaturaController(), sessaoUsuario, vaga));
                return;
            } else if (escolha == 0) {
                setProximoMenu(new MenuVizualizarVagasRelacionadas(getLeitor(), vagaController, sessaoUsuario));
                return;
            } else {
                System.out.println("| Opção inválida. Tente novamente.");
            }
        }
    }
}