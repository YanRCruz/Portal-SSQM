package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.*;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MatriculaTurma {

    private SituacaoMatriculaTurma situacao;
    private ResultadoConclusaoMatricula resultado;
    private String discenteId;
    private String turmaId;
    private String subTurmaId;
    private TipoSistemaAvaliacao tipoSistemaAvaliacao;
    private Map<String, Nota> notas;

    public MatriculaTurma(SituacaoMatriculaTurma situacao, ResultadoConclusaoMatricula resultado, String discenteId, String turmaId, String subTurmaId, TipoSistemaAvaliacao tipoSistemaAvaliacao, Map<String, Nota> notas) {
        this.situacao = situacao;
        this.resultado = resultado;
        this.discenteId = discenteId;
        this.turmaId = turmaId;
        this.subTurmaId = subTurmaId;
        this.tipoSistemaAvaliacao = tipoSistemaAvaliacao;
        this.notas = notas;
    }

    public MatriculaTurma recriarMatriculaTurma(SituacaoMatriculaTurma situacao, ResultadoConclusaoMatricula resultado, String discenteId, String turmaId, String subTurmaId, TipoSistemaAvaliacao tipoSistemaAvaliacao, Map<String, Nota> notas) {
        return new MatriculaTurma(situacao, resultado, discenteId, turmaId, subTurmaId, tipoSistemaAvaliacao, notas);
    }

        public Map<String, Nota> getNotas() {
        return Map.copyOf(notas);
    }

    public Optional<String> getSubTurmaId() {
        return Optional.ofNullable(subTurmaId);
    }

    public Optional<ResultadoConclusaoMatricula> getResultado() {
        return Optional.ofNullable(resultado);
    }

    public String getTurmaId() {
        return turmaId;
    }

    public void alterarSubTurma(String novaSubTurmaId){
        this.subTurmaId = novaSubTurmaId;
    }

    public void adicionarNota(String avaliacaoId, Nota nota){
        this.notas.put(avaliacaoId, nota);
    }

    public void adicionarNota(String avaliacaoId){
        this.notas.remove(avaliacaoId);
    }

    public void confirmarMatricula(){
        this.situacao = SituacaoMatriculaTurma.EM_CURSO;
    }

    public void cancelar(){
        this.situacao = SituacaoMatriculaTurma.CANCELADA;
    }

    public void trancar(){
        this.situacao = SituacaoMatriculaTurma.TRANCADA;
    }

    public void dispensar(){
        this.situacao = SituacaoMatriculaTurma.DISPENSADA;
    }

    public void concluirMatricula(){
        this.situacao = SituacaoMatriculaTurma.CONCLUIDA;
    }

    public boolean ocupaVaga(){
        return situacao.isOcupaVaga();
    }

}
