package com.ssqm.portal.dao.impl.memory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.model.entities.RegistroAula;

public class PresencaDAOMemoryImpl extends GenericDAOMemoryImpl<RegistroAula> implements PresencaDAO {
    @Override
    protected String obterIdentificador(RegistroAula registro) { return registro.getId(); }

    @Override
    public List<RegistroAula> listarPorTurma(String turmaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public List<RegistroAula> listarPorMatricula(String matriculaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getPresencas().containsKey(matriculaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data) {
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId) && registro.getData().equals(data)) return Optional.of(registro);
        }
        return Optional.empty();
    }
}
