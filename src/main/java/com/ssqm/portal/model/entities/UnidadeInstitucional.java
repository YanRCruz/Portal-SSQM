package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public abstract sealed class UnidadeInstitucional extends EntidadeRaiz implements Inativavel
        permits Campus, Curso, Departamento, Setor {

    private String nome;
    private final String codigo;
    private boolean ativo;

    protected UnidadeInstitucional(String id, String nome, String codigo, boolean ativo) {
        super(id);
        this.nome = validarNome(nome);
        this.codigo = normalizarCodigo(codigo);
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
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
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }

    protected static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        String normalizado = codigo.trim().toUpperCase();
        if (!normalizado.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código deve ter de 2 a 10 caracteres alfanuméricos.");
        }
        return normalizado;
    }

    protected static String montarIdUnidade(String campusId, String nomeClasse, String codigo) {
        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId não pode ser vazio.");
        }
        return normalizarCodigo(campusId) + "_" + nomeClasse + "_" + normalizarCodigo(codigo);
    }

    protected static String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        return nome.trim();
    }
}