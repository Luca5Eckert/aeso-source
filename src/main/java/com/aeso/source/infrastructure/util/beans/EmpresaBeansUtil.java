package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.infrastructure.persistisse.dao.EmpresaDao;
import com.aeso.source.infrastructure.persistisse.repository.EmpresaRepositoryAdapter;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.UsuarioRepository;

public class EmpresaBeansUtil {

    private static final EmpresaDao EMPRESA_DAO = new EmpresaDao();
    private static final EmpresaRepository EMPRESA_REPOSITORY = new EmpresaRepositoryAdapter(EMPRESA_DAO);

    public static EmpresaRepository buscarEmpresaRepositorio() {return EMPRESA_REPOSITORY;}
}
