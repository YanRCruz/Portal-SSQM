package com.ssqm.portal.model.enums;

public enum TipoDocMilitar {
    CAM(false),
    CDI(true),
    RESERVISTA(true),
    ISENCAO(true);

    private final boolean quitacaoDefinitiva;

    TipoDocMilitar(boolean quitacaoDefinitiva) {
        this.quitacaoDefinitiva = quitacaoDefinitiva;
    }

    public boolean isQuitacaoDefinitiva() {
        return quitacaoDefinitiva;
    }
}
