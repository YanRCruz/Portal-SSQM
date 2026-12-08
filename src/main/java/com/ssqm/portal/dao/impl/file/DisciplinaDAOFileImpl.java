package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.mappers.DisciplinaMapper;
import com.ssqm.portal.model.entities.Disciplina;

public class DisciplinaDAOFileImpl extends GenericDAOFileImpl<Disciplina> implements DisciplinaDAO {

    public DisciplinaDAOFileImpl() {
        super("disciplinas.csv", DisciplinaMapper.CABECALHO, new DisciplinaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Disciplina disciplina) {
        return disciplina.getCodigo();
    }

    @Override
    public Optional<Disciplina> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        return buscarPorId(codigo.trim().toUpperCase(Locale.ROOT));
    }

    @Override
    public List<Disciplina> listarAtivas() {
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.isAtivo()) {
                resultado.add(copiarEntidade(disciplina));
            }
        }
        return resultado;
    }

    @Override
    public List<Disciplina> listarPorDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.getDepartamentoId().equals(departamentoId.trim())) {
                resultado.add(copiarEntidade(disciplina));
            }
        }
        return resultado;
    }
}
