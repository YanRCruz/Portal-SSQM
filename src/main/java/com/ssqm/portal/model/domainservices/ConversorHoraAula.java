package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import java.time.Duration;

public class ConversorHoraAula {

    public int paraHoraAula(Duration duracao, RegrasInstitucionais regras) {
        if (duracao == null) {
            throw new IllegalArgumentException("A duração não pode ser nula.");
        }
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        long minutos = duracao.toMinutes();
        int minutosPorHoraAula = regras.getMinutosHoraAula();

        if (minutosPorHoraAula <= 0) {
            throw new IllegalArgumentException("A quantidade de minutos da hora-aula deve ser positiva.");
        }

        return (int) (minutos / minutosPorHoraAula);
    }

    public Duration paraHoraPadrao(int quantidadeAulas, RegrasInstitucionais regras) {
        if (quantidadeAulas < 0) {
            throw new IllegalArgumentException("A quantidade de aulas não pode ser negativa.");
        }
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        int minutosPorHoraAula = regras.getMinutosHoraAula();

        if (minutosPorHoraAula <= 0) {
            throw new IllegalArgumentException("A quantidade de minutos da hora-aula deve ser positiva.");
        }

        return Duration.ofMinutes((long) quantidadeAulas * minutosPorHoraAula);
    }
}
