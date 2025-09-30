package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.TagDao;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.service.tag.port.TagRepository;

import java.util.List;
import java.util.Optional;

public class TagRepositoryAdapter implements TagRepository {

    private final TagDao tagDao;

    public TagRepositoryAdapter(TagDao tagDao) {
        this.tagDao = tagDao;
    }

    @Override
    public void adicionar(Tag tag) {
        tagDao.adicionar(tag);
    }

    @Override
    public Optional<Tag> buscarPeloValor(String valor) {
        return tagDao.buscarPeloValor(valor);
    }

    @Override
    public List<Tag> buscarTags() {
        return tagDao.buscarTags();
    }

    @Override
    public List<Tag> buscarTagsAssociadasPorUsuario(long idUsuario) {
        return tagDao.buscarTagsAssociadasPorUsuario(idUsuario);
    }

    @Override
    public void deletarAssociacaoComUsuario(String tag, long idSessao) {
        tagDao.deletarAssociacaoComUsuario(tag, idSessao);
    }

    @Override
    public boolean existeRelacaoEntreTagEUsuario(String tag, long idSessao) {
        return tagDao.existeRelacaoEntreTagEUsuario(tag, idSessao);
    }

    @Override
    public void adicionarAssociacaoTagUsuario(String tag, long idSessao) {
        tagDao.adicionarAssociacaoTagUsuario(tag, idSessao);
    }
}
