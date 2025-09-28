package com.aeso.source.view.filtro;

// No seu enum: com.aeso.source.service.filtro.enumerator.TipoFiltro
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.util.List;
import java.util.Arrays;

public enum TipoFiltroVaga {
    MODELO_DE_TRABALHO("modelo_de_trabalho") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return ModeloDeTrabalho.pegarLista();
        }
    },

    TIPO_VAGA("tipo_vaga") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return TipoVaga.pegarLista();
        }
    },
    TAGS("tag_valor") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return contexto.getTagController().buscarTags();
        }
    },
    EMPRESAS("empresa_id") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return contexto.getEmpresaController().pegarEmpresas();
        }
    };

    private final String bancoDados;

    TipoFiltroVaga(String bancoDados) {
        this.bancoDados = bancoDados;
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
