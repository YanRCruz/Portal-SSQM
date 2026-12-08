package com.ssqm.portal.model.entities;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

import com.ssqm.portal.model.enums.StatusAproveitamento;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public final class AproveitamentoEstudos extends EntidadeRaiz implements Inativavel {

    private final String discenteId;
    private final String matrizId;
    private final String disciplinaAlvoId;
    private final OrigemAproveitamento origem;
    private final Duration cargaHorariaAproveitada;
    private StatusAproveitamento status;
    private Nota notaEquivalente;
    private PeriodoLetivo periodoDeferimento;
    private String parecer;
    private boolean ativo;

    public AproveitamentoEstudos(
            String id,
            String discenteId,
            String matrizId,
            String disciplinaAlvoId,
            OrigemAproveitamento origem,
            Duration carga,
            String parecer) {
        this(
                id,
                true,
                discenteId,
                matrizId,
                disciplinaAlvoId,
                origem,
                StatusAproveitamento.SOLICITADO,
                carga,
                null,
                null,
                parecer);
    }

    private AproveitamentoEstudos(
            String id,
            boolean ativo,
            String d,
            String m,
            String alvo,
            OrigemAproveitamento o,
            StatusAproveitamento s,
            Duration c,
            Nota n,
            PeriodoLetivo p,
            String parecer) {
        super(id);
        if (d == null || d.isBlank() || m == null || m.isBlank() || alvo == null || alvo.isBlank()) {
            throw new IllegalArgumentException("Identificadores obrigatórios.");
        }
        this.origem = Objects.requireNonNull(o);
        this.status = Objects.requireNonNull(s);
        this.cargaHorariaAproveitada = Objects.requireNonNull(c);
        if (c.isNegative() || c.isZero()) {
            throw new IllegalArgumentException("Carga horária inválida.");
        }
        this.discenteId = d;
        this.matrizId = m;
        this.disciplinaAlvoId = alvo;
        this.notaEquivalente = n;
        this.periodoDeferimento = p;
        this.parecer = parecer == null ? "" : parecer;
        this.ativo = ativo;
    }

    public static AproveitamentoEstudos recriar(
            String id,
            boolean ativo,
            String d,
            String m,
            String alvo,
            OrigemAproveitamento o,
            StatusAproveitamento s,
            Duration c,
            Nota n,
            PeriodoLetivo p,
            String parecer) {
        return new AproveitamentoEstudos(id, ativo, d, m, alvo, o, s, c, n, p, parecer);
    }

    public void deferir(PeriodoLetivo periodo, Nota nota, String parecer) {
        validarSolicitado();
        this.periodoDeferimento = Objects.requireNonNull(periodo);
        this.notaEquivalente = Objects.requireNonNull(nota);
        if (parecer == null || parecer.isBlank()) {
            throw new IllegalArgumentException("Parecer obrigatório.");
        }
        this.parecer = parecer.trim();
        this.status = StatusAproveitamento.DEFERIDO;
    }

    public void indeferir(String parecer) {
        validarSolicitado();
        if (parecer == null || parecer.isBlank()) {
            throw new IllegalArgumentException("Parecer obrigatório.");
        }
        this.parecer = parecer.trim();
        this.status = StatusAproveitamento.INDEFERIDO;
    }

    private void validarSolicitado() {
        if (status != StatusAproveitamento.SOLICITADO) {
            throw new IllegalStateException("Solicitação já analisada.");
        }
    }

    public Optional<Nota> getNotaEquivalente() {
        return Optional.ofNullable(notaEquivalente);
    }

    public Optional<PeriodoLetivo> getPeriodoDeferimento() {
        return Optional.ofNullable(periodoDeferimento);
    }

    public String getDiscenteId() {
        return discenteId;
    }

    public String getMatrizId() {
        return matrizId;
    }

    public String getDisciplinaAlvoId() {
        return disciplinaAlvoId;
    }

    public OrigemAproveitamento getOrigem() {
        return origem;
    }

    public StatusAproveitamento getStatus() {
        return status;
    }

    public Duration getCargaHorariaAproveitada() {
        return cargaHorariaAproveitada;
    }

    public String getParecer() {
        return parecer;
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