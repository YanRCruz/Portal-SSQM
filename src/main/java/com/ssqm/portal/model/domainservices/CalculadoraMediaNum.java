package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CalculadoraMediaNum implements CalculadoraMedia {

    @Override
    public Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        validarEntrada(notas, regra);
        List<NotaAvaliada> regulares = new ArrayList<NotaAvaliada>();

        for (NotaAvaliada nota : notas) {
            if (nota.isLancada() && nota.tipo() == TipoAvaliacao.REGULAR) {
                regulares.add(nota);
            }
        }

        if (regulares.isEmpty()) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        return calcularMedia(regulares);
    }

    @Override
    public Nota calcularMediaUnidade(List<NotaAvaliada> notas,int unidade,RegraRecuperacao regra){
        validarEntrada(notas, regra);

        if (unidade < 0) {
            throw new IllegalArgumentException("A unidade não pode ser negativa.");
        }

        List<NotaAvaliada> regulares = new ArrayList<NotaAvaliada>();
        NotaAvaliada recuperacao = null;

        for (NotaAvaliada nota : notas) {
            if (!nota.pertenceAUnidade(unidade)) {
                continue;
            }

            if (!nota.isLancada()) {
                continue;
            }

            if (nota.tipo().name().equals("REGULAR")) {
                regulares.add(nota);
            } else if (nota.tipo().name().equals("RECUPERACAO")) {
                recuperacao = nota;
            }
        }

        if (regulares.isEmpty()) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        BigDecimal mediaRegular = valorNumerico(calcularMedia(regulares));

        if (recuperacao != null && recuperacao.nota() instanceof NotaNumerica) {
            BigDecimal notaRecuperacao = ((NotaNumerica) recuperacao.nota()).valor();

            mediaRegular = regra.aplicar(mediaRegular, notaRecuperacao);
        }

        return new NotaNumerica(mediaRegular);
    }

    private Nota calcularMedia(List<NotaAvaliada> notas) {
        BigDecimal somaPesos = BigDecimal.ZERO;
        BigDecimal soma = BigDecimal.ZERO;

        for (NotaAvaliada nota : notas) {
            if (!(nota.nota() instanceof NotaNumerica)) {
                throw new IllegalArgumentException("Todas as notas devem ser numéricas.");
            }

            BigDecimal valor = ((NotaNumerica) nota.nota()).valor();
            BigDecimal peso = nota.peso();

            soma = soma.add(valor.multiply(peso));
            somaPesos = somaPesos.add(peso);
        }

        if (somaPesos.compareTo(BigDecimal.ZERO) == 0) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        BigDecimal media = soma.divide(somaPesos, 2, RoundingMode.HALF_UP);
        return new NotaNumerica(media);
    }

    private BigDecimal valorNumerico(Nota nota) {
        return ((NotaNumerica) nota).valor();
    }

    private void validarEntrada(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        if (notas == null) {
            throw new IllegalArgumentException("A lista de notas não pode ser nula.");
        }
        if (regra == null) {
            throw new IllegalArgumentException("A regra de recuperação não pode ser nula.");
        }
    }
}
