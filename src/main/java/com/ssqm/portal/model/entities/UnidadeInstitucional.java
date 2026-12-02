package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;


public abstract sealed class UnidadeInstitucional extends EntidadeRaiz implements Inativavel permits Campus, Departamento, Curso {

    private String nome;
    private final String codigo;
    private boolean ativo;

    protected UnidadeInstitucional(String nome) {
        this(normalizarCodigo(nome), nome, normalizarCodigo(nome), true);
    }

    protected UnidadeInstitucional(String id, String nome, String codigo, boolean ativo) {
        super(id);
        this.nome = validarNome(nome);
        this.codigo = normalizarCodigo(codigo);
        this.ativo = ativo;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public abstract EscopoGestao getTipoUnidade();

    public abstract String getCampusId();

    public UnidadeReferencia ref() {
        return new UnidadeReferencia(getTipoUnidade(), getId());
    }

    public void atualizarNome(String novoNome) {
        this.nome = validarNome(novoNome);
    }

    @Override
    public boolean isAtivo() {
        return this.ativo;
    }

    @Override
    public void ativar() {
        this.ativo = true;
    }

    @Override
    public void inativar() {
        this.ativo = false;
    }

    protected static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O codigo nao pode ser nulo.");
        }

        String codigoNormalizado = codigo.trim().toUpperCase();

        if (!codigoNormalizado.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O codigo deve ter de 2 a 10 caracteres alfanumericos.");
        }

        return codigoNormalizado;
    }

    protected static String montarIdUnidade(String campusId, String nomeClasse, String codigo) {
        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId nao pode ser vazio.");
        }

        return campusId.trim() + "_" + nomeClasse + "_" + normalizarCodigo(codigo);
    }

    protected static String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome nao pode ser vazio.");
        }

        return nome.trim();
    }
}
