package com.ssqm.portal.model.entities;

public abstract class Entidade {
    private final String id;

    protected Entidade(String id) {
        this.id = validarId(id);
    }

    public final String getId() {
        return id;
    }

    @Override
    public final boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (outro == null || getClass() != outro.getClass()) {
            return false;
        }
        Entidade entidade = (Entidade) outro;
        return id.equals(entidade.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    private static String validarId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O id não pode ser vazio.");
        }
        if (id.contains(";") || id.contains(":")) {
            throw new IllegalArgumentException("O id não pode conter ';' ou ':'.");
        }
        return id.trim();
    }
}
