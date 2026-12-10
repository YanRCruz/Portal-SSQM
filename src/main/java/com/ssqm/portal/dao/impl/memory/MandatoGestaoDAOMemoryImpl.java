package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.model.entities.MandatoGestao;

public class MandatoGestaoDAOMemoryImpl extends GenericDAOMemoryImpl<MandatoGestao> implements MandatoGestaoDAO {
    @Override
    protected String obterIdentificador(MandatoGestao entidade) {
        return entidade.getId();
    }
}
