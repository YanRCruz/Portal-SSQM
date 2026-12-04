package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.GrafoDisciplinas;

public interface GrafoDisciplinasDAO {
    GrafoDisciplinas carregar();
    
    void salvar(GrafoDisciplinas grafo);
}