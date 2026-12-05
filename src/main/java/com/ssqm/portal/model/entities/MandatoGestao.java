package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public class MandatoGestao extends EntidadeRaiz {

    private final String servidorId;
    private final FuncaoGestao funcao;
    private final UnidadeReferencia unidade;
    private final String portariaNomeacao;
    private final LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalDate dataEncerramento;

    public MandatoGestao(
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {
        this(
                UUID.randomUUID().toString(),
                servidorId,
                unidade,
                funcao,
                portariaNomeacao,
                dataInicio,
                dataFim,
                dataEncerramento,
                false);
    }

    private MandatoGestao(
            String id,
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento,
            boolean restauracao) {
        super(id);
        if (servidorId == null
                || unidade == null
                || funcao == null
                || portariaNomeacao == null
                || dataInicio == null
                || dataFim == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do mandato não podem ser nulos.");
        }
        this.servidorId = servidorId.trim();
        this.unidade = unidade;
        this.funcao = funcao;
        this.portariaNomeacao = portariaNomeacao.trim();
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        validarDatas(dataInicio, dataFim, dataEncerramento);
        this.dataEncerramento = dataEncerramento;
    }

    public static MandatoGestao recriar(
            String id,
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {
        if (id == null
                || servidorId == null
                || unidade == null
                || funcao == null
                || portariaNomeacao == null
                || dataInicio == null
                || dataFim == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new MandatoGestao(
                id,
                servidorId,
                unidade,
                funcao,
                portariaNomeacao,
                dataInicio,
                dataFim,
                dataEncerramento,
                true);
    }

    public boolean isVigente(LocalDate dataConsulta) {
        if (dataConsulta == null) {
            throw new IllegalArgumentException("A data de consulta não pode ser nula.");
        }
        return !dataConsulta.isBefore(dataInicio) && !dataConsulta.isAfter(dataFim) && dataEncerramento == null;
    }

    public Optional<LocalDate> getDataEncerramento() {
        return Optional.ofNullable(dataEncerramento);
    }

    public String getServidorId() {
        return servidorId;
    }

    public FuncaoGestao getFuncao() {
        return funcao;
    }

    public UnidadeReferencia getUnidade() {
        return unidade;
    }

    public String getPortariaNomeacao() {
        return portariaNomeacao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void prorrogar(LocalDate novaDataFim) {
        if (novaDataFim == null || novaDataFim.isBefore(dataFim)) {
            throw new IllegalArgumentException("A nova data fim deve ser posterior à atual.");
        }
        dataFim = novaDataFim;
    }

    public void encerrar(LocalDate dataEncerramento) {
        if (dataEncerramento == null || dataEncerramento.isBefore(dataInicio) || dataEncerramento.isAfter(dataFim)) {
            throw new IllegalArgumentException("A data de encerramento deve estar no período do mandato.");
        }
        this.dataEncerramento = dataEncerramento;
    }

    private static void validarDatas(LocalDate inicio, LocalDate fim, LocalDate encerramento) {
        if (fim.isBefore(inicio)) {
            throw new IllegalArgumentException("A data fim não pode ser anterior à inicial.");
        }
        if (encerramento != null && (encerramento.isBefore(inicio) || encerramento.isAfter(fim))) {
            throw new IllegalArgumentException("A data de encerramento deve estar no período do mandato.");
        }
    }
}