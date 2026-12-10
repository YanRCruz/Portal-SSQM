package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;

public class DiarioAvaliacoes extends EntidadeRaiz {

    private final List<Avaliacao> avaliacoes;
    private final TipoSistemaAvaliacao sistemaAvaliacao;

    public DiarioAvaliacoes(String id, List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao) {
        super(id);
        Objects.requireNonNull(avaliacoes, "As avaliações não podem ser nulas.");
        Objects.requireNonNull(sistemaAvaliacao, "O sistema de avaliação não pode ser nulo.");
        this.avaliacoes = new ArrayList<>(avaliacoes);
        this.sistemaAvaliacao = sistemaAvaliacao;
    }

    public static DiarioAvaliacoes recriar(String id, List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao) {
        return new DiarioAvaliacoes(id, avaliacoes, sistemaAvaliacao);
    }

    public void adicionarAvaliacaoRegular(String nome, BigDecimal peso, int unidade) {
        Avaliacao a = new Avaliacao(nome, TipoAvaliacao.REGULAR, unidade);
        if (peso != null && peso.compareTo(BigDecimal.ONE) != 0) {
            a.alterarPeso(peso);
        } else if (peso == null) {
            throw new IllegalArgumentException("O peso não pode ser nulo.");
        }
        avaliacoes.add(a);
    }

    public void removerAvaliacao(String avaliacaoId) {
        for (int i = 0; i < avaliacoes.size(); i++) {
            if (avaliacoes.get(i).getId().equals(avaliacaoId)) {
                avaliacoes.remove(i);
                return;
            }
        }
    }

    public List<Avaliacao> getAvaliacoesUnidade(int unidade) {
        List<Avaliacao> resultado = new ArrayList<>();
        for (Avaliacao a : avaliacoes) {
            if (a.getUnidade() == unidade) {
                resultado.add(a);
            }
        }
        return List.copyOf(resultado);
    }

    public List<Avaliacao> getAvaliacoes() {
        return List.copyOf(avaliacoes);
    }

    public boolean possuiAvaliacoesRegularesUnidade(int unidade) {
        for (Avaliacao a : avaliacoes) {
            if (a.getTipo() == TipoAvaliacao.REGULAR && a.getUnidade() == unidade) {
                return true;
            }
        }
        return false;
    }

    public void atualizarPesoAvaliacao(String avaliacaoId, BigDecimal novoPeso) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                a.alterarPeso(novoPeso);
                return;
            }
        }
    }

    public void atualizarNomeAvaliacao(String avaliacaoId, String novoNome) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                a.alterarNome(novoNome);
                return;
            }
        }
    }

    public List<NotaAvaliada> gerarNotasAvaliadas(Map<String, Nota> notasPorAvaliacaoId) {
        Objects.requireNonNull(notasPorAvaliacaoId, "O mapa de notas não pode ser nulo.");
        List<NotaAvaliada> resultado = new ArrayList<>();
        for (Avaliacao a : avaliacoes) {
            resultado.add(new NotaAvaliada(notasPorAvaliacaoId.get(a.getId()), a.getPeso(), a.getUnidade(), a.getTipo()));
        }
        return List.copyOf(resultado);
    }

    public boolean possuiAvaliacao(String avaliacaoId) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                return true;
            }
        }
        return false;
    }

    public void adicionarRecuperacao(String nome, int unidade) {
        avaliacoes.add(new Avaliacao(nome, TipoAvaliacao.RECUPERACAO, unidade));
    }

    public void adicionarAvaliacaoFinal(String nome) {
        avaliacoes.add(new Avaliacao(nome, TipoAvaliacao.PROVA_FINAL, 0));
    }

    public TipoSistemaAvaliacao getSistemaAvaliacao() {
        return sistemaAvaliacao;
    }
}