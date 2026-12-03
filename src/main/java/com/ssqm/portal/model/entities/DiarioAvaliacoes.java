package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DiarioAvaliacoes {

    private List<Avaliacao> avaliacoes;
    private TipoSistemaAvaliacao sistemaAvaliacao;

    public DiarioAvaliacoes(List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao) {
        this.avaliacoes = avaliacoes;
        this.sistemaAvaliacao = sistemaAvaliacao;
    }

    public DiarioAvaliacoes recriar(List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao){
        return new DiarioAvaliacoes(avaliacoes, sistemaAvaliacao);
    }

    public void adicionarAvaliacaoRegular(String nome, BigDecimal peso, int unidade){
        Avaliacao a = new Avaliacao(nome, TipoAvaliacao.REGULAR, unidade);

        if(!Objects.equals(peso, BigDecimal.ONE)) a.alterarPeso(peso);

        avaliacoes.add(a);
    }

    public void removerAvaliacao(String avaliacaoId){
        avaliacoes.removeIf(a -> a.getId().equals(avaliacaoId));
    }

    public List<Avaliacao> getAvaliacoesUnidade(int unidade) {
       List<Avaliacao> avTemp = new ArrayList<Avaliacao>();
       for(Avaliacao a : avaliacoes){
           if(a.getUnidade() == unidade) avTemp.add(a);
       }
       return avTemp;
    }

    public List<Avaliacao> getAvaliacoes(){
        return List.copyOf(avaliacoes);
    }

    public boolean possuiAvaliacoesRegularesUnidade(int unidade){
        for(Avaliacao a : avaliacoes){
            if(a.getUnidade() == unidade) return true;
        }
        return false;
    }

    public void atualizarPesoAvaliacao(String avaliacaoId, BigDecimal novoPeso){
        for(Avaliacao a : avaliacoes){
            if(a.getId().equals(avaliacaoId)) a.alterarPeso(novoPeso);
        }
    }

    public void atualizarPesoAvaliacao(String avaliacaoId, String  novoNome){
        for(Avaliacao a : avaliacoes){
            if(a.getId().equals(avaliacaoId)) a.alterarNome(novoNome);
        }
    }

    public List<NotaAvaliada> gerarNotasAvaliadas(Map<String, Nota> notasPorAvaliacao){
        List<NotaAvaliada> notasAvaliadas = new ArrayList<>();

        for(String codigo : notasPorAvaliacao.keySet()){
            for(Avaliacao a : avaliacoes){
                if(a.getId().equals(codigo)) {
                    NotaAvaliada avTemp = new NotaAvaliada(notasPorAvaliacao.get(codigo), a.getPeso(), a.getUnidade(), a.getTipo());
                    notasAvaliadas.add(avTemp);
                }
            }
        }
        return notasAvaliadas;
    }

    public boolean possuiAvaliacao(String avaliacaoId){
        for(Avaliacao a : avaliacoes){
            if(a.getId().equals(avaliacaoId)) return true;
        }
        return false;
    }

    public void adicionarRecuperacao(String nome, BigDecimal peso, int unidade){
        Avaliacao a = new Avaliacao(nome, TipoAvaliacao.RECUPERACAO, unidade);

        if(!Objects.equals(peso, BigDecimal.ONE)) a.alterarPeso(peso);

        avaliacoes.add(a);
    }

    public void adicionarAvaliacaoFinal(String nome, BigDecimal peso, int unidade){
        Avaliacao a = new Avaliacao(nome, TipoAvaliacao.PROVA_FINAL, unidade);

        if(!Objects.equals(peso, BigDecimal.ONE)) a.alterarPeso(peso);

        avaliacoes.add(a);
    }
}
