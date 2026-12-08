package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.dao.mappers.TurmaMapper;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaDAOFileImpl extends GenericDAOFileImpl<Turma> implements TurmaDAO {

    public TurmaDAOFileImpl() {
        super("turmas.csv", TurmaMapper.CABECALHO, new TurmaMapper());
        carregarDoArquivo();
        validarVinculosDasSubturmas();
    }

    private void validarVinculosDasSubturmas() {
        for (Turma turma : cacheEmMemoria.values()) {
            if (!turma.isTurmaPratica()) {
                continue;
            }

            String turmaPaiId = turma.getTurmaPaiId().orElse(null);
            Turma turmaPai = cacheEmMemoria.get(turmaPaiId);

            if (turmaPai == null) {
                throw new IllegalArgumentException(
                        "A turma prática " + turma.getCodigo() + " não possui uma turma-pai cadastrada.");
            }

            if (turmaPai.isTurmaPratica()) {
                throw new IllegalArgumentException(
                        "A turma-pai da turma prática " + turma.getCodigo() + " também é prática.");
            }

            if (!turmaPai.getDisciplinaId().equals(turma.getDisciplinaId())
                    || !turmaPai.getPeriodo().equals(turma.getPeriodo())) {
                throw new IllegalArgumentException(
                        "A turma prática " + turma.getCodigo()
                        + " não corresponde à disciplina e ao período da turma-pai.");
            }
        }
    }

    @Override
    public void salvar(Turma turma) {
        validarVinculo(turma);
        super.salvar(turma);
    }

    @Override
    public void atualizar(Turma turma) {
        validarVinculo(turma);
        super.atualizar(turma);
    }

    @Override
    public void deletar(String id) {
        if (id != null) {
            for (Turma turma : cacheEmMemoria.values()) {
                if (turma.getTurmaPaiId().isPresent()
                        && turma.getTurmaPaiId().get().equals(id.trim())) {
                    throw new IllegalStateException(
                            "Não é possível excluir uma turma que ainda possui subturmas práticas.");
                }
            }
        }
        super.deletar(id);
    }

    private void validarVinculo(Turma turma) {
        if (turma == null) {
            throw new IllegalArgumentException("A turma deve ser informada.");
        }
        if (!turma.isTurmaPratica()) {
            return;
        }

        String turmaPaiId = turma.getTurmaPaiId().orElse(null);
        Turma turmaPai = cacheEmMemoria.get(turmaPaiId);
        if (turmaPai == null || turmaPai.isTurmaPratica()) {
            throw new IllegalArgumentException("A turma prática deve possuir uma turma-pai teórica cadastrada.");
        }
        if (!turmaPai.getDisciplinaId().equals(turma.getDisciplinaId())
                || !turmaPai.getPeriodo().equals(turma.getPeriodo())) {
            throw new IllegalArgumentException(
                    "A turma prática deve pertencer à mesma disciplina e período da turma-pai.");
        }
    }

    @Override
    protected String obterIdentificador(Turma turma) {
        return turma.getId();
    }

    @Override
    public Optional<Turma> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return Optional.of(copiarEntidade(turma));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Turma> listarPorDisciplina(String disciplinaId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDisciplinaId().equals(disciplinaId)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorDocente(String docenteId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDocentesId().contains(docenteId)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorPeriodo(PeriodoLetivo periodo) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getPeriodo().equals(periodo)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }
}
