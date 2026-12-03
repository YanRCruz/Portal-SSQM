package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.valueobjects.AproveitamentoCH;
import com.ssqm.portal.model.valueobjects.Ingresso;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Discente extends PapelInstitucional{

    private PeriodoLetivo periodoSaida;
    private String matrizCurricularId;
    private SituacaoDiscente situacao;
    private Ingresso ingresso;
    private RegistroConclusao conclusao;
    private List<AproveitamentoCH> atividadesExtras = new ArrayList<>();

    public Discente(String id, String idUsuario, LocalDateTime dataInicioVinculo, PeriodoLetivo periodoSaida, String matrizCurricularId, SituacaoDiscente situacao, Ingresso ingresso, RegistroConclusao conclusao, List<AproveitamentoCH> atividadesExtras) {
        super(id, idUsuario, dataInicioVinculo);
        this.periodoSaida = periodoSaida;
        this.matrizCurricularId = matrizCurricularId;
        this.situacao = situacao;
        this.ingresso = ingresso;
        this.conclusao = conclusao;
        this.atividadesExtras = atividadesExtras;
    }

    public static Discente recriar(String id, String idUsuario, LocalDateTime dataInicioVinculo, PeriodoLetivo periodosaida, String matrizCurricularId, SituacaoDiscente situacao, Ingresso ingresso, RegistroConclusao conclusao, List<AproveitamentoCH> atividadesExtras){
        return new Discente(id, idUsuario, dataInicioVinculo, periodosaida, matrizCurricularId, situacao, ingresso, conclusao, atividadesExtras);
    }

    public PeriodoLetivo getPeriodosaida() {
        return periodoSaida;
    }

    public String getMatrizCurricularId() {
        return matrizCurricularId;
    }

    public SituacaoDiscente getSituacaoDiscente() {
        return situacao;
    }

    public Ingresso getIngresso() {
        return ingresso;
    }

    public RegistroConclusao getConclusao() {
        return conclusao;
    }

    public List<AproveitamentoCH> getAtividadesExtras() {
        return List.copyOf(atividadesExtras);
    }

    public void trancar(){
        this.situacao = SituacaoDiscente.TRANCADO;
    }

    public void jubilar(PeriodoLetivo periodo){
        this.periodoSaida= periodo;
    }

    public void desligar(PeriodoLetivo periodo){
        this.situacao = SituacaoDiscente.DESLIGADO;
        this.periodoSaida = periodo;
    }

    public void reativarVinculo() throws IllegalArgumentException{
        if (situacao == SituacaoDiscente.TRANCADO){
            this.situacao = SituacaoDiscente.MATRICULADO;
        } else {
            throw new IllegalArgumentException("ALUNO NAO PÔDE SER REATIVADO");
        }
    }

    public void adicionarApriveitamento(AproveitamentoCH ch){
        atividadesExtras.add(ch);
    }

    public void removerApriveitamento(AproveitamentoCH ch){
        atividadesExtras.remove(ch);
    }
}
