package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.model.entities.Campus;

public class CampusDAOMemoryImpl extends GenericDAOMemoryImpl<Campus> implements CampusDAO {
    @Override
    protected String obterIdentificador(Campus entidade) {
        return entidade.getId();
    }
}
