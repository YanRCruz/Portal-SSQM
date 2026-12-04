package com.ssqm.portal.dao.interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.RegistroAula;

public interface PresencaDAO extends GenericDAO<RegistroAula, String> {

    List<RegistroAula> listarPorTurma(String turmaId);

    List<RegistroAula> listarPorMatricula(String matriculaTurmaId);

    Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data);
}
