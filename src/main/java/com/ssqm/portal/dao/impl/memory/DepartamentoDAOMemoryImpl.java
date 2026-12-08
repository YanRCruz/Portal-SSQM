package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.model.entities.Departamento;

public class DepartamentoDAOMemoryImpl extends GenericDAOMemoryImpl<Departamento> implements DepartamentoDAO {
    @Override
    protected String obterIdentificador(Departamento entidade) {
        return entidade.getId();
    }
}
