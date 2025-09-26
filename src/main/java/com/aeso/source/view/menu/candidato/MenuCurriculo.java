package com.aeso.source.view.menu.candidato;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.curriculo.CurriculoResponse;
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

       menuPrincipal(curriculos);

    }

    private int verificarEntrada(String entrada){
        int numero = 0;
        try {
            numero = Integer.parseInt(entrada);
            return numero;
        } catch (NumberFormatException erro ){
           return 0;
        }
    }

    private void menuPrincipal(List<CurriculoResponse> curriculos){
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               CURRICULO");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Selecionar curriculo\n 2 - Adicionar curriculo\n 3 - Voltar");
        String entrada = getLeitor().nextLine();

        switch (entrada){
        }

    }


}
