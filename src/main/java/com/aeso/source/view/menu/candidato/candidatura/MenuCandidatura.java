package com.aeso.source.view.menu.candidato.candidatura;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.controller.CurriculoController;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.beans.CandidaturaBeansUtil;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;
import com.aeso.source.view.menu.candidato.vaga.MenuCandidatarVaga;
import com.aeso.source.view.menu.candidato.vaga.MenuVagasCandidatos;
import com.aeso.source.view.menu.candidato.vaga.MenuVisualizarVaga;

import java.util.HashMap;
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
            case "1" -> candidatarVaga();
            case "2" -> removerCandidatura(candidatras);
            case "0" -> {
                setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
            }
            default -> System.out.println(" Opção inexistente");
        }
    }

    private void candidatarVaga() {
        Menu menu = new MenuVagasCandidatos(getLeitor(), VagaBeansUtil.pegarVagaController(), sessaoUsuario, new Filtro(new HashMap<>()));
        setProximoMenu(menu);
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

    private void removerCandidatura(List<CandidaturaResponse> candidaturas) {
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println("\n Digite o id da candidatura que deseja remover: ");
        String entrada = getLeitor().nextLine();
        int indice = verificaInteiro(entrada);

        if (indice >= candidaturas.size()){
            CandidaturaResponse candidaturaResponse = candidaturas.get(indice);

            candidaturaController.remover(candidaturaResponse.id());
            System.out.println(" Candidatura removida com sucesso!");
        }else {
            System.out.println(" Número inválido");
        }

        setProximoMenu(this);

    }

    private Integer verificaInteiro(String entrada){
        int numero = 0;
        try {
            numero = Integer.parseInt(entrada);
            return numero;
        } catch (NumberFormatException erro ){
            System.out.println(" Houve um erro, por favor digite um numero");
            return null;
        }
    }

    public static void main(String [] args){
       //Menu menuVaga = new MenuCandidatarVaga(new Leitor(), new VagaResponse(), new SessaoUsuario(3), CurriculoBeansUtil.pegarCurriculoController(), CandidaturaBeansUtil.pegarInstanciaDeCandidaturaController());
        //Menu menu = new MenuCandidatura( CurriculoBeansUtil.pegarCurriculoController(), new Leitor(), new SessaoUsuario(3),   )
    }


}
