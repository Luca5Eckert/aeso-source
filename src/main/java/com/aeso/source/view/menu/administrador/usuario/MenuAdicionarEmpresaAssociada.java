package com.aeso.source.view.menu.administrador.usuario;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.empresa.EmpresaResponse;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.EmpresaBeansUtil;
import com.aeso.source.infrastructure.util.beans.UsuarioBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuAdicionarEmpresaAssociada extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final UsuarioResponse recrutador;
    private final EmpresaController empresaController;
    private final UsuarioController usuarioController;
    private List<EmpresaResponse> empresasCache;

    public MenuAdicionarEmpresaAssociada(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioResponse recrutador, UsuarioController usuarioController, Menu proximoMenu, EmpresaController empresaController) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.recrutador = recrutador;
        this.usuarioController = usuarioController;
        this.empresaController = empresaController;
        setProximoMenu(proximoMenu);
    }

    @Override
    public void executarMenu() {
        if (empresasCache == null) {
            empresasCache = empresaController.pegarEmpresasNaoAssociadas(recrutador.id());
        }

        String entrada = chamarMenu(empresasCache);

        if (entrada.equals("0")) {
            setProximoMenu(new MenuVisualizarUsuario(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController(), recrutador));
            return;
        }

        tentarAssociarEmpresa(entrada);

        setProximoMenu(new MenuVisualizarUsuario(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController(), recrutador));

    }

    private String chamarMenu(List<EmpresaResponse> empresas) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                   ADICIONAR RECRUTADOR A UMA EMPRESA");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Recrutador: " + recrutador.nome());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar / Cancelar");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Selecione uma empresa da lista para associar:");


        ConsoleUtil.imprimirLista(empresas);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.print("Digite o número da empresa: ");
        return getLeitor().nextLine();
    }

    private void tentarAssociarEmpresa(String entrada) {
        if (!NumberUtils.isCreatable(entrada)) {
            throw new RuntimeException("| Opção inválida. Por favor, digite um número.");
        }

        int index = Integer.parseInt(entrada) - 1;

        if (index >= 0 && index < empresasCache.size()) {
            EmpresaResponse empresaSelecionada = empresasCache.get(index);
            long usuarioId = recrutador.id();
            long empresaId = empresaSelecionada.id();

            usuarioController.associarEmpresa(usuarioId, empresaId);
            System.out.printf("\n| Recrutador '%s' associado à empresa '%s'.\n", recrutador.nome(), empresaSelecionada.nome());

        }

    }
}