package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.model.entities.MatrizCurricular;

public class MatrizCurricularDAOMemoryImpl extends GenericDAOMemoryImpl<MatrizCurricular> implements MatrizCurricularDAO {
    @Override
    protected String obterIdentificador(MatrizCurricular entidade) {
        return entidade.getId();
    }
}
