package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.mappers.PapelInstitucionalMapper;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.Servidor;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.PerfilAcesso;

public class PapelInstitucionalDAOFileImpl
    extends GenericDAOFileImpl<PapelInstitucional>
    implements PapelInstitucionalDAO {

    public PapelInstitucionalDAOFileImpl() {
        super(
            "papeis_institucionais.csv",
            PapelInstitucionalMapper.CABECALHO,
            new PapelInstitucionalMapper()
        );
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(PapelInstitucional papel) {
        return papel.getId();
    }

    @Override
    public List<PapelInstitucional> listarPorUsuario(String idUsuario) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getIdUsuario().equals(idUsuario)) {
                resultado.add(copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getPerfilAcesso() == perfil) {
                resultado.add(copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Discente> listarApenasDiscentes() {
        List<Discente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Discente) {
                resultado.add((Discente) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Docente> listarApenasDocentes() {
        List<Docente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Docente) {
                resultado.add((Docente) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<TAE> listarApenasTAEs() {
        List<TAE> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof TAE) {
                resultado.add((TAE) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Servidor> listarServidores() {
        List<Servidor> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Servidor) {
                resultado.add((Servidor) copiarEntidade(papel));
            }
        }
        return resultado;
    }
}