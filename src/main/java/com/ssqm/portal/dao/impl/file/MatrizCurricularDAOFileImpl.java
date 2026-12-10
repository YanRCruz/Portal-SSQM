package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.mappers.MatrizCurricularMapper;
import com.ssqm.portal.model.entities.MatrizCurricular;

public class MatrizCurricularDAOFileImpl extends GenericDAOFileImpl<MatrizCurricular> implements MatrizCurricularDAO {

    public MatrizCurricularDAOFileImpl() {
        super("matrizes_curriculares.csv", MatrizCurricularMapper.CABECALHO, new MatrizCurricularMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MatrizCurricular entidade) {
        return entidade.getId();
    }
}
