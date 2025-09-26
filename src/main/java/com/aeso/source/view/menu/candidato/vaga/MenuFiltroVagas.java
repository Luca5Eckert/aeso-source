package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.service.filtro.enumerator.TipoFiltro;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuFiltroVagas extends Menu {

    private final VagaController vagaController;
    private final SessaoUsuario sessaoUsuario;

    private final Filtro filtro;

    public MenuFiltroVagas(Leitor leitor, VagaController vagaController, SessaoUsuario sessaoUsuario, Filtro filtro) {
        super(leitor);
        this.vagaController = vagaController;
        this.sessaoUsuario = sessaoUsuario;
        this.filtro = filtro;
    }


    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        if(verificarSeUsuarioVoltou(entrada)){
            return;
        }

        if (verificarSeUsuarioEscolheuTipoFiltro(entrada)) {

        }

    }

    private boolean verificarSeUsuarioEscolheuTipoFiltro(String entrada) {
        if(NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        if(num <= 2 && num > 0){
            var tipoFiltro = TipoFiltro.values()[num];

            return true;
        }

        return false;
    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                FILTROS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" A - Adicionar Filtro                                L - Limpar Filtros");
        System.out.println(" Selecione um tipo de filtro: ");

        //fazer o enumerator listar
        System.out.println(" 1 - Modelo de trabalho");
        System.out.println(" 2 - Tipo vaga");

        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }

    private boolean verificarSeUsuarioVoltou(String entrada) {
        if(entrada.equalsIgnoreCase("0")){
            setProximoMenu(new MenuVagasCandidatos(getLeitor(), vagaController, sessaoUsuario, filtro));
            return true;
        }
        return false;
    }
}
