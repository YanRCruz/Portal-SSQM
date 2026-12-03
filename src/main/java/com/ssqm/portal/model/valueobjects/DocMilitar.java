package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;

import com.ssqm.portal.model.enums.TipoDocMilitar;

public record DocMilitar(
        String numeroRA,
        TipoDocMilitar tipo,
        String orgaoExpedidor,
        LocalDate dataExpedicao) {

    public DocMilitar {
        if (numeroRA == null || tipo == null || dataExpedicao == null) {
            throw new IllegalArgumentException("Preencha os dados do documento militar.");
        }
        if (orgaoExpedidor == null) {
            orgaoExpedidor = "Ministério da Defesa";
        }
    }

    public boolean is12Digitos() {
        return CPF.somenteDigitos(numeroRA).length() == 12;
    }

    public boolean isQuitacaoDefinitiva() {
        return tipo.isQuitacaoDefinitiva();
    }

    public String formatado() {
        String digitos = CPF.somenteDigitos(numeroRA);
        if (digitos.length() != 12) {
            return numeroRA;
        }
        return digitos.substring(0, 2) + "."
                + digitos.substring(2, 5) + "."
                + digitos.substring(5, 11) + "-"
                + digitos.substring(11, 12);
    }

    @Override
    public String toString() {
        return "DocMilitar[ dado oculto ]";
    }
}
