package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoIntegralizacao;

import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatrizCurricular extends EntidadeRaiz{

    private String cursoId;
    private PeriodoLetivo vigenciaInicial;
    private GrafoDisciplinas grafo;
    private boolean exigeTCC;
    private RegimeEnsino regime;
    private Periodicidade periodicidade;
    private CargaHoraria exigenciaCH;
    private PrazoIntegralizacao prazoMaximo;
    private Period duracaoPadrao;
    private boolean ativo;

    public MatrizCurricular(String id, String cursoId, PeriodoLetivo vigenciaInicial, GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime, Periodicidade periodicidade, CargaHoraria exigenciaCH, PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo) {
        super(id);
        this.cursoId = cursoId;
        this.vigenciaInicial = vigenciaInicial;
        this.grafo = grafo;
        this.exigeTCC = exigeTCC;
        this.regime = regime;
        this.periodicidade = periodicidade;
        this.exigenciaCH = exigenciaCH;
        this.prazoMaximo = prazoMaximo;
        this.duracaoPadrao = duracaoPadrao;
        this.ativo = ativo;
    }

    public static MatrizCurricular recriar(String id, String cursoId, PeriodoLetivo vigenciaInicial, GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime, Periodicidade periodicidade, CargaHoraria exigenciaCH, PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo){
        MatrizCurricular novaMatriz = new MatrizCurricular(id, cursoId, vigenciaInicial, grafo, exigeTCC, regime, periodicidade, exigenciaCH, prazoMaximo, duracaoPadrao, ativo);
        return novaMatriz;
    }

    public String getCursoId() {
        return cursoId;
    }

    public CargaHoraria getExigenciaCH() {
        return exigenciaCH;
    }

    public List<CompCurricular> getDisciplinasObrigatorias(){
        return new ArrayList<CompCurricular>();
    }

    public List<CompCurricular> getPrerequisitos(CompCurricular disciplina){
        return new ArrayList<>();
    }

    public void addComponenete(String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo){
        grafo.addComponente(new CompCurricular(disciplinaId, natureza, periodoOtimo));
    }

    public void removeComponente(CompCurricular componente){
        grafo.removeComponente(componente);
    }

    public void addCoRequisito(CompCurricular pai, CompCurricular requisito){
    grafo.addCoRequisito(pai, requisito);
    }
    public void removeCoRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.removeCoRequisito(pai, requisito);
    }

    public void addPreRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.addPreRequisito(pai, requisito);
    }
    public void removePreRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.removePreRequisito(pai, requisito);
    }

    public Optional<CompCurricular> buscarComponente(String disciplinaId){
        for(CompCurricular comp : grafo.getComponentes()){
            if(comp.getDisciplinaId().equals(disciplinaId)) return Optional.of(comp);
        }
        return Optional.empty();
    }

}
