package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public non-sealed class Docente extends Servidor {

    private final List<HabilitacaoDocente> habilitacoes;
    private String departamentoId;
    private final VinculoDocente vinculo;
    private Titulacao titulacao;

    public Docente(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId) {
        this(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                vinculo,
                titulacao,
                departamentoId,
                new ArrayList<>(),
                PerfilAcesso.COMUM,
                false);
    }

    private Docente(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId,
            List<HabilitacaoDocente> habilitacoes,
            PerfilAcesso perfil,
            boolean restauracao) {
        super(idUsuario, perfil, dataInicioVinculo, siape, situacaoFuncional);
        if (vinculo == null || titulacao == null || habilitacoes == null
                || departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados do docente e o departamento não podem ser nulos ou vazios.");
        }
        this.vinculo = vinculo;
        this.titulacao = titulacao;
        this.departamentoId = departamentoId.trim();
        this.habilitacoes = new ArrayList<>(habilitacoes);
    }

    public static Docente recriar(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId,
            List<HabilitacaoDocente> habilitacoes,
            PerfilAcesso perfil) {
        if (idUsuario == null
                || dataInicioVinculo == null
                || siape == null
                || situacaoFuncional == null
                || vinculo == null
                || titulacao == null
                || departamentoId == null || departamentoId.trim().isEmpty()
                || habilitacoes == null
                || perfil == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Docente(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                vinculo,
                titulacao,
                departamentoId,
                habilitacoes,
                perfil,
                true);
    }

    public List<HabilitacaoDocente> getHabilitacoes() {
        return List.copyOf(habilitacoes);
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

    public void transferirParaDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        this.departamentoId = departamentoId.trim();
    }

    public boolean isHabilitadoPara(Lecionavel lecionavel) {
        if (lecionavel == null) {
            return false;
        }
        for (HabilitacaoDocente h : habilitacoes) {
            if (h.isAtivo() && h.aptoALecionar(lecionavel)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAptoEnsinarStrictoSensu() {
        return titulacao.isAptoStrictoSensu();
    }

    public void adicionarHabilitacao(HabilitacaoDocente habilitacao) {
        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação não pode ser nula.");
        }
        habilitacoes.add(habilitacao);
    }

    public void inativarHabilitacao(HabilitacaoDocente habilitacao) {
        if (habilitacao != null) {
            habilitacao.inativar();
        }
    }

    public void promoverTitulacao(Titulacao titulacao) {
        if (titulacao == null) {
            throw new IllegalArgumentException("A titulação não pode ser nula.");
        }
        if (!titulacao.isSuperiorOuIgual(this.titulacao)) {
            throw new IllegalArgumentException("A nova titulação não pode ser inferior à atual.");
        }
        this.titulacao = titulacao;
    }

    @Override
    public UnidadeReferencia getUnidadeRef() {
        return new UnidadeReferencia(EscopoGestao.DEPARTAMENTO, departamentoId);
    }
}