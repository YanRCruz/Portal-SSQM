package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.SemestreLetivo;

import java.time.Year;

public record PeriodoLetivo(Year ano, SemestreLetivo semestre) implements Comparable<PeriodoLetivo> {
    public String formatado(){
        return "FORMATADO";
    }
    public static PeriodoLetivo parsePeriodoLetivo(String periodo){
        return null; //////////////////////////////////////////////
    }


    @Override
    public int compareTo(PeriodoLetivo o) {
        return 0;/////////////////////////////////////////////
    }

    public PeriodoLetivo proximo(){
        return semestre.
    }

    public PeriodoLetivo proximoRegular(){
        return null;///////////////////////////////
    }
}
