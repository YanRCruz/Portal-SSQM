package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;

import java.util.HashSet;
import java.util.Set;

public final class Departamento extends UnidadeInstitucional {

    private final Set<AreaConhecimento> areas;
    private final String campusId;

    public Departamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        this(codigo, nome, areas, campusId, true);
    }

    private Departamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId, boolean ativo) {
        super(montarIdUnidade(campusId, "Departamento", codigo), nome, codigo, ativo);

        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId nao pode ser vazio.");
        }

        if (areas == null) {
            throw new IllegalArgumentException("O conjunto de areas nao pode ser nulo.");
        }

        this.campusId = campusId.trim();
        this.areas = new HashSet<>(areas);
    }

    public static Departamento recriar(String codigo, String nome, Set<AreaConhecimento> areas, String campusId, boolean ativo) {
        return new Departamento(codigo, nome, areas, campusId, ativo);
    }

    public Set<AreaConhecimento> getAreas() {
        return Set.copyOf(this.areas);
    }

    public void adicionarArea(AreaConhecimento area) {
        if (area == null) {
            throw new IllegalArgumentException("A area nao pode ser nula.");
        }

        this.areas.add(area);
    }

    public void removerArea(AreaConhecimento area) {
        this.areas.remove(area);
    }

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.DEPARTAMENTO;
    }

    @Override
    public String getCampusId() {
        return this.campusId;
    }
}
