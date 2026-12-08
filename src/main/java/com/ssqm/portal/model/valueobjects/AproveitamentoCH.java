package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.time.LocalDate;

import com.ssqm.portal.model.enums.TipoAproveitamentoCH;

public record AproveitamentoCH(TipoAproveitamentoCH tipo, String descricao, Duration chValidada, LocalDate dataHomologacao) {

    public AproveitamentoCH {
        if (tipo == null || descricao == null || chValidada == null || dataHomologacao == null) {
            throw new IllegalArgumentException("Preencha os dados do aproveitamento.");
        }
    }

    public Duration getChValidada() {
        return chValidada;
    }

    @Override
    public String toString() {
        return "AproveitamentoCH[ dados do aproveitamento ]";
    }
}
