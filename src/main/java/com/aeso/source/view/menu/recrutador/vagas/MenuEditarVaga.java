package com.aeso.source.view.menu.recrutador.vagas;

import com.aeso.source.controller.VagaController;
import com.aeso.source.dto.vaga.VagaAtualizarRequest;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MenuEditarVaga extends Menu {

    private final VagaController vagaController;
    private final VagaResponse vagaResponse;
    private final SessaoUsuario sessaoUsuario;

    private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("dd/MM/yyyy");
    private static final String FORMATO_DISPLAY = "dd/MM/yyyy";


    public MenuEditarVaga(Leitor leitor, VagaController vagaController, VagaResponse vagaResponse, SessaoUsuario sessaoUsuario) {
        super(leitor);
        this.vagaController = vagaController;
        this.vagaResponse = vagaResponse;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        var vagaAtualizarRequest = chamarMenu();

        if(vagaAtualizarRequest == null ){
            System.out.println("\n|Edição cancelada");
            setProximoMenu(new MenuVisualizarVagaEspecifica(getLeitor(), vagaController, sessaoUsuario, vagaResponse));
            return;
        }

        vagaController.atualizarVaga(vagaAtualizarRequest);
        System.out.println("\n|Vaga atualizada com sucesso");

        setProximoMenu(new MenuVisualizarVagaEspecifica(getLeitor(), vagaController, sessaoUsuario, vagaResponse));

    }

    private VagaAtualizarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                             EDITAR VAGA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Pressione ENTER para manter o valor atual. Digite '0' para cancelar.");

        System.out.println("\nTitulo atual: " + vagaResponse.titulo());
        System.out.print("Novo titulo: ");
        String novoTituloVaga = getLeitor().nextLine();

        if (novoTituloVaga.equals("0")) return null;
        String novoTitulo = novoTituloVaga.isBlank() ? vagaResponse.titulo() : novoTituloVaga;

        System.out.println("\nDescrição atual: " + vagaResponse.descricao());
        System.out.print("Novo titulo: ");
        String novaDescricaoVaga = getLeitor().nextLine();

        String novaDescricao = novaDescricaoVaga.isBlank() ? vagaResponse.descricao() : novaDescricaoVaga;

        Date novaDataLimite = pegarNovaDataLimite();

        var modelos = ModeloDeTrabalho.pegarLista();
        System.out.println("\nModelo de trabalho atual: " + vagaResponse.modeloDeTrabalho());
        System.out.print("Novo modelo de trabalho: ");
        ConsoleUtil.imprimirLista(modelos);

        String novoModeloTrabalho = getLeitor().nextLine();
        ModeloDeTrabalho modeloDeTrabalho = novoModeloTrabalho.isBlank() || eString(novoModeloTrabalho) ? vagaResponse.modeloDeTrabalho() : ModeloDeTrabalho.pegar(Integer.parseInt(novoModeloTrabalho) -1);

        var tipo = TipoVaga.pegarLista();
        System.out.println("\nTipo de trabalho atual: " + vagaResponse.tipoVaga());
        System.out.print("Novo modelo de trabalho: ");
        ConsoleUtil.imprimirLista(tipo);

        String novoTipoVaga = getLeitor().nextLine();
        TipoVaga tipoVaga =  novoTipoVaga.isBlank() || eString(novoTipoVaga) ? vagaResponse.tipoVaga() : TipoVaga.pegar(Integer.parseInt(novoTipoVaga) -1);

        return new VagaAtualizarRequest(vagaResponse.id(),
                novoTitulo,
                novaDescricao,
                novaDataLimite,
                vagaResponse.empresa().getId(),
                modeloDeTrabalho,
                tipoVaga
                );
    }

    private boolean eString(String entrada) {
        return !NumberUtils.isCreatable(entrada);
    }

    private Date pegarNovaDataLimite() {

        System.out.printf("Nova data Limite da Vaga (%s): ", FORMATO_DISPLAY);
        String dataStr = getLeitor().nextLine();

        try {
            return DATE_FORMATTER.parse(dataStr);
        } catch (ParseException e) {
            throw new RuntimeException("Formato de data inválido. Use o formato " + FORMATO_DISPLAY + " (Ex: 01/01/2025).");
        }

    }
}
