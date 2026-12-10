package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.mappers.DepartamentoMapper;
import com.ssqm.portal.model.entities.Departamento;

public class DepartamentoDAOFileImpl extends GenericDAOFileImpl<Departamento> implements DepartamentoDAO {

    public DepartamentoDAOFileImpl() {
        super("departamentos.csv", DepartamentoMapper.CABECALHO, new DepartamentoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Departamento entidade) {
        return entidade.getId();
    }
}
