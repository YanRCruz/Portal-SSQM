package com.ssqm.portal.model.valueobjects;

public record Siape(String valor) {
    public Siape {
        if (valor == null) {
            throw new IllegalArgumentException("O SIAPE não pode ser nulo.");
        }

        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O SIAPE não pode ser vazio.");
        }

        if (!valor.trim().matches("^\\d{7}(-?\\d)?$")) {
            throw new IllegalArgumentException("SIAPE deve conter entre 7 e 8 dígitos.");
        }

        valor = valor.trim().replace("-", "");
    }

    public String formatado() {
        if (valor.length() == 8) {
            return valor.substring(0, 7) + "-" + valor.charAt(7);
        }

        return valor;
    }

    @Override
    public String toString() {
        return "SIAPE[ campo oculto]";
    }
}
