package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;

public interface MatriculaDAO extends GenericDAO<MatriculaTurma, String> {

    List<MatriculaTurma> listarPorDiscente(String discenteId);

    List<MatriculaTurma> listarPorTurma(String turmaId);

    List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao);

    List<MatriculaTurma> listarEmCursoPorDiscente(String discenteId);

    Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId);

    int contarPorTurma(String turmaId);

    int contarPorTurmaESituacao(String turmaId, SituacaoMatriculaTurma situacao);
}
