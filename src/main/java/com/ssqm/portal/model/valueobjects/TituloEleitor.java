package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;

public record TituloEleitor(String numero, LocalDate dataExpedicao) {

    public TituloEleitor {
        if (numero == null || dataExpedicao == null) {
            throw new IllegalArgumentException("Preencha o título de eleitor.");
        }
        numero = CPF.somenteDigitos(numero);
    }
    
    public boolean is12Digitos() {
        if (numero.length() != 12) {
            return false;
        }
        int codigoUF = Integer.parseInt(numero.substring(8, 10));
        return codigoUF >= 1 && codigoUF <= 28;
    }

    public String formatado() {
        if (numero.length() != 12) {
            return numero;
        }
        return numero.substring(0, 4) + " "
                + numero.substring(4, 8) + " "
                + numero.substring(8, 12);
    }

    @Override
    public String toString() {
        return "TituloEleitor[ dado oculto ]";
    }
}
