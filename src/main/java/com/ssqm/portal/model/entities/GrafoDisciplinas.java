package com.ssqm.portal.model.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class GrafoDisciplinas extends Entidade {

    private final Set<CompCurricular> vertices;
    private final Map<CompCurricular, Set<CompCurricular>> arestasPreRequisitos;
    private final Map<CompCurricular, Set<CompCurricular>> arestasCoRequisitos;

    public GrafoDisciplinas() {
        super(java.util.UUID.randomUUID().toString());
        vertices = new HashSet<>();
        arestasPreRequisitos = new HashMap<>();
        arestasCoRequisitos = new HashMap<>();
    }

    public void addComponente(CompCurricular comp) {
        if (comp == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (!vertices.isEmpty()) {
            String matrizReferencia = vertices.iterator().next().getMatrizId();
            if (!matrizReferencia.equals(comp.getMatrizId())) {
                throw new IllegalArgumentException("O componente não pode ser de outra matriz.");
            }
        }

        if (vertices.add(comp)) {
            arestasPreRequisitos.put(comp, new HashSet<>());
            arestasCoRequisitos.put(comp, new HashSet<>());
        }
    }

    public void removeComponente(CompCurricular comp) {
        if (comp == null || !vertices.contains(comp)) {
            throw new IllegalArgumentException("O componente deve pertencer ao grafo.");
        }
        for (Set<CompCurricular> requisitos : arestasPreRequisitos.values()) {
            requisitos.remove(comp);
        }
        for (Set<CompCurricular> requisitos : arestasCoRequisitos.values()) {
            requisitos.remove(comp);
        }
        arestasPreRequisitos.remove(comp);
        arestasCoRequisitos.remove(comp);
        vertices.remove(comp);
    }

    public void addCoRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (pai.equals(requisito)) {
            throw new IllegalArgumentException("Um componente não pode ser co-requisito de si mesmo.");
        }

        if (arestasPreRequisitos.get(pai).contains(requisito) || arestasPreRequisitos.get(requisito).contains(pai)) {
            throw new IllegalArgumentException("Não se pode cadastrar co-requisito uma disciplina que já é pré-requisito");
        }

        arestasCoRequisitos.get(pai).add(requisito);
        arestasCoRequisitos.get(requisito).add(pai);
    }

    public void removeCoRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (!arestasCoRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("O co-requisito informado não está cadastrado.");
        }
        arestasCoRequisitos.get(pai).remove(requisito);
        arestasCoRequisitos.get(requisito).remove(pai);
    }

    public void addPreRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (pai.equals(requisito)) {
            throw new IllegalArgumentException("Um componente não pode ser pré-requisito de si mesmo.");
        }

        // Adicôes anti ciclo indireto
        if (arestasCoRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("Não se pode cadastrar pré-requisito uma disciplina que já é co-requisito");
        }

        if (buscarCaminhoPreRequisito(requisito, pai).isPresent()) {
            throw new IllegalArgumentException("Adicionar esse pré-requisito formaria um ciclo de dependências.");
        }
        // Acaba aqui

        arestasPreRequisitos.get(pai).add(requisito);
    }

    public void removePreRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (!arestasPreRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("O pré-requisito informado não está cadastrado.");
        }
        arestasPreRequisitos.get(pai).remove(requisito);
    }

    public Set<CompCurricular> getVertices() {
        return Collections.unmodifiableSet(vertices);
    }

    public List<CompCurricular> getPreRequisitos(CompCurricular componente) {
        validarComponente(componente);
        return List.copyOf(arestasPreRequisitos.get(componente));
    }

    public List<CompCurricular> getCoRequisitos(CompCurricular componente) {
        validarComponente(componente);
        return List.copyOf(arestasCoRequisitos.get(componente));
    }

    public Optional<List<CompCurricular>> buscarCaminhoPreRequisito(CompCurricular origem, CompCurricular destino) {
        validarPertencimento(origem, destino);
        Set<CompCurricular> visitados = new HashSet<>();
        List<CompCurricular> caminho = new ArrayList<>();

        if (dfs(origem, destino, visitados, caminho)) {
            return Optional.of(Collections.unmodifiableList(caminho));
        }

        return Optional.empty();
    }

    private boolean dfs(CompCurricular atual, CompCurricular destino,
            Set<CompCurricular> visitados, List<CompCurricular> caminho) {
        visitados.add(atual);
        caminho.add(atual);
        if (atual.equals(destino)) {
            return true;
        }
        for (CompCurricular proximo : arestasPreRequisitos.get(atual)) {
            if (!visitados.contains(proximo) && dfs(proximo, destino, visitados, caminho)) {
                return true;
            }
        }
        caminho.removeLast();
        return false;
    }

    public void validarPertencimento(CompCurricular comp1, CompCurricular comp2) {
        if (comp1 == null || comp2 == null
                || !vertices.contains(comp1) || !vertices.contains(comp2)) {
            throw new IllegalArgumentException("Os dois componentes devem pertencer ao mesmo grafo.");
        }
    }

    private void validarComponente(CompCurricular componente) {
        if (componente == null || !vertices.contains(componente)) {
            throw new IllegalArgumentException("O componente deve pertencer ao grafo.");
        }
    }
}
