package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.dao.mappers.MatriculaMapper;
import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;

public class MatriculaDAOFileImpl extends GenericDAOFileImpl<MatriculaTurma> implements MatriculaDAO {

    public MatriculaDAOFileImpl() {
        super("matriculas.csv", MatriculaMapper.CABECALHO, new MatriculaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MatriculaTurma matricula) {
        return matricula.getId();
    }

    @Override
    public List<MatriculaTurma> listarPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)) {
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorTurma(String turmaId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getSituacao() == situacao) {
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarEmCursoPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getSituacao() == SituacaoMatriculaTurma.EM_CURSO) {
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId) {
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getTurmaId().equals(turmaId)) {
                return Optional.of(copiarEntidade(matricula));
            }
        }
        return Optional.empty();
    }

    @Override
    public int contarPorTurma(String turmaId) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                quantidade++;
            }
        }
        return quantidade;
    }

    @Override
    public int contarPorTurmaESituacao(String turmaId, SituacaoMatriculaTurma situacao) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId) && matricula.getSituacao() == situacao) {
                quantidade++;
            }
        }
        return quantidade;
    }
}
