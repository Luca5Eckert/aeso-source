package com.aeso.source.view.menu.candidato;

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

    private final SessaoUsuario sessaoUsuario;

    public MenuCurriculo(Leitor leitor, CurriculoController curriculoController, UsuarioController usuarioController, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.curriculoController = curriculoController;
        this.usuarioController = usuarioController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
       var curriculos = curriculoController.pegarCurriculoIdUsuario(sessaoUsuario.getIdSessao());

       menuCurriculo(curriculos);
    }

    private Integer verificarEntrada(String entrada){
        int numero = 0;
        try {
            numero = Integer.parseInt(entrada);
            return numero;
        } catch (NumberFormatException erro ){
           return null;
        }
    }

    private void menuCurriculo(List<CurriculoResponse> curriculos){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");
        curriculoController.pegarCurriculoIdUsuario(sessaoUsuario.getIdSessao());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Adicionar curriculo\n 2 - Remover curriculo\n 3 - Adicionar curriculo\n 0 - Voltar");
        String entrada = getLeitor().nextLine();

        switch (entrada){
        }

    }

    private void adicionarCurriculo (){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                              ADICIONAR CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");


    }

    private void selecionarEscolaridade(){
        System.out.println("Selecione seu nivel de scolaridade: ");

        String entrada = getLeitor().nextLine();

    }
}
