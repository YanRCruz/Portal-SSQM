package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.model.entities.Setor;

public class SetorDAOMemoryImpl extends GenericDAOMemoryImpl<Setor> implements SetorDAO {
    @Override
    protected String obterIdentificador(Setor entidade) {
        return entidade.getId();
    }
}
