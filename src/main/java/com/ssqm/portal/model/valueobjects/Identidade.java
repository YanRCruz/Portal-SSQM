package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.UF;

public record Identidade(String valor, String orgaoExpeditor, UF ufEmissao) {

    public String formatado(){

        return "FORMATAR"; ///////////////////////////////////
    }

    public boolean correspondeAoCpf(CPF cpfUsuario){
        return (valor.equals(cpfUsuario.numero()));
    }

    public boolean isNacional(){
        return false; //////////////////////////////////////////////
    }

}
