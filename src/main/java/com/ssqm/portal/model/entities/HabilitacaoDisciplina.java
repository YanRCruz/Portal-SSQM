package com.ssqm.portal.model.entities;

import java.time.LocalDate;

import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.util.TimeUtils;

public final class HabilitacaoDisciplina extends HabilitacaoDocente {

    private final String disciplinaId;

    public HabilitacaoDisciplina(
            String docenteId,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            String disciplinaId) {
        super(
                montarId(docenteId, disciplinaId),
                dataAprovacao,
                numeroPortaria,
                nivelPreferencia,
                true,
                TimeUtils.hoje(),
                null);
        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }
        this.disciplinaId = disciplinaId.trim();
    }
    
    private HabilitacaoDisciplina(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String disciplinaId) {

        super(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao
        );

        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }

        this.disciplinaId = disciplinaId.trim();
    }

    private static String montarId(String docenteId, String disciplinaId) {
        if (docenteId == null || docenteId.trim().isEmpty() || disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados da habilitação não podem ser nulos.");
        }
        return docenteId.trim() + "_HabilitacaoDisciplina_" + disciplinaId.trim();
    }

    public static HabilitacaoDisciplina recriar(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String docenteId,
            String disciplinaId) {

        if (id == null || dataAprovacao == null || numeroPortaria == null || docenteId == null || disciplinaId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }

        return new HabilitacaoDisciplina(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao,
            disciplinaId
        );
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    @Override
    public boolean aptoALecionar(Lecionavel alvo) {
        return isAtivo() && alvo != null && disciplinaId.equals(alvo.identificador());
    }
}