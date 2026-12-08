package com.ssqm.portal.model.entities;

import java.util.Objects;
import java.util.Set;

import com.ssqm.portal.model.interfaces.Inativavel;

public final class RegraEquivalencia extends EntidadeRaiz implements Inativavel {

    private String disciplinaAlvoId;
    private Set<String> conjuntoEquivalenteIds;
    private boolean bidirecional;
    private boolean ativo;

    public RegraEquivalencia(String id, String alvo, Set<String> equivalentes, boolean bidirecional) {
        this(id, alvo, equivalentes, bidirecional, true);
    }

    private RegraEquivalencia(String id, String alvo, Set<String> eq, boolean bi, boolean ativo) {
        super(id);
        validar(alvo, eq, bi);
        this.disciplinaAlvoId = alvo;
        this.conjuntoEquivalenteIds = Set.copyOf(eq);
        this.bidirecional = bi;
        this.ativo = ativo;
    }

    public static RegraEquivalencia recriar(String id, boolean ativo, String alvo, Set<String> eq, boolean bi) {
        return new RegraEquivalencia(id, alvo, eq, bi, ativo);
    }

    public boolean isSatisfeitaPor(Set<String> ids) {
        Objects.requireNonNull(ids);
        if (ids.contains(disciplinaAlvoId)) {
            return true;
        }
        for (String id : conjuntoEquivalenteIds) {
            if (ids.contains(id)) {
                return true;
            }
        }
        return false;
    }

    public void redefinir(String alvo, Set<String> eq, boolean bi) {
        validar(alvo, eq, bi);
        disciplinaAlvoId = alvo;
        conjuntoEquivalenteIds = Set.copyOf(eq);
        bidirecional = bi;
    }

    private void validar(String alvo, Set<String> eq, boolean bi) {
        if (alvo == null || alvo.isBlank() || eq == null || eq.isEmpty() || eq.contains(alvo)) {
            throw new IllegalArgumentException("Regra de equivalência inválida.");
        }
        for (String id : eq) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Identificador inválido.");
            }
        }
    }

    public String getDisciplinaAlvoId() {
        return disciplinaAlvoId;
    }

    public Set<String> getConjuntoEquivalenteIds() {
        return conjuntoEquivalenteIds;
    }

    public boolean isBidirecional() {
        return bidirecional;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }
}