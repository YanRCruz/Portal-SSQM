package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.GrafoDisciplinasDAO;
import com.ssqm.portal.model.entities.GrafoDisciplinas;

public class GrafoDisciplinasDAOMemoryImpl implements GrafoDisciplinasDAO {
    private GrafoDisciplinas grafo = new GrafoDisciplinas();

    @Override
    public GrafoDisciplinas carregar() {
        return grafo;
    }

    @Override
    public void salvar(GrafoDisciplinas novoGrafo) {
        if (novoGrafo == null) {
            throw new IllegalArgumentException("O grafo não pode ser nulo.");
        }
        grafo = novoGrafo;
    }
}
