package com.aeso.source.view.filtro;

// No seu enum: com.aeso.source.service.filtro.enumerator.TipoFiltro
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.util.List;
import java.util.Arrays;

public enum TipoFiltroVaga {
    MODELO_DE_TRABALHO("Modelo de Trabalho", "modelo_de_trabalho") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return ModeloDeTrabalho.pegarLista();
        }
    },

    TIPO_VAGA("Tipo Vaga", "tipo_vaga") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return TipoVaga.pegarLista();
        }
    },
    TAGS("Tags", "tag_valor") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return contexto.getTagController().buscarTags();
        }
    },
    EMPRESAS("Empresa", "empresa_id") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return contexto.getEmpresaController().pegarEmpresas();
        }
    };

    private final String escrito;
    private final String bancoDados;

    TipoFiltroVaga(String escrito, String bancoDados) {
        this.escrito = escrito;
        this.bancoDados = bancoDados;
    }

    @Override
    public String toString() {
        return escrito;
    }

    public String getBancoDados() {
        return bancoDados;
    }

    public abstract List<?> obterOpcoes(FiltroContexto contexto);

    public static TipoFiltroVaga pegarTipoVaga(int num) {
        return values()[num];
    }

    public static List<TipoFiltroVaga> pegarListaVagas() {
        return Arrays.asList(values());
    }
}
