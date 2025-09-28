package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.usuario.valueobject.Nome;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.service.vaga.VagaService;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.MenuManager;
import com.aeso.source.view.MenuProvider;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

import java.util.List;

import static java.awt.SystemColor.menu;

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
        List<VagaResponse> vagas = vagaController.pegarVagas();

        if (vagas.isEmpty()) {
            System.out.println("| Nenhuma vaga relacionada encontrada.");
            setProximoMenu(null);
            return;
        }

        menuPrincipal(vagas);
    }

    private void menuPrincipal(List<VagaResponse> vagas) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" VAGAS RELACIONADAS");
        System.out.println("--------------------------------------------------------------------------------");

        int index = 1;

        for (VagaResponse vaga : vagas) {
            System.out.printf("%d - %s (%s)%n", index++, vaga.titulo(), vaga.empresa().getNome().value());
        }

        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        if (escolha > 0 && escolha < vagas.size()) {
            VagaResponse vagaSelecionada = vagas.get(escolha - 1);
            visualizarDetalhesVagas(vagaSelecionada);
        } else {
            setProximoMenu(null);
        }
    }

    private void visualizarDetalhesVagas(VagaResponse vaga) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Detalhes da Vaga");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Título: " + vaga.titulo());
        System.out.println("Empresa: " + vaga.empresa().getNome().value());
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println("1 - Visualizar candidaturas");
        System.out.println("0 - Voltar");

        int escolha = getLeitor().nextInt();

        switch (escolha) {
            case 1 -> {
                System.out.println("| Mostrando candidaturas da vaga " + vaga.titulo());
            }
            default -> {
                setProximoMenu(this);
            }
        }
    }

}
