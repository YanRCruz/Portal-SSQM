package com.ssqm.portal.model.enums;

import java.math.BigDecimal;

public enum RegraRecuperacao {
    SUBSTITUIR_SE_MAIOR,
    SUBSTITUIR_SEMPRE,
    MEDIA_ARITMETICA,
    NENHUMA;

    public BigDecimal aplicar(BigDecimal notaRegular, BigDecimal notaRecuperacao) {
        if (notaRegular == null || notaRecuperacao == null) {
            throw new IllegalArgumentException("As notas não podem ser nulas.");
        }

        switch (this) {
            case SUBSTITUIR_SE_MAIOR:
                return notaRegular.compareTo(notaRecuperacao) >= 0
                        ? notaRegular : notaRecuperacao;
            case SUBSTITUIR_SEMPRE:
                return notaRecuperacao;
            case MEDIA_ARITMETICA:
                return notaRegular.add(notaRecuperacao).divide(BigDecimal.valueOf(2));
            case NENHUMA:
                return notaRegular;
            default:
                throw new IllegalStateException("Regra de recuperação não reconhecida.");
        }
    }
}
