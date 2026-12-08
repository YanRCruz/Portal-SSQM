package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.model.entities.Curso;

public class CursoDAOMemoryImpl extends GenericDAOMemoryImpl<Curso> implements CursoDAO {
    @Override
    protected String obterIdentificador(Curso entidade) {
        return entidade.getId();
    }
}
