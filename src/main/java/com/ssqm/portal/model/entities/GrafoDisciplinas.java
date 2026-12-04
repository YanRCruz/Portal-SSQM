package com.ssqm.portal.model.entities;

import java.util.*;

public class GrafoDisciplinas extends Entidade {

    private Set<CompCurricular> vertices;
    private Map<CompCurricular, Set<CompCurricular>> arestasPreRequisitos;
    private Map<CompCurricular, Set<CompCurricular>> arestasCoRequisitos;

    public GrafoDisciplinas(String id, Set<CompCurricular> vertices, Map<CompCurricular, Set<CompCurricular>> arestasPreRequisitos, Map<CompCurricular, Set<CompCurricular>> arestasCoRequisitos) {
        super(id);
        this.vertices = vertices;
        this.arestasPreRequisitos = arestasPreRequisitos;
        this.arestasCoRequisitos = arestasCoRequisitos;
    }

    public void addComponente(CompCurricular comp) throws IllegalArgumentException {
        if (comp == null) {
            throw new IllegalArgumentException("COMPONENTE NAO PODE SER NULO");
        }
        if(vertices.add(comp)) {
            arestasCoRequisitos.putIfAbsent(comp, new HashSet<>());
            arestasPreRequisitos.putIfAbsent(comp, new HashSet<>());
        }
    }

    public void removeComponente(CompCurricular comp) throws IllegalArgumentException {
        if (comp == null) {
            throw new IllegalArgumentException("COMPONENTE NAO PODE SER NULO");
        }

        arestasPreRequisitos.values().forEach(set -> set.remove(comp));
        arestasCoRequisitos.values().forEach(set -> set.remove(comp));

        arestasPreRequisitos.remove(comp);
        arestasCoRequisitos.remove(comp);
        vertices.remove(comp);
    }

    public void addCoRequisito(CompCurricular comp, CompCurricular requisito){
        if(comp.equals(requisito)) {
            throw new IllegalArgumentException("UMA DISCIPLINA NAO PODE SER CO-REQUISITO DE SI MESMA");
        }
        validarPertencimento(comp, requisito);

        arestasCoRequisitos.get(comp).add(requisito);
        arestasCoRequisitos.get(requisito).add(comp);
    }

    public void removeCoRequisito(CompCurricular comp, CompCurricular requisito) throws IllegalArgumentException{
        if (requisito == null) {
            throw new IllegalArgumentException("COMPONENTE NAO PODE SER NULO");
        }
        validarPertencimento(comp, requisito);

        if(!arestasCoRequisitos.get(comp).contains(requisito)) {
            throw new IllegalArgumentException("Componente nao possui tal requisito");
        }
        arestasCoRequisitos.get(comp).remove(requisito);
        arestasCoRequisitos.get(requisito).remove(comp);
    }

    public void addPreRequisito(CompCurricular pai, CompCurricular requisito){
        if(pai.equals(requisito)) {
            throw new IllegalArgumentException("UMA DISCIPLINA NAO PODE SER CO-REQUISITO DE SI MESMA");
        }
        validarPertencimento(pai, requisito);

        arestasPreRequisitos.get(pai).add(requisito);
    }

    public void removePreRequisito(CompCurricular pai, CompCurricular requisito){
        if (requisito == null) {
            throw new IllegalArgumentException("COMPONENTE NAO PODE SER NULO");
        }
        validarPertencimento(pai, requisito);

        if(!arestasPreRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("Componente nao possui tal requisito");
        }
        arestasPreRequisitos.get(pai).remove(requisito);
    }

    public Set<CompCurricular> getPreRequisitos(CompCurricular pai){
        if(!vertices.contains(pai));
        if(pai == null){
            throw new IllegalArgumentException("NAO PODE SER NULO");
        }
        return Collections.unmodifiableSet(arestasPreRequisitos.get(pai));
    }

    public Set<CompCurricular> getComponentes(){
        if(!vertices.isEmpty()){
            return new HashSet<>();
        }
        return Collections.unmodifiableSet(vertices);
    }

    public Set<CompCurricular> getCoRequisitos(CompCurricular pai){
        if(!vertices.contains(pai));
        if(pai == null){
            throw new IllegalArgumentException("NAO PODE SER NULO");
        }
        return Collections.unmodifiableSet(arestasCoRequisitos.get(pai));
    }

    public Optional<List<CompCurricular>> buscarCaminhoPreRequisito(CompCurricular origem, CompCurricular destino){
        validarPertencimento(origem, destino);
        Set<CompCurricular> visitados = new HashSet<>();
        List<CompCurricular> caminhoAtual = new ArrayList<>();
        if(dfs(origem, destino, visitados, caminhoAtual)){
            return Optional.of(caminhoAtual);
        }
        return Optional.empty();
    }

    private boolean dfs(CompCurricular atual, CompCurricular destino, Set<CompCurricular> visitados, List<CompCurricular> caminhoAtual){
        visitados.add(atual);
        caminhoAtual.add(atual);

        if(atual.equals(destino)){
            return true;
        }

        for(CompCurricular vizinho : arestasPreRequisitos.getOrDefault(atual, Set.of())){
            if(!visitados.contains(vizinho) && dfs(vizinho, destino, visitados, caminhoAtual)){
                return true;
            }
        }
        caminhoAtual.removeLast();
        return false;
    }

    public void validarPertencimento(CompCurricular comp1, CompCurricular comp2)throws IllegalArgumentException{
        if(!vertices.contains(comp1) || !vertices.contains(comp2)){
            throw new IllegalArgumentException("Ambos devem pertencer à mesma Matriz");
        }
    }
}