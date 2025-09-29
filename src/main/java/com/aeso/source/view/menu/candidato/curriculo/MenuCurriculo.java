package com.aeso.source.view.menu.candidato.curriculo;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.SessaoUsuario;

import java.util.List;

public class MenuCurriculo extends Menu {

    private final CurriculoController curriculoController;
    private final UsuarioController usuarioController;
    private final Escolaridade escolaridade;

    private final SessaoUsuario sessaoUsuario;

    public MenuCurriculo(Leitor leitor, CurriculoController curriculoController, UsuarioController usuarioController, Escolaridade escolaridade, List<CurriculoResponse> curriculos, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.curriculoController = curriculoController;
        this.usuarioController = usuarioController;
        this.escolaridade = escolaridade;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        var curriculos = curriculoController.pegarCurriculoIdUsuario(sessaoUsuario.getIdSessao());

        menuCurriculo(curriculos);
    }

    private void menuCurriculo( List<CurriculoResponse> curriculos ){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");

        listarCurriculosDoUsuario(curriculos);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Adicionar curriculo\n 2 - Remover curriculo\n 0 - Voltar");
        String entrada = getLeitor().nextLine();

        switch (entrada){
            case "1" -> adicionarCurriculo();
            case "2" -> removerCurriculo(curriculos);
        }

    }

    private CurriculoAdicionarRequest adicionarCurriculo (){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              ADICIONAR CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");

        System.out.print(" Exemplo: Engenharia da Computação, Técnico em... ou Sem formação");
        System.out.print(" Formação: ");
        String formacao = getLeitor().nextLine();

        Escolaridade nevelEscolaridade = selecionarEscolaridade();

        System.out.println(" Descrição: ");
        String descricao = getLeitor().nextLine();

        return new CurriculoAdicionarRequest(formacao, descricao, escolaridade);
    }

    private void removerCurriculo ( List<CurriculoResponse> curriculos ) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              REMOVER CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");

        listarCurriculosDoUsuario(curriculos);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite o id do curriculo que deseja remover: ");
        String entrada = getLeitor().nextLine();
        int indice = verificaInteiro(entrada);

        if (indice >= curriculos.size()){
            CurriculoResponse curriculoResponse = curriculos.get(indice);

            curriculoController.deletarPorId(curriculoResponse.id());
            System.out.println(" Currículo removido com sucesso!");
        }else {
            System.out.println(" Número inválido");
        }
    }

    private Escolaridade selecionarEscolaridade(){

        Escolaridade[] escolaridades = Escolaridade.values();
        for (int i = 0; i < escolaridades.length; i++) {
            System.out.println((i + 1) + " - " + escolaridades[i].getDescricao());
        }

        System.out.print(" Selecione seu nivel de scolaridade: ");

        String entrada = getLeitor().nextLine();
        int escolaridade = verificaInteiro(entrada);

       try {
            Escolaridade escolaridadeSelecionada = escolaridades[escolaridade];
            return escolaridadeSelecionada;
        } catch (Exception e){
           System.out.println(" Opção inexistente");
           return null;
       }
    }

    private Integer verificaInteiro(String entrada){
        int numero = 0;
        try {
            numero = Integer.parseInt(entrada);
            return numero;
        } catch (NumberFormatException erro ){
            System.out.println("Erro, por favor digite um numero");
        }

        return null;
    }

    private void listarCurriculosDoUsuario (List<CurriculoResponse> curriculos){
        if (curriculos.isEmpty()){
            System.out.println("\n Você ainda não tem curriculos");
        }

        int index = 0;

        for (CurriculoResponse curriculo : curriculos){
            index ++;
            System.out.println("-- ID: " + index + " -----------------------------------------");
            System.out.println(" Formação: " + curriculo.formacao());
            System.out.println(" Escolaridade: " + curriculo.escolaridade());
            System.out.println(" Descrção: " + curriculo.descricao());

        }
    }
}
