package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.valueobjects.AproveitamentoCH;
import com.ssqm.portal.model.valueobjects.Ingresso;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.RegistroConclusao;

public final class Discente extends PapelInstitucional {

    private PeriodoLetivo periodoSaida;
    private final List<AproveitamentoCH> atividadesExtras;
    private final String matrizCurricularId;
    private SituacaoDiscente situacao;
    private final Ingresso ingresso;
    private RegistroConclusao conclusao;

    public Discente(
            String numMatricula,
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Ingresso ingresso,
            String matrizCurricularId) {
        this(
                numMatricula,
                idUsuario,
                PerfilAcesso.COMUM,
                dataInicioVinculo,
                ingresso,
                matrizCurricularId,
                null,
                new ArrayList<>(),
                SituacaoDiscente.MATRICULADO,
                null,
                false);
    }

    private Discente(
            String id,
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            Ingresso ingresso,
            String matrizCurricularId,
            PeriodoLetivo periodoSaida,
            List<AproveitamentoCH> atividadesExtras,
            SituacaoDiscente situacao,
            RegistroConclusao conclusao,
            boolean restauracao) {
        super(id, idUsuario, perfil, dataInicioVinculo);
        if (ingresso == null
                || matrizCurricularId == null
                || matrizCurricularId.trim().isEmpty()
                || atividadesExtras == null
                || situacao == null) {
            throw new IllegalArgumentException("Os dados do discente não podem ser nulos.");
        }
        this.ingresso = ingresso;
        this.matrizCurricularId = matrizCurricularId.trim();
        this.periodoSaida = periodoSaida;
        this.atividadesExtras = new ArrayList<>(atividadesExtras);
        this.situacao = situacao;
        this.conclusao = conclusao;
    }

    public static Discente recriar(
            String id,
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            PeriodoLetivo periodoSaida,
            List<AproveitamentoCH> atividadesExtras,
            SituacaoDiscente situacao,
            RegistroConclusao conclusao,
            Ingresso ingresso,
            String matrizCurricularId) {
        if (id == null
                || idUsuario == null
                || perfil == null
                || dataInicioVinculo == null
                || atividadesExtras == null
                || situacao == null
                || ingresso == null
                || matrizCurricularId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Discente(
                id,
                idUsuario,
                perfil,
                dataInicioVinculo,
                ingresso,
                matrizCurricularId,
                periodoSaida,
                atividadesExtras,
                situacao,
                conclusao,
                true);
    }

    public String getNumMatricula() {
        return getId();
    }

    public Optional<PeriodoLetivo> getPeriodoSaida() {
        return Optional.ofNullable(periodoSaida);
    }

    public Optional<RegistroConclusao> getConclusao() {
        return Optional.ofNullable(conclusao);
    }

    public List<AproveitamentoCH> getAtividadesExtras() {
        return List.copyOf(atividadesExtras);
    }

    public String getMatrizCurricularId() {
        return matrizCurricularId;
    }

    public SituacaoDiscente getSituacao() {
        return situacao;
    }

    public Ingresso getIngresso() {
        return ingresso;
    }

    public void registrarConclusao(RegistroConclusao dados, PeriodoLetivo periodo) {
        if (dados == null || periodo == null) {
            throw new IllegalArgumentException("Os dados de conclusão não podem ser nulos.");
        }
        conclusao = dados;
        periodoSaida = periodo;
        situacao = SituacaoDiscente.CONCLUIDO;
    }

    public void trancarMatricula() {
        situacao = SituacaoDiscente.TRANCADO;
    }

    public void desligar(PeriodoLetivo periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("O período não pode ser nulo.");
        }
        situacao = SituacaoDiscente.DESLIGADO;
        periodoSaida = periodo;
    }

    public void jubilar(PeriodoLetivo periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("O período não pode ser nulo.");
        }
        situacao = SituacaoDiscente.JUBILADO;
        periodoSaida = periodo;
    }

    public void reativarVinculo() {
        if (situacao != SituacaoDiscente.TRANCADO) {
            throw new IllegalArgumentException("Somente um discente trancado pode ser reativado.");
        }
        situacao = SituacaoDiscente.MATRICULADO;
    }

    public void adicionarAproveitamento(AproveitamentoCH ch) {
        if (ch == null) {
            throw new IllegalArgumentException("O aproveitamento não pode ser nulo.");
        }
        atividadesExtras.add(ch);
    }

    public void removerAproveitamento(AproveitamentoCH ch) {
        atividadesExtras.remove(ch);
    }

    @Override
    public boolean isAtivo() {
        return situacao.isVinculoAtivo();
    }
}