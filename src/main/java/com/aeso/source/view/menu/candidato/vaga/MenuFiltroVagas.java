package com.aeso.source.view.menu.candidato.vaga;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.controller.TagController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.view.MenuManager;
import com.aeso.source.view.MenuProvider;
import com.aeso.source.view.filtro.FiltroContexto;
import com.aeso.source.view.filtro.FiltroParaApagar;
import com.aeso.source.view.filtro.TipoFiltroVaga;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static com.aeso.source.infrastructure.util.ConsoleUtil.imprimirLista;

public class MenuFiltroVagas extends Menu {

    private final VagaController vagaController;
    private final TagController tagController;
    private final EmpresaController empresaController;

    private final SessaoUsuario sessaoUsuario;

    private final Filtro filtro;

    public MenuFiltroVagas(Leitor leitor, VagaController vagaController, TagController tagController, EmpresaController empresaController, SessaoUsuario sessaoUsuario, Filtro filtro) {
        super(leitor);
        this.vagaController = vagaController;
        this.tagController = tagController;
        this.empresaController = empresaController;
        this.sessaoUsuario = sessaoUsuario;
        this.filtro = filtro;
    }


    @Override
    public void executarMenu() {
        String entrada = chamarMenu();

        switch(entrada.toUpperCase()) {
            case "0" -> {
                voltar();
                return;
            }
            case "1" -> adicionarFiltro();
            case "3" -> filtro.limparFiltro();
            case "2" -> visualizarFiltrosAtivos();
        }

        setProximoMenu(this);

    }

    private void adicionarFiltro() {

        TipoFiltroVaga tipo = mostrarOpcoesTipoFiltro();

        if(tipo == null) return;

        mostrarMenuAdicionarFiltro(tipo);

    }

    private String chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                FILTROS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 1 - Adicionar filtro");
        System.out.println(" 2 - Visualizar filtros ativos");

        System.out.println("\n 3 - Limpar Filtros");
        System.out.println("--------------------------------------------------------------------------------");

        return getLeitor().nextLine();
    }

    private TipoFiltroVaga mostrarOpcoesTipoFiltro() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                FILTROS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" Selecione um tipo de filtro: ");

        var tiposFitrosVagas = TipoFiltroVaga.pegarListaVagas();
        imprimirLista(tiposFitrosVagas);

        System.out.println("--------------------------------------------------------------------------------");

        String entrada = getLeitor().nextLine();

        if(Objects.equals(entrada, "0")) return null;

        if(verificarSeUsuarioEscolheuTipoFiltro(entrada)){
            int num = Integer.parseInt(entrada)-1;
            return TipoFiltroVaga.pegarTipoVaga(num);
        }

        return null;
    }



    private void mostrarMenuAdicionarFiltro(TipoFiltroVaga tipoFitro) {
        FiltroContexto filtroContexto = new FiltroContexto(tagController, empresaController);
        var lista = tipoFitro.obterOpcoes(filtroContexto);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                FILTROS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Selecione um para adicionar: ");

        imprimirLista(lista);

        System.out.println("--------------------------------------------------------------------------------");

        String entrada = getLeitor().nextLine();

        if(entrada.equalsIgnoreCase("0")) return;

        if(verificarSeUsuarioEscolheuFiltro(entrada, lista.size())){
            var escolhido = lista.get(Integer.parseInt(entrada)-1);

            filtro.adicionarFiltro(tipoFitro.getBancoDados(), escolhido.toString().trim());
        }

    }

    private void visualizarFiltrosAtivos() {

        TipoFiltroVaga tipo = mostrarOpcoesTipoFiltro();

        if(tipo == null) return;

        mostrarMenuRemoverFiltro(tipo);


        System.out.println("--------------------------------------------------------------------------------");

    }

    private void mostrarMenuRemoverFiltro(TipoFiltroVaga tipo) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                FILTROS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Selecione um para apagar: ");

        var lista = filtro.pegarFiltrosDe(tipo.getBancoDados());

        if (lista == null) {
            System.out.println(" Nenhum filtro aplicado.");
            System.out.println("--------------------------------------------------------------------------------");
            return;
        }

        ConsoleUtil.imprimirLista(lista);

        var entrada = getLeitor().nextLine();

        if(verificarSeUsuarioEscolheuFiltro(entrada, lista.size())){
            var filtroEscolhido = lista.get(Integer.parseInt(entrada)-1);
            filtro.removerFiltro(tipo.getBancoDados(), filtroEscolhido);

            System.out.println("| Filtro removido");
        }

    }


    private boolean verificarSeUsuarioEscolheuFiltro(String entrada, int tamanho) {
        if(!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        return num > 0 && num <= tamanho;
    }

    private boolean verificarSeUsuarioEscolheuTipoFiltro(String entrada) {
        return NumberUtils.isCreatable(entrada);
    }

    private void voltar() {
        setProximoMenu(new MenuVagasCandidatos(getLeitor(), vagaController, sessaoUsuario, filtro));
    }


    public static void main(String[] args) {

        MenuManager menuManager = new MenuManager(new MenuProvider(new MenuFiltroVagas(new Leitor(), VagaBeansUtil.pegarVagaController(), TagBeansUtil.pegarInstanciaDeTagController(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), new SessaoUsuario(1L), new Filtro(new HashMap<>()))));
        menuManager.iniciarFluxo();
    }

}
