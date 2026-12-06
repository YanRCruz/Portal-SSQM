package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.RegraEquivalenciaDAO;
import com.ssqm.portal.dao.mappers.RegraEquivalenciaMapper;
import com.ssqm.portal.model.entities.RegraEquivalencia;

public class RegraEquivalenciaDAOFileImpl extends GenericDAOFileImpl<RegraEquivalencia> implements RegraEquivalenciaDAO {

    public RegraEquivalenciaDAOFileImpl() {
        super("regras-equivalencia.csv", RegraEquivalenciaMapper.CABECALHO, new RegraEquivalenciaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(RegraEquivalencia entidade) {
        return entidade.getId();
    }
}
