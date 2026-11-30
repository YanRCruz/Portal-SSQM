package com.ssqm.portal.model.valueobjects;

public record Telefone(String numero, boolean nacional) {
    public boolean isCelular(){
        return false;//////////////////////////////////////////////
    }

    public String formatado(){
        return "FORMATAR";///////////////////////////////////////////
    }

}
