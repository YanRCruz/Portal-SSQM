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

        for (NotaAvaliada a : notas) {
            if (!a.isLancada() || (unidade >= 0 && !a.pertenceAUnidade(unidade))) {
                continue;
            }

            if (a.tipo() == TipoAvaliacao.REGULAR) {
                if (!(a.nota() instanceof NotaConceito)) {
                    throw new IllegalArgumentException("Todas as notas devem ser conceitos.");
                }
                BigDecimal valor = conversao.paraNumerico(((NotaConceito) a.nota()).conceito());
                soma = soma.add(valor.multiply(a.peso()));
                somaPesos = somaPesos.add(a.peso());
            } else if (a.tipo() == TipoAvaliacao.RECUPERACAO && a.nota() instanceof NotaConceito) {
                recuperacao = conversao.paraNumerico(((NotaConceito) a.nota()).conceito());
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