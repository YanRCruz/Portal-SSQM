package com.ssqm.portal.model.enums;

public enum UF {
    AC(true), AL(true), AP(true), AM(true), BA(true), CE(true), DF(true),
    ES(true), GO(true), MA(true), MT(true), MS(true), MG(true), PA(true),
    PB(true), PR(true), PE(true), PI(true), RJ(true), RN(true), RS(true),
    RO(true), RR(true), SC(true), SP(true), SE(true), TO(true), EX(false);

    public final boolean nacional;

    UF(boolean nacional) {
        this.nacional = nacional;
    }
}
