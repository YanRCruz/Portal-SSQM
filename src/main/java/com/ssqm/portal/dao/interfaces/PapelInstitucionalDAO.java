package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.Servidor;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.PerfilAcesso;

import java.util.List;

public interface PapelInstitucionalDAO extends GenericDAO<PapelInstitucional, String> {

    List<PapelInstitucional> listarPorUsuario(String idUsuario);

    List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil);

    List<Discente> listarApenasDiscentes();

    List<Docente> listarApenasDocentes();

    List<TAE> listarApenasTAEs();

    List<Servidor> listarServidores();
}
