package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;
import java.util.List;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import com.ssqm.portal.model.valueobjects.NotaConceito;

public class CalculadoraMediaCon implements CalculadoraMedia {
    private final ConversaoConceitoNum conversao;

    public CalculadoraMediaCon(ConversaoConceitoNum conversao) {
        if (conversao == null){
            throw new IllegalArgumentException("A conversão não pode ser nula.");
        }
        this.conversao = conversao;
    }

    @Override
    public Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        validar(notas, regra);
        return calcularMediaNumerica(notas, regra, -1);
    }

    @Override
    public Nota calcularMediaUnidade(List<NotaAvaliada> notas,int unidade, RegraRecuperacao regra) {
        validar(notas, regra);
        return calcularMediaNumerica(notas, regra, unidade);
    }

    private Nota calcularMediaNumerica(List<NotaAvaliada> notas,RegraRecuperacao regra,int unidade) {

        BigDecimal soma = BigDecimal.ZERO;
        int quantidade = 0;
        BigDecimal notaRecuperacao = null;

        for (NotaAvaliada avaliada : notas) {
            if (!avaliada.isLancada()) {
                continue;
            }

            if (unidade >= 0 && !avaliada.pertenceAUnidade(unidade)) {
                continue;
            }

            if (avaliada.tipo().name().equals("REGULAR")) {
                if (!(avaliada.nota() instanceof NotaConceito)) {
                    throw new IllegalArgumentException("Todas as notas devem ser conceitos.");
                }
                BigDecimal valor = conversao.paraNumerico(((NotaConceito) avaliada.nota()).conceito());

                soma = soma.add(valor.multiply(avaliada.peso()));
                quantidade++;
                
            } else if (avaliada.tipo().name().equals("RECUPERACAO") && avaliada.nota() instanceof NotaConceito) {
                notaRecuperacao = conversao.paraNumerico(((NotaConceito) avaliada.nota()).conceito());
            }
        }

        if (quantidade == 0) {
            return new NotaConceito(conversao.paraConceito(BigDecimal.ZERO));
        }

        BigDecimal media = soma.divide(BigDecimal.valueOf(quantidade), 2, java.math.RoundingMode.HALF_UP);

        if (notaRecuperacao != null) {
            media = regra.aplicar(media, notaRecuperacao);
        }

        return new NotaConceito(conversao.paraConceito(media));
    }

    private void validar(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        if (notas == null) {
            throw new IllegalArgumentException("A lista de notas não pode ser nula.");
        }
        if (regra == null) {
            throw new IllegalArgumentException("A regra de recuperação não pode ser nula.");
        }
    }
}
