package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.*;
import com.ssqm.portal.model.interfaces.Lecionavel;

import java.time.LocalDateTime;
import java.util.List;

public class Docente extends Servidor{

    private List<HabilitacaoDocente> habilitacoes;
    private String departamentoId;
    private VinculoDocente vinculo;
    private Titulacao titulacao;

    public Docente(String id, String idUsuario, LocalDateTime dataInicioVinculo, List<HabilitacaoDocente> habilitacoes, String departamentoId, VinculoDocente vinculo, Titulacao titulacao) {
        super(id, idUsuario, dataInicioVinculo);
        this.habilitacoes = habilitacoes;
        this.departamentoId = departamentoId;
        this.vinculo = vinculo;
        this.titulacao = titulacao;
    }

    public Docente recriar(String id, String idUsuario, LocalDateTime dataInicioVinculo, List<HabilitacaoDocente> habilitacoes, String departamentoId, VinculoDocente vinculo, Titulacao titulacao) {
        Docente d = new Docente((id, idUsuario, dataInicioVinculo, habilitacoes, departamentoId, vinculo, titulacao);
        return d;
    }
    public List<HabilitacaoDocente> getHabilitacoes() {
        return habilitacoes;
    }

    public String getDepartamentoId() {
        return departamentoId;
    }

    public VinculoDocente getVinculo() {
        return vinculo;
    }

    public Titulacao getTitulacao() {
        return titulacao;
    }

    public void transferirParaDepartamento(String departamentoId){
        this.departamentoId = departamentoId;
    }

    public boolean isHabilitadoPara(Lecionavel lecionavel){
        return false;////////////////////////////////////////////////////////////////
    }

    public boolean isAptoENsinarStrictoSensu(){
        return false;/////////////////////////////////////////////////////////////////
    }

    public void adicionarHabiitacao(HabilitacaoDocente habilitacao){
        habilitacoes.add(habilitacao);
    }

    public void inativarHabilitaçao(HabilitacaoDocente habilitacao){
        habilitacoes.remove(habilitacao);
    }

    public void promoverTitulacao(Titulacao titulacao){
        this.titulacao = titulacao;
    }
}
