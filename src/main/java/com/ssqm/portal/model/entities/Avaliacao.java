package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.UUID;

import com.ssqm.portal.model.enums.TipoAvaliacao;

public class Avaliacao {

    private final String id;
    private String nome;
    private BigDecimal peso;
    private final TipoAvaliacao tipo;
    private final int unidade;

    public Avaliacao(String nome, TipoAvaliacao tipo, int unidade) {
        validarNome(nome);
        validarTipo(tipo);
        validarUnidade(tipo, unidade);

        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.peso = BigDecimal.ONE;
        this.tipo = tipo;
        this.unidade = unidade;
    }

    private Avaliacao(String id, String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade){

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O id não pode ser vazio.");
        }
        validarNome(nome);
        validarPeso(peso);
        validarTipo(tipo);
        validarUnidade(tipo, unidade);

        this.id = id;
        this.nome = nome;
        this.peso = peso;
        this.tipo = tipo;
        this.unidade = unidade;
    }

    public static Avaliacao recriar(String id, String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade) {
        return new Avaliacao(id, nome, peso, tipo, unidade);
    }

    public void alterarNome(String novoNome) {
        validarNome(novoNome);
        this.nome = novoNome;
    }

    public void alterarPeso(BigDecimal novoPeso) {
        validarPeso(novoPeso);
        this.peso = novoPeso;
    }

    public String getId() {
        return id;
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
            throw new IllegalArgumentException("O tipo da avaliação não pode ser nulo.");
        }
    }

    private static void validarUnidade(TipoAvaliacao tipo, int unidade) {
        if (tipo == TipoAvaliacao.PROVA_FINAL && unidade != 0) {
            throw new IllegalArgumentException("A prova final deve pertencer à unidade 0.");
        }

        if (tipo != TipoAvaliacao.PROVA_FINAL && unidade < 1) {
            throw new IllegalArgumentException("Avaliações regulares ou de recuperação devem pertencer "+ "a uma unidade maior ou igual a 1.");
        }
    }
}
