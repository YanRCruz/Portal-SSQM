package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.dao.mappers.MandatoGestaoMapper;
import com.ssqm.portal.model.entities.MandatoGestao;

public class MandatoGestaoDAOFileImpl extends GenericDAOFileImpl<MandatoGestao> implements MandatoGestaoDAO {

    public MandatoGestaoDAOFileImpl() {
        super("mandatos-gestao.csv", MandatoGestaoMapper.CABECALHO, new MandatoGestaoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MandatoGestao entidade) {
        return entidade.getId();
    }
}
