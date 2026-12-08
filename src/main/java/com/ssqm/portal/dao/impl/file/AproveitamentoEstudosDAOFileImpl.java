package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.AproveitamentoEstudosDAO;
import com.ssqm.portal.dao.mappers.AproveitamentoEstudosMapper;
import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public class AproveitamentoEstudosDAOFileImpl extends GenericDAOFileImpl<AproveitamentoEstudos> implements AproveitamentoEstudosDAO {

    public AproveitamentoEstudosDAOFileImpl() {
        super("aproveitamentos-estudos.csv", AproveitamentoEstudosMapper.CABECALHO, new AproveitamentoEstudosMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(AproveitamentoEstudos entidade) {
        return entidade.getId();
    }
}
