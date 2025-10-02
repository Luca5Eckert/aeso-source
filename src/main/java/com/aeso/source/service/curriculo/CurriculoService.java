package com.aeso.source.service.curriculo;

import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.model.curriculo.exception.CurriculoException;
import com.aeso.source.repository.CurriculoRepository;
import com.aeso.source.model.curriculo.Curriculo;

import java.util.List;

public class CurriculoService {

    private final CurriculoRepository curriculoRepository;

    public CurriculoService(CurriculoRepository curriculoRepository) {
        this.curriculoRepository = curriculoRepository;
    }


    public void adicionarCurriculo(Curriculo curriculo) {
        curriculoRepository.adicionar(curriculo);
    }

    public Curriculo buscarCurriculoPorId(long id) {

        return  curriculoRepository.buscarPorId(id).orElseThrow( () -> new CurriculoException("Curriculo não encontrado com o id: " + id));
    }

    public void deletarPorId(long id) {

        curriculoRepository.buscarPorId(id).orElseThrow(() ->  new CurriculoException("Curriculo não existe com o id: " + id));
        curriculoRepository.deletar(id);
    }

    public void atualizarCurriculo(Curriculo curriculo) {
        if (curriculo == null) throw new CurriculoException("Curriculo não pode ser nulo");
        curriculoRepository.atualizar(curriculo);
    }

    public List<Curriculo> buscarCurriculoPorEmail(String email) {
        return curriculoRepository.buscarPorEmail(email);
    }

    public List<Curriculo> pegarCurriculoIdUsuario(long usuario_id){
        return curriculoRepository.buscarCurriculoIdUsuario(usuario_id);
    }

    public VisualizarCurriculoResponse pegarCurriculoPorCandidatura(long idCandidatura) {
        return curriculoRepository.pegarCurriculoPorCandidatura(idCandidatura).orElseThrow(() -> new CurriculoException("Nenhum curriculo associado a candidatura"));   }
}

