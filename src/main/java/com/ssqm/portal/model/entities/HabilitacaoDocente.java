package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Objects;

import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.util.TimeUtils;

public abstract class HabilitacaoDocente extends Entidade implements Inativavel {

    private final LocalDate dataAprovacao;
    private final String numeroPortaria;
    private int nivelPreferencia;
    private boolean ativo;
    private LocalDate dataAtivacao;
    private LocalDate dataInativacao;

    protected HabilitacaoDocente(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao) {
        super(id);
        this.dataAprovacao = Objects.requireNonNull(dataAprovacao, "A data de aprovação não pode ser nula.");
        this.numeroPortaria = Objects.requireNonNull(numeroPortaria, "O número da portaria não pode ser nulo.");
        if (nivelPreferencia < 0) {
            throw new IllegalArgumentException("O nível de preferência não pode ser negativo.");
        }
        this.nivelPreferencia = nivelPreferencia;
        this.ativo = ativo;
        this.dataAtivacao = dataAtivacao;
        this.dataInativacao = dataInativacao;
    }

    public abstract boolean aptoALecionar(Lecionavel alvo);

    public LocalDate getDataAprovacao() {
        return dataAprovacao;
    }

    public String getNumeroPortaria() {
        return numeroPortaria;
    }

    public int getNivelPreferencia() {
        return nivelPreferencia;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    public LocalDate getDataAtivacao() {
        return dataAtivacao;
    }

    public LocalDate getDataInativacao() {
        return dataInativacao;
    }

    public void atualizarPreferencia(int preferencia) {
        if (preferencia < 0) {
            throw new IllegalArgumentException("A preferência não pode ser negativa.");
        }
        nivelPreferencia = preferencia;
    }

    @Override
    public void ativar() {
        ativo = true;
        dataAtivacao = TimeUtils.hoje();
        dataInativacao = null;
    }

    @Override
    public void inativar() {
        ativo = false;
        dataInativacao = TimeUtils.hoje();
    }
}