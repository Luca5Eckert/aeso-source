package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.candidato.MenuPrincipalCandidato;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuVagasCandidatos extends Menu {

    private final VagaController vagaController;
    private final SessaoUsuario sessaoUsuario;

    private final Filtro filtro;

    public MenuVagasCandidatos(Leitor leitor, VagaController vagaController, SessaoUsuario sessaoUsuario, Filtro filtro) {
        super(leitor);
        this.vagaController = vagaController;
        this.sessaoUsuario = sessaoUsuario;
        this.filtro = filtro;
    }

    @Override
    public void executarMenu() {
        var vagas = vagaController.pegarVagasComFiltro(filtro);

        var entrada = chamarMenu(vagas);

        if(verificarSeUsuarioSaiu(entrada)){
            return;
        }

        if(verificarSeUsuarioEscolheuFiltro(entrada)){
            return;
        }

        if(verificarSeUsuarioEscolheuVaga(entrada, vagas)){
            return;
        }

        setProximoMenu(this);

    }

    private String chamarMenu(List<VagaResponse> vagas) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                 VAGAS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" F - Acessar filtros aplicados ");
        System.out.println("\n Vagas disponiveis para você, digite o número dela para mais detalhes: ");

        ConsoleUtil.imprimirLista(vagas);

        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }

    private boolean verificarSeUsuarioSaiu(String entrada) {
        if(entrada.equals("0")){
            System.out.println("| Saindo");
            setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));

            return true;
        }
        return false;
    }

    private boolean verificarSeUsuarioEscolheuFiltro(String entrada) {
        if(entrada.equalsIgnoreCase("F")){
            setProximoMenu(new MenuFiltroVagas(getLeitor() , vagaController, TagBeansUtil.pegarInstanciaDeTagController(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), sessaoUsuario, filtro));
            return true;
        }
        return false;
    }

    private boolean verificarSeUsuarioEscolheuVaga(String entrada, List<VagaResponse> vagas) {
        if(NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        if(num <= vagas.size() && num > 0){
            var vagaResponse = vagas.get(num-1);
            setProximoMenu(new MenuVisualizarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), vagaResponse, sessaoUsuario));
            return true;
        }

        return false;
    }
}
