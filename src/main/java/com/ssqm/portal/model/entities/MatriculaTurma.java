package com.ssqm.portal.model.entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class MatriculaTurma extends EntidadeRaiz {

    private SituacaoMatriculaTurma situacao;
    private ResultadoConclusaoMatricula resultado;
    private final String discenteId;
    private final String turmaId;
    private String subTurmaId;
    private final TipoSistemaAvaliacao tipoSistemaAvaliacao;
    private final Map<String, Nota> notas;

    public MatriculaTurma(String discenteId, String turmaId, TipoSistemaAvaliacao tipoSistemaAvaliacao) {
        this(
                UUID.randomUUID().toString(),
                SituacaoMatriculaTurma.RESERVADA,
                null,
                discenteId,
                turmaId,
                null,
                tipoSistemaAvaliacao,
                new HashMap<>(),
                false);
    }

    private MatriculaTurma(
            String id,
            SituacaoMatriculaTurma situacao,
            ResultadoConclusaoMatricula resultado,
            String discenteId,
            String turmaId,
            String subTurmaId,
            TipoSistemaAvaliacao tipoSistemaAvaliacao,
            Map<String, Nota> notas,
            boolean restauracao) {
        super(id);
        if (situacao == null || discenteId == null || turmaId == null || tipoSistemaAvaliacao == null || notas == null) {
            throw new IllegalArgumentException("Os dados da matrícula não podem ser nulos.");
        }
        this.situacao = situacao;
        this.resultado = resultado;
        this.discenteId = discenteId.trim();
        this.turmaId = turmaId.trim();
        this.subTurmaId = subTurmaId == null || subTurmaId.trim().isEmpty() ? null : subTurmaId.trim();
        this.tipoSistemaAvaliacao = tipoSistemaAvaliacao;
        this.notas = new HashMap<>(notas);
    }

    public static MatriculaTurma recriar(
            String id,
            SituacaoMatriculaTurma situacao,
            Map<String, Nota> notas,
            ResultadoConclusaoMatricula resultado,
            String discenteId,
            String turmaId,
            String subTurmaId,
            TipoSistemaAvaliacao tipoSistemaAvaliacao) {
        return new MatriculaTurma(id, situacao, resultado, discenteId, turmaId, subTurmaId, tipoSistemaAvaliacao, notas, true);
    }

    public SituacaoMatriculaTurma getSituacao() {
        return situacao;
    }

    public Map<String, Nota> getNotas() {
        return Map.copyOf(notas);
    }

    public Optional<ResultadoConclusaoMatricula> getResultado() {
        return Optional.ofNullable(resultado);
    }

    public Optional<String> getSubTurmaId() {
        return Optional.ofNullable(subTurmaId);
    }

    public String getDiscenteId() {
        return discenteId;
    }

    public String getTurmaId() {
        return turmaId;
    }

    public TipoSistemaAvaliacao getTipoSistemaAvaliacao() {
        return tipoSistemaAvaliacao;
    }

    public void alterarSubTurma(String novaSubTurmaId) {
        subTurmaId = novaSubTurmaId == null || novaSubTurmaId.trim().isEmpty() ? null : novaSubTurmaId.trim();
    }

    public void adicionarNota(String avaliacaoId, Nota nota) {
        if (avaliacaoId == null || nota == null) {
            throw new IllegalArgumentException("A avaliação e a nota não podem ser nulas.");
        }
        if (!tipoSistemaAvaliacao.compativelCom(nota)) {
            throw new IllegalArgumentException("A nota não é compatível com o sistema de avaliação.");
        }
        notas.put(avaliacaoId, nota);
    }

    public void removerNota(String avaliacaoId) {
        notas.remove(avaliacaoId);
    }

    public void confirmarMatricula() {
        situacao = SituacaoMatriculaTurma.EM_CURSO;
    }

    public void trancar() {
        situacao = SituacaoMatriculaTurma.TRANCADA;
    }

    public void cancelar() {
        situacao = SituacaoMatriculaTurma.CANCELADA;
    }

    public void dispensar() {
        situacao = SituacaoMatriculaTurma.DISPENSADA;
    }

    public void concluirMatricula(ResultadoConclusaoMatricula resultado) {
        if (resultado == null) {
            throw new IllegalArgumentException("O resultado não pode ser nulo.");
        }
        this.resultado = resultado;
        situacao = SituacaoMatriculaTurma.CONCLUIDA;
    }

    public boolean ocupaVaga() {
        return situacao.isOcupaVaga();
    }
}