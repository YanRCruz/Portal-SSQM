package com.ssqm.portal.model.enums;

public enum SemestreLetivo {

    SEM_1(".1", false, 10), FERIAS_INVERNO(".1F", true, 20),
    SEM_2(".2", false, 30), FERIAS_VERAO(".2F", true, 40);

    private final String codigo;
    private final boolean ferias;
    private final int ordemCronologica;

    SemestreLetivo(String codigo, boolean ferias, int ordemCronologica) {
        this.codigo = codigo;
        this.ferias = ferias;
        this.ordemCronologica = ordemCronologica;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isFerias() {
        return ferias;
    }

    public static SemestreLetivo parse(String periodo) throws IllegalArgumentException{
        for(SemestreLetivo s: SemestreLetivo.values()) {
            if (s.codigo.equals(periodo)) {
                return s;
            }
        }

        throw new IllegalArgumentException()
;    }

    public int getOrdemCronologica() {
        return ordemCronologica;
    }

    public SemestreLetivo proximo(){
        return SemestreLetivo.values()[(this.ordinal() + 1)%(SemestreLetivo.values().length)];
    }
}
