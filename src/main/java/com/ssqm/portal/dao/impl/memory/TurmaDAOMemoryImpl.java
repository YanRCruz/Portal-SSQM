package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaDAOMemoryImpl extends GenericDAOMemoryImpl<Turma> implements TurmaDAO {

    @Override
    protected String obterIdentificador(Turma turma) {
        return turma.getId();
    }

    @Override
    public Optional<Turma> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return Optional.of(turma);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Turma> listarPorDisciplina(String disciplinaId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDisciplinaId().equals(disciplinaId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorDocente(String docenteId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDocentesId().contains(docenteId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorPeriodo(PeriodoLetivo periodo) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getPeriodo().equals(periodo)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }
}
