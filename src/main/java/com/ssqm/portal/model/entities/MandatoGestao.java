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

    public MandatoGestao(String servidorId, UnidadeReferencia unidade, FuncaoGestao funcao, String portaria, LocalDate dataInicio, LocalDate dataFim, LocalDate dataEncerramento) {
        this(UUID.randomUUID().toString(), servidorId, unidade, funcao, portaria,
                dataInicio, dataFim, dataEncerramento);
    }

    private MandatoGestao(String id, String servidorId, UnidadeReferencia unidade, FuncaoGestao funcao, String portaria, LocalDate dataInicio, LocalDate dataFim, LocalDate dataEncerramento) {
        super(id);

        if (servidorId == null || servidorId.trim().isEmpty() || unidade == null || funcao == null || portaria == null || portaria.trim().isEmpty() || dataInicio == null || dataFim == null) {
            throw new IllegalArgumentException("Os dados obrigatorios do mandato nao podem ser vazios.");
        }

        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data fim nao pode ser anterior a data inicial.");
        }

        if (dataEncerramento != null && (dataEncerramento.isBefore(dataInicio) || dataEncerramento.isAfter(dataFim))) {
            throw new IllegalArgumentException("A data de encerramento deve estar dentro do periodo do mandato.");
        }

        this.servidorId = servidorId.trim();
        this.unidade = unidade;
        this.funcao = funcao;
        this.portariaNomeacao = portaria.trim();
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.dataEncerramento = dataEncerramento;
    }

    public static MandatoGestao recriar(String id, String servidorId, UnidadeReferencia unidade,
                                        FuncaoGestao funcao, String portaria,
                                        LocalDate dataInicio, LocalDate dataFim,
                                        LocalDate dataEncerramento) {
        return new MandatoGestao(id, servidorId, unidade, funcao, portaria,
                dataInicio, dataFim, dataEncerramento);
    }

    public boolean isVigente(LocalDate dataConsulta) {
        if (dataConsulta == null || dataConsulta.isBefore(this.dataInicio) || dataConsulta.isAfter(this.dataFim)) {
            return false;
        }

        return this.dataEncerramento == null || !dataConsulta.isAfter(this.dataEncerramento);
    }

    public Optional<LocalDate> getDataEncerramento() {
        return Optional.ofNullable(this.dataEncerramento);
    }

    public void prorrogar(LocalDate novaData) {
        if (this.dataEncerramento != null) {
            throw new IllegalStateException("Um mandato encerrado nao pode ser prorrogado.");
        }

        if (novaData == null || !novaData.isAfter(this.dataFim)) {
            throw new IllegalArgumentException("A nova data deve ser posterior a data fim atual.");
        }

        this.dataFim = novaData;
    }

    public void encerrar(LocalDate dataEncerramento) {
        if (this.dataEncerramento != null) {
            throw new IllegalStateException("O mandato ja foi encerrado.");
        }

        if (dataEncerramento == null || dataEncerramento.isBefore(this.dataInicio) || dataEncerramento.isAfter(this.dataFim)) {
            throw new IllegalArgumentException("A data de encerramento deve estar dentro do periodo do mandato.");
        }

        this.dataEncerramento = dataEncerramento;
    }

    public String getServidorId() {
        return this.servidorId;
    }

    public FuncaoGestao getFuncao() {
        return this.funcao;
    }

    public UnidadeReferencia getUnidade() {
        return this.unidade;
    }

    public String getPortariaNomeacao() {
        return this.portariaNomeacao;
    }

    public LocalDate getDataInicio() {
        return this.dataInicio;
    }

    public LocalDate getDataFim() {
        return this.dataFim;
    }
}
