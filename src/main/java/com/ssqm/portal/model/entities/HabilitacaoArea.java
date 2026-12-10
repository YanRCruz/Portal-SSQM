package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Objects;

import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.util.TimeUtils;

public final class HabilitacaoArea extends HabilitacaoDocente {

    private final AreaConhecimento area;

    public HabilitacaoArea(
            String docenteId,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            AreaConhecimento area) {
        super(
                montarId(docenteId, area),
                dataAprovacao,
                numeroPortaria,
                nivelPreferencia,
                true,
                TimeUtils.hoje(),
                null);
        this.area = Objects.requireNonNull(area, "A área não pode ser nula.");
    }

    private HabilitacaoArea(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            AreaConhecimento area) {

        super(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao
        );

        this.area = Objects.requireNonNull(
            area,
            "A área não pode ser nula."
        );
    }

    private static String montarId(String docenteId, AreaConhecimento area) {
        if (docenteId == null || docenteId.trim().isEmpty() || area == null) {
            throw new IllegalArgumentException("Os dados da habilitação não podem ser nulos.");
        }
        return docenteId.trim() + "_HabilitacaoArea_" + area.codigoCapes();
    }

    public static HabilitacaoArea recriar(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String docenteId,
            AreaConhecimento area) {

        if (id == null || dataAprovacao == null || numeroPortaria == null || docenteId == null || area == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }

        return new HabilitacaoArea(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao,
            area
        );
    }

    public AreaConhecimento getArea() {
        return area;
    }

    @Override
    public boolean aptoALecionar(Lecionavel alvo) {
        return isAtivo() && alvo != null && area.equals(alvo.areaConhecimento());
    }
}