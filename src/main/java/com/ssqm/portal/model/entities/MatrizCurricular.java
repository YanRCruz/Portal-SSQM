package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatrizCurricular extends EntidadeRaiz implements Inativavel{
    private final GrafoDisciplinas grafo;
    private final String cursoId;
    private final PeriodoLetivo vigenciaInicial;
    private final boolean exigeTCC;
    private final RegimeEnsino regime;
    private final Periodicidade periodicidade;
    private final CargaHoraria exigenciaCH;
    private final PrazoIntegralizacao prazoMaximo;
    private final Period duracaoPadrao;
    private boolean ativo;

    public MatrizCurricular(String id, String cursoId, PeriodoLetivo vigenciaInicial,
                            GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime,
                            Periodicidade periodicidade, CargaHoraria exigenciaCH,
                            PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo) {
        super(id);

        if (grafo == null) {
            throw new IllegalArgumentException("O grafo da matriz não pode ser null");
        }

        for (CompCurricular compCurricular: grafo.getVertices()) {
            if (!getId().equals(compCurricular.getMatrizId())) {
                throw new IllegalArgumentException("O componente: " + compCurricular.getDisciplinaId() + " pertence a outra matriz.");
            }
        }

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

    public static MatrizCurricular recriar(String id, String cursoId, PeriodoLetivo vigenciaInicial,
                                           GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime,
                                           Periodicidade periodicidade, CargaHoraria exigenciaCH,
                                           PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo) {

        return new MatrizCurricular(id, cursoId, vigenciaInicial, grafo,
                exigeTCC, regime, periodicidade, exigenciaCH, prazoMaximo, duracaoPadrao, ativo);
    }

    public String getCursoId() {
        return cursoId;
    }

    public CargaHoraria getExigenciaCH() {
        return exigenciaCH;
    }

    public List<CompCurricular> getDisciplinasObrigatorias() {
        List<CompCurricular> disciplinas = new ArrayList<>();
        
        for (CompCurricular componente : grafo.getVertices()) {
            if (componente.getNatureza() == NaturezaDisciplina.OBRIGATORIA) {
                disciplinas.add(componente);
            }
    }
        return List.copyOf(disciplinas);
    }

    public List<CompCurricular> getPreRequisitos(CompCurricular disciplina) {
        return new ArrayList<>(grafo.getPreRequisitos(disciplina));
    }

    public void addComponente(String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        CompCurricular novo = new CompCurricular(getId(), disciplinaId, natureza, periodoOtimo);

        if (grafo.getVertices().contains(novo)) {
            throw new IllegalArgumentException("O grafo já contém essa disciplina!");
        }

        grafo.addComponente(novo);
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

    public PeriodoLetivo getVigenciaInicial() {
        return vigenciaInicial;
    }

    public GrafoDisciplinas getGrafo() {
        return grafo;
    }

    public boolean isExigeTCC() {
        return exigeTCC;
    }

    public RegimeEnsino getRegime() {
        return regime;
    }

    public Periodicidade getPeriodicidade() {
        return periodicidade;
    }

    public PrazoIntegralizacao getPrazoMaximo() {
        return prazoMaximo;
    }

    public Period getDuracaoPadrao() {
        return duracaoPadrao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Optional<CompCurricular> buscarComponente(String disciplinaId){
        for(CompCurricular comp : grafo.getVertices()){
            if(comp.getDisciplinaId().equals(disciplinaId)) return Optional.of(comp);
        }
        return Optional.empty();
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }

}
