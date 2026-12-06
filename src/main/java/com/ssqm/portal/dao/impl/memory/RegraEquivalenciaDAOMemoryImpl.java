package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.RegraEquivalenciaDAO;
import com.ssqm.portal.model.entities.RegraEquivalencia;

public class RegraEquivalenciaDAOMemoryImpl extends GenericDAOMemoryImpl<RegraEquivalencia> implements RegraEquivalenciaDAO {
    @Override
    protected String obterIdentificador(RegraEquivalencia entidade) {
        return entidade.getId();
    }
}
