package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.TagController;
import com.aeso.source.infrastructure.persistisse.dao.TagDao;
import com.aeso.source.infrastructure.persistisse.repository.TagRepositoryAdapter;
import com.aeso.source.service.tag.TagService;
import com.aeso.source.service.tag.mapper.TagMapper;
import com.aeso.source.service.tag.port.TagRepository;

public class TagBeansUtil {

    private final static TagDao TAG_DAO = new TagDao();
    private final static TagRepository TAG_REPOSITORY = new TagRepositoryAdapter(TAG_DAO);
    private final static TagService TAG_SERVICE = new TagService(TAG_REPOSITORY);
    private final static TagMapper TAG_MAPPER = new TagMapper();
    private final static TagController TAG_CONTROLLER = new TagController(TAG_SERVICE, TAG_MAPPER);


    public static TagController pegarInstanciaDeTagController(){
        return TAG_CONTROLLER;
    }

}
