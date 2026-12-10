package com.ssqm.portal.model.entities;

import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;

public final class Departamento extends UnidadeInstitucional {

    private final Set<AreaConhecimento> areas;
    private final String campusId;

    public Departamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        super(montarIdUnidade(campusId, "Departamento", codigo), nome, codigo, true);
        if (campusId == null || campusId.trim().isEmpty() || areas == null) {
            throw new IllegalArgumentException("Os dados do departamento não podem ser nulos.");
        }
        this.campusId = normalizarCodigo(campusId);
        this.areas = new HashSet<>(areas);
    }

    private Departamento(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {
        super(id, nome, codigo, ativo);
        if (areas == null || campusId == null) {
            throw new IllegalArgumentException("Os dados do departamento não podem ser nulos.");
        }
        this.areas = new HashSet<>(areas);
        this.campusId = campusId.trim();
    }

    public static Departamento recriar(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {
        if (id == null || codigo == null || nome == null || areas == null || campusId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Departamento(id, codigo, nome, areas, campusId, ativo);
    }

    public Set<AreaConhecimento> getAreas() {
        return Set.copyOf(areas);
    }

    public void adicionarArea(AreaConhecimento area) {
        if (area == null) {
            throw new IllegalArgumentException("A área não pode ser nula.");
        }
        areas.add(area);
    }

    public void removerArea(AreaConhecimento area) {
        areas.remove(area);
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.DEPARTAMENTO;
    }

    public String getCampusId() {
        return campusId;
    }
}