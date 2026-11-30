package com.ssqm.portal.model.valueobjects;

public record Email(String endereco) {

    public String mascarado(){
        return "MASCARAR"; ////////////////////////////////////////////////////////////////////////
    }
}
