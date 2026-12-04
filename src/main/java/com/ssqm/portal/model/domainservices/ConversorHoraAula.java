package com.ssqm.portal.model.domainservices;

import java.time.Duration;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public class ConversorHoraAula {

    public int paraHoraAula(Duration duracao, RegrasInstitucionais regras) {
        if (duracao == null || regras == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return (int) (duracao.toMinutes() / regras.getMinutosHoraAula());
    }

    public Duration paraHoraPadrao(int quantidadeAulas, RegrasInstitucionais regras) {
        if (quantidadeAulas < 0 || regras == null) {
            throw new IllegalArgumentException("Os dados não podem ser inválidos.");
        }
        return Duration.ofMinutes((long) quantidadeAulas * regras.getMinutosHoraAula());
    }
}