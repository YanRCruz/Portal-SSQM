package com.ssqm.portal.model.entities;

import java.util.Optional;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.valueobjects.Endereco;

public final class Campus extends UnidadeInstitucional {

    private final String campusPaiId;
    private final TipoCampus tipo;
    private Endereco endereco;

    public Campus(String codigo, String nome, TipoCampus tipo, String campusPaiId, Endereco endereco) {
        super(normalizarCodigo(codigo), nome, codigo, true);
        validarTipo(tipo);
        validarEndereco(endereco);
        String pai = normalizarPai(campusPaiId);
        validarRelacaoPai(tipo, pai);
        this.tipo = tipo;
        this.campusPaiId = pai;
        this.endereco = endereco;
    }

    private Campus(
            String id,
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco,
            boolean ativo,
            boolean restauracao) {
        super(id, nome, codigo, ativo);
        if (tipo == null || endereco == null || (campusPaiId != null && campusPaiId.isBlank())) {
            throw new IllegalArgumentException("Os dados do campus não podem ser nulos.");
        }
        this.tipo = tipo;
        this.campusPaiId = campusPaiId;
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
        if (id == null || codigo == null || nome == null || tipo == null || endereco == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do campus não podem ser nulos.");
        }
        return new Campus(id, codigo, nome, tipo, campusPaiId, endereco, ativo, true);
    }

    public Optional<String> getCampusPaiId() {
        return Optional.ofNullable(campusPaiId);
    }

    public boolean isReitoria() {
        return tipo == TipoCampus.REITORIA;
    }

    public void atualizarEndereco(Endereco novoEndereco) {
        if (novoEndereco == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
        endereco = novoEndereco;
    }

    public TipoCampus getTipo() {
        return tipo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CAMPUS;
    }

    public String getCampusId() {
        return getId();
    }

    private static void validarTipo(TipoCampus tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do campus não pode ser nulo.");
        }
    }

    private static void validarEndereco(Endereco endereco) {
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
    }

    private static String normalizarPai(String pai) {
        return pai == null || pai.trim().isEmpty() ? null : pai.trim();
    }

    private static void validarRelacaoPai(TipoCampus tipo, String pai) {
        if (tipo == TipoCampus.AVANCADO && pai == null) {
            throw new IllegalArgumentException("Campus avançado deve informar o campusPaiId.");
        }
        if (tipo != TipoCampus.AVANCADO && pai != null) {
            throw new IllegalArgumentException("Somente campus avançado pode ter campusPaiId.");
        }
    }
}