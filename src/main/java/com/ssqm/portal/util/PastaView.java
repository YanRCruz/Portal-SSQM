package com.ssqm.portal.util;

public enum PastaView {
    DISCENTE("discente"), DOCENTE("docente"), TECNICO("tecnico");

    private final String pasta;

    PastaView(String pasta) {
        this.pasta = pasta;
    }

    public String getPasta() {
        return pasta;
    }
}
