package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

import com.ssqm.portal.model.enums.SituacaoENADE;

public record RegistroConclusao(
        LocalDate dataConclusao,
        LocalDate colacaoGrau,
        LocalDate expedicaoDiploma,
        LocalDate dataENADE,
        SituacaoENADE situacaoENADE,
        String tituloTCCInformado) {

    public RegistroConclusao {
        Objects.requireNonNull(dataConclusao, "A data de conclusão não pode ser nula.");
        Objects.requireNonNull(situacaoENADE, "A situação do ENADE não pode ser nula.");

        if (tituloTCCInformado != null) {
            tituloTCCInformado = tituloTCCInformado.trim();
            if (tituloTCCInformado.isEmpty()) {
                tituloTCCInformado = null;
            }
        }
    }

    public String formatado() {
        StringJoiner dados = new StringJoiner(" | ");

        dados.add("Conclusão: " + dataConclusao);

        if (colacaoGrau != null) {
            dados.add("Colação de grau: " + colacaoGrau);
        }

        if (expedicaoDiploma != null) {
            dados.add("Expedição do diploma: " + expedicaoDiploma);
        }

        if (dataENADE != null) {
            dados.add("Data do ENADE: " + dataENADE);
        }

        dados.add("Situação do ENADE: " + situacaoENADE.getDescricao());

        if (tituloTCCInformado != null) {
            dados.add("Título do TCC: " + tituloTCCInformado);
        }

        return dados.toString();
    }

    public Optional<String> tituloTCC() {
        return Optional.ofNullable(tituloTCCInformado);
    }
}