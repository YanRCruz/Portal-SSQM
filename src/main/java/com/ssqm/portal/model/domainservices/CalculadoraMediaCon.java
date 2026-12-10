package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import com.ssqm.portal.model.valueobjects.NotaConceito;

public class CalculadoraMediaCon implements CalculadoraMedia {

    private final ConversaoConceitoNum conversao;

    public CalculadoraMediaCon(ConversaoConceitoNum conversao) {
        if (conversao == null) {
            throw new IllegalArgumentException("A conversão não pode ser nula.");
        }
        this.conversao = conversao;
    }

    @Override
    public Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        validar(notas, regra);
        return calcular(notas, regra, -1);
    }

    @Override
    public Nota calcularMediaUnidade(List<NotaAvaliada> notas, int unidade, RegraRecuperacao regra) {
        validar(notas, regra);
        if (unidade < 0) {
            throw new IllegalArgumentException("A unidade não pode ser negativa.");
        }
        return calcular(notas, regra, unidade);
    }

    private Nota calcular(List<NotaAvaliada> notas, RegraRecuperacao regra, int unidade) {
        BigDecimal soma = BigDecimal.ZERO;
        BigDecimal somaPesos = BigDecimal.ZERO;
        BigDecimal recuperacao = null;

        for (NotaAvaliada nota : notas) {
            if (!nota.isLancada() || (unidade >= 0 && !nota.pertenceAUnidade(unidade))) {
                continue;
            }

            if (nota.tipo() == TipoAvaliacao.REGULAR) {
                if (!(nota.nota() instanceof NotaConceito)) {
                    throw new IllegalArgumentException("Todas as notas devem ser conceitos.");
                }
                BigDecimal valor = conversao.paraNumerico(((NotaConceito) nota.nota()).conceito());
                soma = soma.add(valor.multiply(nota.peso()));
                somaPesos = somaPesos.add(nota.peso());
            } else if (nota.tipo() == TipoAvaliacao.RECUPERACAO && nota.nota() instanceof NotaConceito) {
                recuperacao = conversao.paraNumerico(((NotaConceito) nota.nota()).conceito());
            }
        }

        BigDecimal media = somaPesos.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : soma.divide(somaPesos, 2, RoundingMode.HALF_UP);

        if (recuperacao != null) {
            media = regra.aplicar(media, recuperacao);
        }

        return new NotaConceito(conversao.paraConceito(media));
    }

    private void validar(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        if (notas == null || regra == null) {
            throw new IllegalArgumentException("Os dados da média não podem ser nulos.");
        }
    }
}