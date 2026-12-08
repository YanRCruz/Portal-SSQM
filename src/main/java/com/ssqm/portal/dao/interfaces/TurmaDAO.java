package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public interface TurmaDAO extends GenericDAO<Turma, String> {

    Optional<Turma> buscarPorCodigo(String codigo);

    List<Turma> listarPorDisciplina(String disciplinaId);

    List<Turma> listarPorDocente(String docenteId);

    List<Turma> listarPorPeriodo(PeriodoLetivo periodo);
}
