package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.Percentual;

public class RegrasInstitucionais {

    private Percentual frequenciaMinima;
    private BigDecimal notaMaxEscala;
    private BigDecimal mediaAprovacaoDireta;
    private Conceito conceitoAprovacaoDireta;
    private BigDecimal mediaAprovacaoFinal;
    private Conceito conceitoAprovacaoFinal;
    private BigDecimal mediaMinimaFinal;
    private Conceito conceitoMinimoFinal;
    private int minutosHoraAula;
    private int quantidadeUnidades;
    private List<BlocoHorario> blocosHorario;
    private boolean permiteProvaFinalConceito;
    private ConversaoConceitoNum conversaoNota;
    private RegrasInstitucionais instancia = new RegrasInstitucionais();

    private RegrasInstitucionais() {}

    public RegrasInstitucionais getInstance(){
        return instancia;
    }

    public Optional<BlocoHorario> getBlocosHorario(String codigo) {
        for(BlocoHorario b : blocosHorario){
            if(codigo.equals(b.getCodigo())) return Optional.of(b);
        }
        return Optional.empty();
    }

    public Percentual getFrequenciaMinima(){
        return frequenciaMinima;
    }

    public BigDecimal getMediaAprovacaoDireta(){
        return mediaAprovacaoDireta;
    }

    public BigDecimal getMediaMinimaFinal(){
        return mediaMinimaFinal;
    }

    public void setFrequenciaMinima(Percentual frequenciaMinima) {
        this.frequenciaMinima = frequenciaMinima;
    }

    public void setNotaMaxEscala(BigDecimal notaMaxEscala) {
        this.notaMaxEscala = notaMaxEscala;
    }

    public void setMediaAprovacaoDireta(BigDecimal mediaAprovacaoDireta) {
        this.mediaAprovacaoDireta = mediaAprovacaoDireta;
    }

    public void setConceitoAprovacaoDireta(Conceito conceitoAprovacaoDireta) {
        this.conceitoAprovacaoDireta = conceitoAprovacaoDireta;
    }

    public void setMediaAprovacaoFinal(BigDecimal mediaAprovacaoFinal) {
        this.mediaAprovacaoFinal = mediaAprovacaoFinal;
    }

    public void setConceitoAprovacaoFinal(Conceito conceitoAprovacaoFinal) {
        this.conceitoAprovacaoFinal = conceitoAprovacaoFinal;
    }

    public void setMediaMinimaFinal(BigDecimal mediaMinimaFinal) {
        this.mediaMinimaFinal = mediaMinimaFinal;
    }

    public void setConceitoMinimoFinal(Conceito conceitoMinimoFinal) {
        this.conceitoMinimoFinal = conceitoMinimoFinal;
    }

    public void setMinutosHoraAula(int minutosHoraAula) {
        this.minutosHoraAula = minutosHoraAula;
    }

    public void setQuantidadeUnidades(int quantidadeUnidades) {
        this.quantidadeUnidades = quantidadeUnidades;
    }

    public void setBlocosHorario(List<BlocoHorario> blocosHorario) {
        this.blocosHorario = blocosHorario;
    }

    public void setPermiteProvaFinalConceito(boolean permiteProvaFinalConceito) {
        this.permiteProvaFinalConceito = permiteProvaFinalConceito;
    }

    public void setConversaoNota(ConversaoConceitoNum conversaoNota) {
        this.conversaoNota = conversaoNota;
    }
}