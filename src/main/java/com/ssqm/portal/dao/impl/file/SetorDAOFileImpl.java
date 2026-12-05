package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.dao.mappers.SetorMapper;
import com.ssqm.portal.model.entities.Setor;

public class SetorDAOFileImpl extends GenericDAOFileImpl<Setor> implements SetorDAO {

    public SetorDAOFileImpl() {
        super("setores.csv", SetorMapper.CABECALHO, new SetorMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Setor entidade) {
        return entidade.getId();
    }
}
