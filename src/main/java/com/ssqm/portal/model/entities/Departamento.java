package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class Departamento extends UnidadeInstitucional {

    private final Set<AreaConhecimento> areas;
    private final String campusId;

    public Departamento(
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId) {

        this(
                UUID.randomUUID().toString(),
                codigo,
                nome,
                areas,
                campusId,
                true
        );
    }

    private Departamento(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {

        super(id, nome, codigo, ativo);

        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId nao pode ser vazio.");
        }

        if (areas == null) {
            throw new IllegalArgumentException("O conjunto de areas nao pode ser nulo.");
        }

        this.campusId = campusId.trim();
        this.areas = new HashSet<>(areas);
    }

    public static Departamento recriar(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {

        return new Departamento(
                id,
                codigo,
                nome,
                areas,
                campusId,
                ativo
        );
    }

    public Set<AreaConhecimento> getAreas() {
        return Set.copyOf(areas);
    }

    public void adicionarArea(AreaConhecimento area) {
        if (area == null) {
            throw new IllegalArgumentException("A area nao pode ser nula.");
        }

        areas.add(area);
    }

    public void removerArea(AreaConhecimento area) {
        areas.remove(area);
    }

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.DEPARTAMENTO;
    }

    @Override
    public String getCampusId() {
        return campusId;
    }
}