package com.ssqm.portal.model.entities;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class Turma {

    private TipoTurma tipoTurma;
    private String turmaId;
    private String turmaPaiId;
    private String codigo;
    private PeriodoLetivo periodo;
    private List<String> docentesId;
    private int vagasDisponiveis;
    private int vagasTotais;
    private List<HorarioAula> horarios;
    private StatusTurma status;
    private RegraRecuperacao regraRecuperacao;

    public Turma(TipoTurma tipoTurma, String turmaId, String turmaPaiId, String codigo, PeriodoLetivo periodo, List<String> docentesId, int vagasDisponiveis, int vagasTotais, List<HorarioAula> horarios, StatusTurma status, RegraRecuperacao regraRecuperacao) {
        this.tipoTurma = tipoTurma;
        this.turmaId = turmaId;
        this.turmaPaiId = turmaPaiId;
        this.codigo = codigo;
        this.periodo = periodo;
        this.docentesId = docentesId;
        this.vagasDisponiveis = vagasDisponiveis;
        this.vagasTotais = vagasTotais;
        this.horarios = horarios;
        this.regraRecuperacao = regraRecuperacao;
    }

    public Turma recriar(TipoTurma tipoTurma, String turmaId, String turmaPaiId, String codigo, PeriodoLetivo periodo, List<String> docentesId, int vagasDisponiveis, int vagasTotais, List<HorarioAula> horarios, StatusTurma status, RegraRecuperacao regraRecuperacao) {
        return new Turma(tipoTurma, turmaId, turmaPaiId, codigo, periodo, docentesId, vagasDisponiveis, vagasTotais, horarios, status, regraRecuperacao);
    }

    public Turma criarPratica(TipoTurma tipoTurma,  String turmaId,String turmaPaiId, String codigo, PeriodoLetivo periodo, List<String> docentesId, int vagasDisponiveis, int vagasTotais, List<HorarioAula> horarios, StatusTurma status, RegraRecuperacao regraRecuperacao) {
        return new Turma(tipoTurma, turmaId, turmaPaiId, codigo, periodo, docentesId, vagasDisponiveis, vagasTotais, horarios, status, regraRecuperacao);
    }

    public Optional<String> getTurmaPaiId(){
        return Optional.ofNullable(this.turmaPaiId);
    }

    public Optional<RegraRecuperacao> getRegraRecuperacao(){
        return Optional.ofNullable(this.regraRecuperacao);
    }

    public void alterarVagas(int novoTotalVagas){
        this.vagasTotais = novoTotalVagas;
    }

    public void removerHorario(HorarioAula horario){
        horarios.remove(horario);
    }

    public void liberarVaga(){
        this.vagasTotais--;
    }

    public void adicionarHorario(HorarioAula horario){
        this.horarios.add(horario);
    }

    public void reservarVaga(){
        this.vagasTotais--;
    }

    public boolean temVaga(){
        return vagasDisponiveis > 0;
    }

    public void removerDocente(String docenteId){
        this.docentesId.remove(docenteId);
    }

    public void adicionarDocente(String docenteId){
        this.docentesId.add(docenteId);
    }

    public boolean isTurmaPratica(){
        return (this.tipoTurma == TipoTurma.PRATICA);
    }

    public void iniciarTurma(){
        this.status = StatusTurma.ANDAMENTO;
    }

    public void cancelarTurma(){
        this.status = StatusTurma.CANCELADA;
    }

    public void encerrarTurma(){
        this.status = StatusTurma.CONCLUIDA;
    }


}