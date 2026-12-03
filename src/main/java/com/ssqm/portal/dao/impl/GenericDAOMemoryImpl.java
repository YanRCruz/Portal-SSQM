package com.ssqm.portal.dao.impl;

import com.ssqm.portal.dao.interfaces.GenericDAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class GenericDAOMemoryImpl<T> implements GenericDAO<T, String> {

    protected final Map<String, T> cacheEmMemoria = new HashMap<>();

    protected abstract String obterIdentificador(T entidade);

    @Override
    public synchronized void salvar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }
        String id = obterIdentificador(entidade);
        if (cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro já cadastrado: " + id);
        }
        cacheEmMemoria.put(id, entidade);
    }

    @Override
    public synchronized Optional<T> buscarPorId(String id) {
        return Optional.ofNullable(cacheEmMemoria.get(id));
    }

    @Override
    public synchronized List<T> listarTodos() {
        return new ArrayList<>(cacheEmMemoria.values());
    }

    @Override
    public synchronized void atualizar(T entidade) {
        String id = obterIdentificador(entidade);
        if (!cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro não encontrado: " + id);
        }
        cacheEmMemoria.put(id, entidade);
    }

    @Override
    public synchronized void deletar(String id) {
        cacheEmMemoria.remove(id);
    }
}
