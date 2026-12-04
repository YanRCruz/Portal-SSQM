package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.UUID;

import com.ssqm.portal.model.enums.TipoAvaliacao;

public class Avaliacao extends Entidade {

    private String nome;
    private BigDecimal peso;
    private final TipoAvaliacao tipo;
    private final int unidade;

    public Avaliacao(String nome, TipoAvaliacao tipo, int unidade) {
        this(UUID.randomUUID().toString(), nome, BigDecimal.ONE, tipo, unidade, false);
    }

    Avaliacao(String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade) {
        this(UUID.randomUUID().toString(), nome, peso, tipo, unidade, false);
    }

    private Avaliacao(
            String id,
            String nome,
            BigDecimal peso,
            TipoAvaliacao tipo,
            int unidade,
            boolean restauracao) {
        super(id);
        validarNome(nome);
        validarPeso(peso);
        validarTipo(tipo);
        validarUnidade(tipo, unidade);
        this.nome = nome.trim();
        this.peso = peso;
        this.tipo = tipo;
        this.unidade = unidade;
    }

    public static Avaliacao recriar(
            String id, String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade) {
        return new Avaliacao(id, nome, peso, tipo, unidade, true);
    }

    void alterarNome(String novoNome) {
        validarNome(novoNome);
        nome = novoNome.trim();
    }

    void alterarPeso(BigDecimal novoPeso) {
        validarPeso(novoPeso);
        peso = novoPeso;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public TipoAvaliacao getTipo() {
        return tipo;
    }

    public int getUnidade() {
        return unidade;
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
    }

    private static void validarPeso(BigDecimal peso) {
        if (peso == null || peso.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
    }

    private static void validarTipo(TipoAvaliacao tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo não pode ser nulo.");
        }
    }

    private static void validarUnidade(TipoAvaliacao tipo, int unidade) {
        if (tipo == TipoAvaliacao.PROVA_FINAL && unidade != 0) {
            throw new IllegalArgumentException("A prova final deve pertencer à unidade 0.");
        }
        if (tipo != TipoAvaliacao.PROVA_FINAL && unidade < 1) {
            throw new IllegalArgumentException("A avaliação deve pertencer a uma unidade maior ou igual a 1.");
        }
    }
}