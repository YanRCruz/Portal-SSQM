package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.Set;

import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.Percentual;

public final class RegrasInstitucionais extends EntidadeRaiz {

    private final Percentual frequenciaMinima;
    private final BigDecimal notaMaxEscala;
    private final BigDecimal mediaAprovacaoDireta;
    private final Conceito conceitoAprovacaoDireta;
    private final BigDecimal mediaAprovacaoFinal;
    private final Conceito conceitoAprovacaoFinal;
    private final BigDecimal mediaMinimaFinal;
    private final Conceito conceitoMinimoFinal;
    private final int minutosHoraAula;
    private final int quantidadeUnidades;
    private final Set<BlocoHorario> blocosHorario;
    private final boolean permiteProvaFinalConceito;
    private final ConversaoConceitoNum conversaoNota;
    private static RegrasInstitucionais instancia;

    private RegrasInstitucionais(
            String id,
            Percentual frequenciaMinima,
            BigDecimal notaMaxEscala,
            BigDecimal mediaAprovacaoDireta,
            Conceito conceitoAprovacaoDireta,
            BigDecimal mediaAprovacaoFinal,
            Conceito conceitoAprovacaoFinal,
            BigDecimal mediaMinimaFinal,
            Conceito conceitoMinimoFinal,
            int minutosHoraAula,
            int quantidadeUnidades,
            Set<BlocoHorario> blocosHorario,
            boolean permiteProvaFinalConceito,
            ConversaoConceitoNum conversaoNota,
            boolean restauracao) {
        super(id);
        if (frequenciaMinima == null
                || notaMaxEscala == null
                || mediaAprovacaoDireta == null
                || conceitoAprovacaoDireta == null
                || mediaAprovacaoFinal == null
                || conceitoAprovacaoFinal == null
                || mediaMinimaFinal == null
                || conceitoMinimoFinal == null
                || blocosHorario == null
                || conversaoNota == null) {
            throw new IllegalArgumentException("As regras não podem conter dados obrigatórios nulos.");
        }
        this.frequenciaMinima = frequenciaMinima;
        this.notaMaxEscala = notaMaxEscala;
        this.mediaAprovacaoDireta = mediaAprovacaoDireta;
        this.conceitoAprovacaoDireta = conceitoAprovacaoDireta;
        this.mediaAprovacaoFinal = mediaAprovacaoFinal;
        this.conceitoAprovacaoFinal = conceitoAprovacaoFinal;
        this.mediaMinimaFinal = mediaMinimaFinal;
        this.conceitoMinimoFinal = conceitoMinimoFinal;
        this.minutosHoraAula = minutosHoraAula;
        this.quantidadeUnidades = quantidadeUnidades;
        this.blocosHorario = Set.copyOf(blocosHorario);
        this.permiteProvaFinalConceito = permiteProvaFinalConceito;
        this.conversaoNota = conversaoNota;
    }

    public static RegrasInstitucionais recriar(
            String id,
            Percentual frequenciaMinima,
            BigDecimal notaMaxEscala,
            BigDecimal mediaAprovacaoDireta,
            Conceito conceitoAprovacaoDireta,
            BigDecimal mediaAprovacaoFinal,
            Conceito conceitoAprovacaoFinal,
            BigDecimal mediaMinimaFinal,
            Conceito conceitoMinimoFinal,
            int minutosHoraAula,
            int quantidadeUnidades,
            Set<BlocoHorario> blocosHorario,
            boolean permiteProvaFinalConceito,
            ConversaoConceitoNum conversaoNota) {
        if (id == null
                || frequenciaMinima == null
                || notaMaxEscala == null
                || mediaAprovacaoDireta == null
                || conceitoAprovacaoDireta == null
                || mediaAprovacaoFinal == null
                || conceitoAprovacaoFinal == null
                || mediaMinimaFinal == null
                || conceitoMinimoFinal == null
                || blocosHorario == null
                || conversaoNota == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        instancia = new RegrasInstitucionais(
                id,
                frequenciaMinima,
                notaMaxEscala,
                mediaAprovacaoDireta,
                conceitoAprovacaoDireta,
                mediaAprovacaoFinal,
                conceitoAprovacaoFinal,
                mediaMinimaFinal,
                conceitoMinimoFinal,
                minutosHoraAula,
                quantidadeUnidades,
                blocosHorario,
                permiteProvaFinalConceito,
                conversaoNota,
                true);
        return instancia;
    }

    public static RegrasInstitucionais getInstance() {
        if (instancia == null) {
            throw new IllegalStateException("As regras institucionais ainda não foram recriadas.");
        }
        return instancia;
    }

    public BlocoHorario getBloco(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        for (BlocoHorario b : blocosHorario) {
            if (codigo.equals(b.getCodigo())) {
                return b;
            }
        }
        throw new IllegalArgumentException("Bloco horário não encontrado: " + codigo);
    }

    public Percentual getFrequenciaMinima() {
        return frequenciaMinima;
    }

    public BigDecimal getNotaMaxEscala() {
        return notaMaxEscala;
    }

    public BigDecimal getMediaAprovacaoDireta() {
        return mediaAprovacaoDireta;
    }

    public Conceito getConceitoAprovacaoDireta() {
        return conceitoAprovacaoDireta;
    }

    public BigDecimal getMediaAprovacaoFinal() {
        return mediaAprovacaoFinal;
    }

    public Conceito getConceitoAprovacaoFinal() {
        return conceitoAprovacaoFinal;
    }

    public BigDecimal getMediaMinimaFinal() {
        return mediaMinimaFinal;
    }

    public Conceito getConceitoMinimoFinal() {
        return conceitoMinimoFinal;
    }

    public int getMinutosHoraAula() {
        return minutosHoraAula;
    }

    public int getQuantidadeUnidades() {
        return quantidadeUnidades;
    }

    public Set<BlocoHorario> getBlocosHorario() {
        return Set.copyOf(blocosHorario);
    }

    public boolean isPermiteProvaFinalConceito() {
        return permiteProvaFinalConceito;
    }

    public ConversaoConceitoNum getConversaoNota() {
        return conversaoNota;
    }
}