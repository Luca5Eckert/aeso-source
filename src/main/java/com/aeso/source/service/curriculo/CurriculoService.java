package com.aeso.source.service.curriculo;

import com.aeso.source.model.curriculo.exception.CurriculoException;
import com.aeso.source.repository.curriculo.CurriculoRepository;
import com.aeso.source.model.curriculo.Curriculo;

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

        if (curriculoRepository.buscarPorId(id).isEmpty()) throw new CurriculoException("Curriculo não existe com o id: " + id);
        curriculoRepository.deletar(id);
    }

    public void atualizarCurriculo(Curriculo curriculo) {
        if (curriculo == null) throw new CurriculoException("Curriculo não pode ser nulo");
        curriculoRepository.atualizar(curriculo);
    }

    public CurriculoService buscarCurriculoPorEmail(String email) {
        return (CurriculoService) curriculoRepository.buscarPorEmail(email).orElseThrow( () -> new CurriculoException("Curriculo não encontrado com o email: " + email));
    }

    public void deletarPorEmail(String email) {
    }
}
