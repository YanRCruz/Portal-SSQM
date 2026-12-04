package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.DiarioAvaliacoes;

public interface DiarioAvaliacoesDAO {

    void salvar(String turmaId, DiarioAvaliacoes diario);

    Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId);

    List<DiarioAvaliacoes> listarTodos();

    void atualizar(String turmaId, DiarioAvaliacoes diario);

    void deletar(String turmaId);
}