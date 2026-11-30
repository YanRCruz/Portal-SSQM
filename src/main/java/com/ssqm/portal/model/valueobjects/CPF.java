package com.ssqm.portal.model.valueobjects;

public record CPF(String numero) {

    public String formatado(){
        return "FORMATAR"; //////////////////////////////////////////////////////
    }

    public String mascarado(){
        return "MASCARAR"; ////////////////////////////////////////////////////////////////////////
    }
}
