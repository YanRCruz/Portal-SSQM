package com.ssqm.portal.model.entities;

import java.util.Optional;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public final class Curso extends UnidadeInstitucional {

    private final Turno turno;
    private final NivelEnsino ensino;
    private final PeriodoLetivo periodoInicial;
    private final ModalidadeCurso modalidade;
    private final String campusId;
    private String departamentoId;

    public Curso(
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId) {
        super(montarIdUnidade(campusId, "Curso", codigo), nome, codigo, true);
        if (turno == null || ensino == null || periodoInicial == null || modalidade == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do curso não podem ser nulos.");
        }
        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId não pode ser vazio.");
        }
        this.turno = turno;
        this.ensino = ensino;
        this.periodoInicial = periodoInicial;
        this.modalidade = modalidade;
        this.campusId = normalizarCodigo(campusId);
        this.departamentoId = normalizarDepartamentoId(departamentoId);
    }

    private Curso(
            String id,
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId,
            boolean ativo) {
        super(id, nome, codigo, ativo);
        if (turno == null || ensino == null || periodoInicial == null || modalidade == null || campusId == null) {
            throw new IllegalArgumentException("Os dados do curso não podem ser nulos.");
        }
        this.turno = turno;
        this.ensino = ensino;
        this.periodoInicial = periodoInicial;
        this.modalidade = modalidade;
        this.campusId = campusId.trim();
        this.departamentoId = departamentoId;
    }

    public static Curso recriar(
            String id,
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId,
            boolean ativo) {
        if (id == null
                || codigo == null
                || nome == null
                || turno == null
                || ensino == null
                || periodoInicial == null
                || modalidade == null
                || campusId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Curso(
                id,
                codigo,
                nome,
                turno,
                ensino,
                periodoInicial,
                modalidade,
                campusId,
                departamentoId,
                ativo);
    }

    public boolean isSuperior() {
        return ensino == NivelEnsino.SUPERIOR;
    }

    public Optional<String> getDepartamentoId() {
        return Optional.ofNullable(departamentoId);
    }

    public void vincularDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        this.departamentoId = departamentoId.trim();
    }

    public void desvincularDepartamento() {
        departamentoId = null;
    }

    public Turno getTurno() {
        return turno;
    }

    public NivelEnsino getEnsino() {
        return ensino;
    }

    public PeriodoLetivo getPeriodoInicial() {
        return periodoInicial;
    }

    public ModalidadeCurso getModalidade() {
        return modalidade;
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CURSO;
    }

    public String getCampusId() {
        return campusId;
    }

    private static String normalizarDepartamentoId(String id) {
        return id == null || id.trim().isEmpty() ? null : id.trim();
    }
}