package com.ssqm.portal.view.navigation.loader;

public enum PastaFXMLS {
    DISCENTE("discente"), DOCENTE("docente"), TAE("tae");

    private final String pasta;

    PastaFXMLS(String pasta) {
        this.pasta = pasta;
    }

    public String getPasta() {
        return pasta;
    }
}
