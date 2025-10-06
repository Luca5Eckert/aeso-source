package com.aeso.source.view.menu.candidato.curriculo;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoAtualizarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.infrastructure.util.beans.CurriculoBeansUtil;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;

import java.util.List;

public class MenuCurriculo extends Menu {

    private final CurriculoController curriculoController;

    private final SessaoUsuario sessaoUsuario;

    public MenuCurriculo(Leitor leitor, CurriculoController curriculoController, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.curriculoController = curriculoController;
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
        System.out.println(" 1 - Adicionar curriculo\n 2 - Remover curriculo\n 3 - Editar Curriculo\n 0 - Voltar");
        String entrada = getLeitor().nextLine();

        switch (entrada){
            case "1" -> adicionarCurriculo();
            case "2" -> removerCurriculo(curriculos);
            case "3" -> editarCurriculo(curriculos);
            case "0" -> {
                setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
            }
            default -> {
                System.out.println(" Opção inexistente");
                setProximoMenu(this);
            }
        }
    }

    private void editarCurriculo( List<CurriculoResponse> curriculos ) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite o id do curriculo que deseja editar: ");
        String entrada = getLeitor().nextLine();
        int indice = verificaInteiro(entrada);

        if (indice >= 1 && indice <= curriculos.size()){
            CurriculoResponse curriculoResponse = curriculos.get(indice-1);

            System.out.println(curriculoResponse);
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println(" INSTRUÇÕES PARA EDIÇÃO: Caso não queira editar um campo aperte a tecla ENTER\n e edite o proximo. Os campos pulados não serão alterados.");

            System.out.print(" Formação: ");
            String formacao = getLeitor().nextLine();
            if (formacao.isBlank()){
                formacao = curriculoResponse.formacao();
            }

            System.out.print(" Descrição: ");
            String descricao = getLeitor().nextLine();
            if (descricao.isBlank()){
                descricao = curriculoResponse.descricao();
            }

            Escolaridade nivelEscolaridade = curriculoResponse.escolaridade();
            System.out.println("\n Escolaridade Atual: " + nivelEscolaridade.getDescricao());
            System.out.println(" Selecione a nova escolaridade (ou pressione ENTER para manter a atual):");

            Escolaridade[] escolaridades = Escolaridade.values();
            for (int i = 0; i < escolaridades.length; i++) {
                System.out.println(" " + (i + 1) + " - " + escolaridades[i].getDescricao());
            }
            System.out.print(" Opção: ");
            String entradaEscolaridade = getLeitor().nextLine();

            if (!entradaEscolaridade.isBlank()) {
                boolean entradaValida = false;
                while (!entradaValida) {
                    try {
                        int indiceEscolaridade = Integer.parseInt(entradaEscolaridade);
                        if (indiceEscolaridade >= 1 && indiceEscolaridade <= escolaridades.length) {
                            nivelEscolaridade = escolaridades[indiceEscolaridade - 1];
                            entradaValida = true;
                        } else {
                            System.out.println(" Opção inexistente. Tente novamente.");
                            System.out.print(" Opção: ");
                            entradaEscolaridade = getLeitor().nextLine();
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(" Entrada inválida. Por favor, digite um número. Tente novamente.");
                        System.out.print(" Opção: ");
                        entradaEscolaridade = getLeitor().nextLine();
                    }
                }
            }

            var curriculoAtualizarRequest = new CurriculoAtualizarRequest(curriculoResponse.id(), formacao, descricao, nivelEscolaridade, sessaoUsuario.getIdSessao());
            curriculoController.atualizarCurriculo(curriculoAtualizarRequest);

            System.out.println(" Currículo atualizado com sucesso!");
        }else {
            System.out.println(" Número inválido");
        }

        setProximoMenu(this);
    }

    public void adicionarCurriculo (){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              ADICIONAR CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println(" Exemplo: Engenharia da Computação, Técnico em... ou Sem formação");
        System.out.print(" Formação: ");
        String formacao = getLeitor().nextLine();

        Escolaridade nivelEscolaridade;
        do {
            nivelEscolaridade = selecionarEscolaridade();
        }while (nivelEscolaridade == null);

        System.out.print(" Descrição: ");
        String descricao = getLeitor().nextLine();

        var request = new CurriculoAdicionarRequest(sessaoUsuario.getIdSessao(), formacao, descricao, nivelEscolaridade);
        curriculoController.adicionarCurriculo(request);

        System.out.println("Curriculo cadastrado com suceso");

        setProximoMenu(this);

    }

    private void removerCurriculo ( List<CurriculoResponse> curriculos ) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              REMOVER CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite o id do curriculo que deseja remover: ");
        String entrada = getLeitor().nextLine();
        int indice = verificaInteiro(entrada);

        if (indice >= 1 && indice <= curriculos.size()){
            CurriculoResponse curriculoResponse = curriculos.get(indice-1);

            curriculoController.deletarPorId(curriculoResponse.id());
            System.out.println(" Currículo removido com sucesso!");
        }else {
            System.out.println(" Número inválido");
        }

        setProximoMenu(this);
    }

    private Escolaridade selecionarEscolaridade(){

        System.out.println("");

        Escolaridade[] escolaridades = Escolaridade.values();
        for (int i = 0; i < escolaridades.length; i++) {
            System.out.println(" " + (i + 1) + " - " + escolaridades[i].getDescricao());
        }

        System.out.print("\n Selecione seu nivel de escolaridade: ");
        String entrada = getLeitor().nextLine();

        int escolaridade = verificaInteiro(entrada);

        Escolaridade escolaridadeSelecionada;

        try {
            escolaridadeSelecionada = escolaridades[escolaridade-1];
            return escolaridadeSelecionada;
        } catch (Exception e){
            System.out.println(" Opção inexistente");
            return null;
        }
    }

    private Integer verificaInteiro(String entrada){
        int numero;
        try {
            numero = Integer.parseInt(entrada);
        } catch (NumberFormatException erro ){
            throw new RuntimeException(" Houve um erro, por favor digite um numero");
        }
        return numero;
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
            System.out.println(" Descrição: " + curriculo.descricao());
        }
    }
}