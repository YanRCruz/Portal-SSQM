package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

import java.util.Optional;
import java.util.UUID;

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

        this(
                UUID.randomUUID().toString(),
                codigo,
                nome,
                turno,
                ensino,
                periodoInicial,
                modalidade,
                campusId,
                departamentoId,
                true
        );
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

        if (turno == null) {
            throw new IllegalArgumentException("O turno nao pode ser nulo.");
        }

        if (ensino == null) {
            throw new IllegalArgumentException("O nivel de ensino nao pode ser nulo.");
        }

        if (periodoInicial == null) {
            throw new IllegalArgumentException("O periodo inicial nao pode ser nulo.");
        }

        if (modalidade == null) {
            throw new IllegalArgumentException("A modalidade do curso nao pode ser nula.");
        }

        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId nao pode ser vazio.");
        }

        this.turno = turno;
        this.ensino = ensino;
        this.periodoInicial = periodoInicial;
        this.modalidade = modalidade;
        this.campusId = campusId.trim();
        this.departamentoId = normalizarDepartamentoId(departamentoId);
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
                ativo
        );
    }

    public boolean isSuperior() {
        return ensino == NivelEnsino.SUPERIOR;
    }

    public Optional<String> getDepartamentoId() {
        return Optional.ofNullable(departamentoId);
    }

    public void vincularDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId nao pode ser vazio.");
        }

        this.departamentoId = departamentoId.trim();
    }

    public void desvincularDepartamento() {
        this.departamentoId = null;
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

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CURSO;
    }

    @Override
    public String getCampusId() {
        return campusId;
    }

    private static String normalizarDepartamentoId(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            return null;
        }

        return departamentoId.trim();
    }
}