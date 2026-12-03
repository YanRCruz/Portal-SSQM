package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.valueobjects.Endereco;

import java.util.Optional;
import java.util.UUID;

public final class Campus extends UnidadeInstitucional {

    private final String campusPaiId;
    private final TipoCampus tipo;
    private Endereco endereco;

    public Campus(
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco) {

        this(
                UUID.randomUUID().toString(),
                codigo,
                nome,
                tipo,
                campusPaiId,
                endereco,
                true
        );
    }

    private Campus(
            String id,
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco,
            boolean ativo) {

        super(id, nome, codigo, ativo);

        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do campus nao pode ser nulo.");
        }

        if (endereco == null) {
            throw new IllegalArgumentException("O endereco nao pode ser nulo.");
        }

        String pai = campusPaiId;

        if (pai != null && pai.trim().isEmpty()) {
            pai = null;
        }

        if (tipo == TipoCampus.AVANCADO && pai == null) {
            throw new IllegalArgumentException("Campus avancado deve informar o campusPaiId.");
        }

        if (tipo != TipoCampus.AVANCADO && pai != null) {
            throw new IllegalArgumentException("Somente campus avancado pode ter campusPaiId.");
        }

        this.campusPaiId = pai;
        this.tipo = tipo;
        this.endereco = endereco;
    }

    public static Campus recriar(
            String id,
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco,
            boolean ativo) {

        return new Campus(
                id,
                codigo,
                nome,
                tipo,
                campusPaiId,
                endereco,
                ativo
        );
    }

    public Optional<String> getCampusPaiId() {
        return Optional.ofNullable(campusPaiId);
    }

    public boolean isReitoria() {
        return tipo == TipoCampus.REITORIA;
    }

    public void atualizarEndereco(Endereco novoEndereco) {
        if (novoEndereco == null) {
            throw new IllegalArgumentException("O endereco nao pode ser nulo.");
        }

        this.endereco = novoEndereco;
    }

    public TipoCampus getTipo() {
        return tipo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CAMPUS;
    }

    @Override
    public String getCampusId() {
        return getId();
    }
}