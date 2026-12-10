package com.ssqm.portal.model.enums;

public enum SemestreLetivo {
    SEM_1(".1", false, 10),
    FERIAS_INVERNO(".1F", true, 20),
    SEM_2(".2", false, 30),
    FERIAS_VERAO(".2F", true, 40);

    private final String codigo;
    private final boolean ferias;
    private final int ordemCronologica;

    SemestreLetivo(String codigo, boolean ferias, int ordemCronologica) {
        this.codigo = codigo;
        this.ferias = ferias;
        this.ordemCronologica = ordemCronologica;
    }

    public String getCodigo() { return codigo; }
    public boolean isFerias() { return ferias; }
    public int getOrdemCronologica() { return ordemCronologica; }

    public static SemestreLetivo parse(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do semestre não pode ser vazio.");
        }
        String valor = codigo.trim().toUpperCase();
        if (!valor.startsWith(".")) {
            valor = "." + valor;
        }
        for (SemestreLetivo semestre : values()) {
            if (semestre.codigo.equals(valor)) {
                return semestre;
            }
        }
        throw new IllegalArgumentException("Código de semestre inválido: " + codigo);
    }

    public SemestreLetivo proximoRegular() {
        switch (this) {
            case SEM_1:
            case FERIAS_INVERNO:
                return SEM_2;
            case SEM_2:
            case FERIAS_VERAO:
                return SEM_1;
            default:
                throw new IllegalStateException("Semestre letivo inválido.");
        }
    }

    public SemestreLetivo proximo() {
        return values()[(ordinal() + 1) % values().length];
    }
}
