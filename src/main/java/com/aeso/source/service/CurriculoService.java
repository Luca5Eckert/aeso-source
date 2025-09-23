package com.aeso.source.service;

import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.curriculo.exception.CurriculoException;
import com.aeso.source.repository.CurriculoRepository;

import java.util.List;

public class CurriculoService {

    private final CurriculoRepository curriculoRepository;

    public CurriculoService(CurriculoRepository curriculoRepository) {
        this.curriculoRepository = curriculoRepository;
    }


    public void adicionarCurriculo(Curriculo curriculo) {
        if (curriculo == null) {
            throw new CurriculoException("O currículo não pode ser nulo.");
        }

        curriculoRepository.criar(curriculo);
    }

    public Curriculo buscarCurriculoPorId(long id) {
        return curriculoRepository.buscarPorId(id)
                .orElseThrow(() -> new CurriculoException("Currículo não encontrado com o id: " + id));
    }

    public List<Curriculo> buscarTodosCurriculos() {
        return curriculoRepository.buscarTodos();
    }

    public void atualizarCurriculo(Curriculo curriculo) {
        if (curriculo == null) {
            throw new CurriculoException("O currículo não pode ser nulo.");
        }

        curriculoRepository.buscarPorId(curriculo.getId())
                .orElseThrow(() -> new CurriculoException("Não foi possível atualizar. Currículo com id " + curriculo.getId() + " não encontrado."));

        curriculoRepository.atualizar(curriculo);
    }

    public void deletarCurriculo(long id) {
        curriculoRepository.buscarPorId(id)
                .orElseThrow(() -> new CurriculoException("Não foi possível deletar. Currículo com id " + id + " não encontrado."));

        curriculoRepository.deletar(id);
    }
}