package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Disciplina;

import java.util.List;
import java.util.Optional;

public interface DisciplinaDAO extends GenericDAO<Disciplina, String> {
    Optional<Disciplina> buscarPorCodigo(String codigo);
    
    List<Disciplina> listarAtivas();
    List<Disciplina> listarPorDepartamento(String departamentoId);
}
