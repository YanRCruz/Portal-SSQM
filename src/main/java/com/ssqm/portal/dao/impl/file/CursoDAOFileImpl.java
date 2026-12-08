package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.mappers.CursoMapper;
import com.ssqm.portal.model.entities.Curso;

public class CursoDAOFileImpl extends GenericDAOFileImpl<Curso> implements CursoDAO {

    public CursoDAOFileImpl() {
        super("cursos.csv", CursoMapper.CABECALHO, new CursoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Curso entidade) {
        return entidade.getId();
    }
}
