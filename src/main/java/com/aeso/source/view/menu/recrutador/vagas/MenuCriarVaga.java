package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.controller.TagController;
import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.dto.tag.TagResponse;
import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.TagBeansUtil;
import com.aeso.source.infrastructure.util.beans.VagaBeansUtil;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;
import com.aeso.source.view.menu.candidato.vaga.MenuVisualizarVaga;
import org.apache.commons.lang3.math.NumberUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MenuCriarVaga extends Menu {

    private final VagaController vagaController;
    private final EmpresaController empresaController;
    private final TagController tagController;
    private final SessaoUsuario sessaoUsuario;

    private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("dd/MM/yyyy");
    private static final String FORMATO_DISPLAY = "dd/MM/yyyy";

    protected MenuCriarVaga(Leitor leitor, VagaController vagaController, EmpresaController empresaController, TagController tagController, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.vagaController = vagaController;
        this.empresaController = empresaController;
        this.tagController = tagController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        var vagaAdicionarRequest = chamarMenu();

        if (vagaAdicionarRequest == null) {
            System.out.println("Cancelando a criação da vaga");
            setProximoMenu(new MenuGeral(getLeitor()));
            return;
        }

        vagaController.adicionarVaga(vagaAdicionarRequest);

        System.out.println("Vaga criada com sucesso");
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    private VagaAdicionarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println("                                     MENU CRIAR VAGA                                        ");
        System.out.println("--------------------------------------------------------------------------------------------");

        long idRecrutador = sessaoUsuario.getIdSessao();

        EmpresaResponse empresaSelecionada = selecionarEmpresa(idRecrutador).orElse(null);

        if(empresaSelecionada == null) return null;

        long empresaID = empresaSelecionada.id();

        System.out.println("\n Insira os dados essenciais da vaga:");

        System.out.print(" Titulo: ");
        String titulo = getLeitor().nextLine();

        System.out.print(" Descrição: ");
        String descricao = getLeitor().nextLine();

        Date dataLimite = pegarDataLimite();

        System.out.println(" Modelo de trabalho: ");
        ConsoleUtil.imprimirLista(ModeloDeTrabalho.pegarLista());

        ModeloDeTrabalho modeloDeTrabalho = ModeloDeTrabalho.pegar(getLeitor().nextInt()-1);

        System.out.println(" Tipo de vaga: ");
        ConsoleUtil.imprimirLista(TipoVaga.pegarLista());

        TipoVaga tipoVaga = TipoVaga.pegar(getLeitor().nextInt()-1);


        var listaRequisitos = pegarRequisitos();


        return new VagaAdicionarRequest(
                0,
                titulo,
                descricao,
                dataLimite,
                empresaID,
                modeloDeTrabalho,
                tipoVaga,
                listaRequisitos
        );
    }

    private List<String> pegarRequisitos() {
        List<TagResponse> requisitosSistema = tagController.buscarTags();
        List<String> requisitos = new ArrayList<>();
        boolean continuar = true;

        while(continuar){
            System.out.println("--------------------------------------------------------------");
            System.out.println(" 1 - Adicionar Tag");
            System.out.println(" 2 - Enviar requisitos");
            System.out.println("--------------------------------------------------------------");
            String entrada = getLeitor().nextLine();

            switch(entrada){
                case "2" -> continuar = false;
                case "1" -> requisitos.add(pegarRequisito(requisitosSistema));
            }
        }

        return requisitos;
    }

    private String pegarRequisito(List<TagResponse> requisitosSistema) {
        ConsoleUtil.imprimirLista(requisitosSistema);

        int escolhido = getLeitor().nextInt();

        return requisitosSistema.get(escolhido-1).value();
    }


    private Optional<EmpresaResponse> selecionarEmpresa(long recrutadorId) {

        List<EmpresaResponse> empresas =  empresaController.pegarEmpresaIdUsuario(recrutadorId);

        if (empresas.isEmpty()) {
            System.out.println(" Você não está associado a nenhuma empresa.");
            return Optional.empty();
        }

        System.out.println(" [0] Cancelar");
        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println("Selecione a empresa para a vaga:");

        ConsoleUtil.imprimirLista(empresas);

        System.out.println("--------------------------------------------------------------------------------------------");

        String entrada = getLeitor().nextLine();

        if(verificarSeUsuarioEscolheuElementoLista(entrada, empresas)){
            return Optional.ofNullable(empresas.get(Integer.parseInt(entrada) - 1));
        }
        return Optional.empty();

    }

    private Date pegarDataLimite() {
        while(true) {
            System.out.printf(" Data Limite da Vaga (%s): ", FORMATO_DISPLAY);
            String dataStr = getLeitor().nextLine();

            try {
                if (dataStr.equals("0")) return null;
                return DATE_FORMATTER.parse(dataStr);
            } catch (ParseException e) {
                System.err.println("Formato de data inválido. Use o formato " + FORMATO_DISPLAY + " (Ex: 01/01/2025).");
            }
        }
    }



    private boolean verificarSeUsuarioEscolheuElementoLista(String entrada, List<?> lista) {
        if (!NumberUtils.isCreatable(entrada)) return false;

        int num = Integer.parseInt(entrada);

        return num <= lista.size() && num > 0;
    }

    public static void main(String[] args) {
        Menu menu = new MenuCriarVaga(new Leitor(), VagaBeansUtil.pegarVagaController(), EmpresaBeansUtil.pegarInstanciaEmpresaController(), TagBeansUtil.pegarInstanciaDeTagController(), new SessaoUsuario(3));
        menu.executarMenu();
    }
}