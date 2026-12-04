package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.mappers.CampusMapper;
import com.ssqm.portal.model.entities.Campus;

public class CampusDAOFileImpl extends GenericDAOFileImpl<Campus> implements CampusDAO {

    public CampusDAOFileImpl() {
        super("campi.csv", CampusMapper.CABECALHO, new CampusMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Campus entidade) {
        return entidade.getId();
    }
}
