package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.VagaListarResponse;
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
    
    private List<VagaListarResponse> vagasCache;

    public MenuVagasCandidatos(Leitor leitor, VagaController vagaController, SessaoUsuario sessaoUsuario, Filtro filtro) {
        super(leitor);
        this.vagaController = vagaController;
        this.sessaoUsuario = sessaoUsuario;
        this.filtro = filtro;
    }

    @Override
    public void executarMenu() {
        if(vagasCache == null || vagasCache.isEmpty()){
            vagasCache = vagaController.pegarVagasComFiltro(filtro, sessaoUsuario.getIdSessao());
        }

        var entrada = chamarMenu(vagasCache);

        if(verificarSeUsuarioEscolheuVaga(entrada, vagasCache)){
            return;
        }

        switch (entrada.toUpperCase()){
            case "R" -> recarregarVagas();
            case "0" -> sair();
            case "F" -> irMenuFiltro();
            case "P" -> pesquisar();
            case "L" -> apagarPesquisa();
            default -> setProximoMenu(this);
        }

    }

    private void apagarPesquisa() {
        filtro.removerFiltroChave("titulo");
        recarregarVagas();
    }

    private void pesquisar() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite a palavra que deseja pesquisar: ");
        String palavra = getLeitor().nextLine();

        filtro.adicionarFiltro("titulo", palavra);

        recarregarVagas();
    }

    private void recarregarVagas() {
        vagasCache = vagaController.pegarVagasComFiltro(filtro, sessaoUsuario.getIdSessao());
        setProximoMenu(this);
    }

    private void irMenuFiltro() {
        setProximoMenu(new MenuFiltroVagas(getLeitor() , vagaController, TagBeansUtil.pegarInstanciaDeTagController(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), sessaoUsuario, filtro));
    }

    private String chamarMenu(List<VagaListarResponse> vagasCache) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                  Vagas");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" R - Recarregar                                          ");
        System.out.println(" P - Pesquisar                                              L - Remover Pesquisa");
        System.out.println(" F - Acessar filtros aplicados ");

        exibirPalavrasPesquisadasCasoTenha();

        System.out.println("\n Vagas disponiveis para você, digite o número dela para mais detalhes: ");

        ConsoleUtil.imprimirLista(vagasCache);

        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();

    }

    private void exibirPalavrasPesquisadasCasoTenha() {
        var palavrasFiltradas = filtro.pegarFiltrosDe("titulo");

        if(!palavrasFiltradas.isEmpty()) {
            System.out.println("\n Palavras Pesquisadas: ");
            palavrasFiltradas.forEach(s -> System.out.println(" " + s));
        }

    }

    private void sair() {
        System.out.println("| Voltando");
        setProximoMenu(new MenuPrincipalCandidato(getLeitor(), sessaoUsuario));
    }


    private boolean verificarSeUsuarioEscolheuVaga(String entrada, List<VagaListarResponse> vagasCache) {
        if(!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        if(num <= vagasCache.size() && num > 0){
            var vagaResponse = vagasCache.get(num-1);

            var vaga = vagaController.buscarVagaPorId(vagaResponse.id());

            setProximoMenu(new MenuVisualizarVaga(getLeitor(), VagaBeansUtil.pegarVagaController(), vaga, sessaoUsuario, filtro));
            return true;
        }

        return false;
    }
}
