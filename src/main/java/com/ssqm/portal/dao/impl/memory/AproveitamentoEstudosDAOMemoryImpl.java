package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.AproveitamentoEstudosDAO;
import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public class AproveitamentoEstudosDAOMemoryImpl extends GenericDAOMemoryImpl<AproveitamentoEstudos> implements AproveitamentoEstudosDAO {
    @Override
    protected String obterIdentificador(AproveitamentoEstudos entidade) {
        return entidade.getId();
    }
}
