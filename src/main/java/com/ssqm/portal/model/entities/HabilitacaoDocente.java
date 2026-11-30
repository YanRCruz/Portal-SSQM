package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.interfaces.Lecionavel;

import java.time.LocalDate;

public abstract class HabilitacaoDocente extends Entidade {

    private String id;
    private String numeroPortaria;
    private LocalDate dataAprovacao;
    private int nivelPreferencia;
    private LocalDate dataAtivacao;
    private LocalDate dataInativacao;

    public HabilitacaoDocente(String id) {
        super(id);
    }

    public boolean aptoALecionar(Lecionavel alvo){
        return false; // comparar com oq??
    }

    public String getNumeroPortaria() {
        return numeroPortaria;
    }

    public LocalDate getDataAprovacao() {
        return dataAprovacao;
    }

    public int getNivelPreferencia() {
        return nivelPreferencia;
    }

    public LocalDate getDataAtivacao() {
        return dataAtivacao;
    }

    public LocalDate getDataInativacao() {
        return dataInativacao;
    }

    public void atualizarPreferencia(int preferencia){
        this.nivelPreferencia = preferencia;
    }


}
