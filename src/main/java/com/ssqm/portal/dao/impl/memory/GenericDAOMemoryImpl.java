package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.GenericDAO;

public abstract class GenericDAOMemoryImpl<T> implements GenericDAO<T, String> {

    protected final Map<String, T> cacheEmMemoria = new LinkedHashMap<>();

    protected abstract String obterIdentificador(T entidade);

    @Override
    public void salvar(T entidade) {
        validar(entidade);

        String id = validarIdentificador(obterIdentificador(entidade));

        if (cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro já cadastrado: " + id);
        }

        cacheEmMemoria.put(id, entidade);
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }

        return Optional.ofNullable(cacheEmMemoria.get(id.trim()));
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(cacheEmMemoria.values());
    }

    @Override
    public void atualizar(T entidade) {
        validar(entidade);

        String id = validarIdentificador(obterIdentificador(entidade));

        if (!cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro não encontrado: " + id);
        }

        cacheEmMemoria.put(id, entidade);
    }

    @Override
    public void deletar(String id) {
        if (id != null && !id.trim().isEmpty()) {
            cacheEmMemoria.remove(id.trim());
        }
    }

    private void validar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }
    }

    private String validarIdentificador(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador não pode ser vazio.");
        }

        return id.trim();
    }
}
