package com.aeso.source.view.menu.candidato.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;

import java.util.List;

public class MenuCandidatura extends Menu{

    private final CandidaturaController candidaturaController;
    private final SessaoUsuario sessaoUsuario;


    public MenuCandidatura(CandidaturaController candidaturaController, Leitor leitor, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.candidaturaController = candidaturaController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        var candidaturas = candidaturaController.buscarCandidaturasPorUsuario(sessaoUsuario.getIdSessao());

        menuCandidatura(candidaturas);

        setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
    }

    private void menuCandidatura(List<CandidaturaResponse> candidatras){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              CANDIDATURA");
        System.out.println("--------------------------------------------------------------------------------");

        listarCandidaturasDoUsuario(candidatras);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Se candidatar a uma vaga\n 2 - Cancelar uma candidatura\n 0 - Voltar");
        String entrada = getLeitor().nextLine();

        switch (entrada){
            case "1" -> adicionarCandidatura();
            case "2" -> removerCandidatura(candidatras);
            case "0" -> {
                setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
            }
            default -> System.out.println(" Opção inexistente");
        }
    }

    private void listarCandidaturasDoUsuario(List<CandidaturaResponse> candidaturas) {

        if (candidaturas.isEmpty()){
            System.out.println("\n Você ainda não se candidatou a nenhuma vaga");
        }

        int index = 0;

        for (CandidaturaResponse candidatura : candidaturas){
            index ++;
            System.out.println("-- ID: " + index + " -----------------------------------------");
            System.out.println(" Status: " + candidatura.estadoCandidatura());
            System.out.println(" Vaga: " + candidatura.vagaCandidaturaResponse().titulo());
            System.out.println(" Empresa: " + candidatura.vagaCandidaturaResponse().empresa());

        }
    }

    private void removerCandidatura(List<CandidaturaResponse> candidatras) {
    }

    private void adicionarCandidatura() {
    }
}
