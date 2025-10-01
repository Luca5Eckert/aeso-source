package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.dto.vaga.VizualizarVagasRelacionadasResponse;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.MenuManager;
import com.aeso.source.view.MenuProvider;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.recrutador.MenuPrincipalRecrutador;
import com.aeso.source.view.menu.recrutador.candidatura.MenuVisualizarCandidaturasRelacionadas;

import java.util.List;


public class MenuVizualizarVagasRelacionadas extends Menu {

    private final VagaController vagaController;
    private final SessaoUsuario sessaoUsuario;

    public MenuVizualizarVagasRelacionadas(Leitor leitor, VagaController vagaController, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.vagaController = vagaController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        List<VizualizarVagasRelacionadasResponse> vagas = vagaController.pegarVagasPorRecrutador(sessaoUsuario.getIdSessao());

        if (vagas.isEmpty()) {
            System.out.println("| Nenhuma vaga relacionada encontrada.");
            setProximoMenu(new MenuPrincipalRecrutador(getLeitor(), sessaoUsuario));
            return;
        }

        menuPrincipal(vagas);
    }

    private void menuPrincipal(List<VizualizarVagasRelacionadasResponse> vagas) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                           VAGAS RELACIONADAS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");

        int index = 1;

        for (VizualizarVagasRelacionadasResponse vaga : vagas) {
            System.out.printf("%d - %s (%s)%n", index++, vaga.tituloVaga(), vaga.nomeEmpresa());
        }


        int escolha = getLeitor().nextInt();

        if (escolha > 0 && escolha <= vagas.size()) {
            VizualizarVagasRelacionadasResponse vizualizarVagasRelacionadasResponse = vagas.get(escolha - 1);

            VagaResponse vagaSelecionada = vagaController.buscarVagaPorId(vizualizarVagasRelacionadasResponse.id());
            visualizarDetalhesVagas(vagaSelecionada);
        } else {
            setProximoMenu(new MenuPrincipalRecrutador(getLeitor(), sessaoUsuario));
        }
    }

    private void visualizarDetalhesVagas(VagaResponse vaga) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                           Detalhes da Vaga");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Título: " + vaga.titulo());
        System.out.println("Empresa: " + vaga.empresa().getNome().value());
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println("1 - Visualizar candidaturas");
        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        switch (escolha) {
            case 0 -> setProximoMenu(new MenuVisualizarCandidaturasRelacionadas(getLeitor(), CandidaturaBeansUtil.pegarCandidaturaController(), sessaoUsuario, vaga));
            case 1 -> {
                setProximoMenu(new MenuVisualizarCandidaturasRelacionadas(getLeitor(), CandidaturaBeansUtil.pegarCandidaturaController(), sessaoUsuario, vaga));
            }
            default -> {
                setProximoMenu(this);
            }
        }
    }

    public static void main(String[] args) {
        // Instancia do leitor
        Leitor leitor = new Leitor();

        // Sessão do usuário logado (id fictício)
        SessaoUsuario sessaoUsuario = new SessaoUsuario(3L);

        // Controller real via beans
        VagaController vagaController = VagaBeansUtil.pegarVagaController();

        // Menu principal de vagas relacionadas
        MenuVizualizarVagasRelacionadas menuVagas =
                new MenuVizualizarVagasRelacionadas(leitor, vagaController, sessaoUsuario);

        // Provider e manager do fluxo de menus
        MenuProvider provider = new MenuProvider(menuVagas);
        MenuManager manager = new MenuManager(provider);

        // Inicia o fluxo
        manager.iniciarFluxo();
    }

}

