package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;

public class DiarioAvaliacoesDAOMemoryImpl implements DiarioAvaliacoesDAO {
    private final Map<String, DiarioAvaliacoes> cache = new HashMap<>();

    @Override
    public synchronized void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (cache.containsKey(turmaId)) throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
        cache.put(turmaId, diario);
    }

    @Override
    public synchronized Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId) {
        return Optional.ofNullable(cache.get(turmaId));
    }

    @Override
    public synchronized List<DiarioAvaliacoes> listarTodos() {
        return new ArrayList<>(cache.values());
    }

    @Override
    public synchronized void atualizar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (!cache.containsKey(turmaId)) throw new IllegalArgumentException("Diário não encontrado: " + turmaId);
        cache.put(turmaId, diario);
    }

    @Override
    public synchronized void deletar(String turmaId) {
        cache.remove(turmaId);
    }

    private void validar(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || turmaId.trim().isEmpty() || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }
    }
}
