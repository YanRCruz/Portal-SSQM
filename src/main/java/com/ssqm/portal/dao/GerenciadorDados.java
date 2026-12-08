package com.ssqm.portal.dao;

import com.ssqm.portal.dao.impl.file.*;
import com.ssqm.portal.dao.impl.memory.*;

public final class GerenciadorDados {

    private GerenciadorDados() {
    }

    public static DAOs criar(ModoPersistencia modo) {
        if (modo == null) {
            throw new IllegalArgumentException("O modo de persistência não pode ser nulo.");
        }

        if (modo == ModoPersistencia.ARQUIVO_CSV) {
            return new DAOs(
                new RegrasInstitucionaisDAOFileImpl(),
                new CampusDAOFileImpl(),
                new DepartamentoDAOFileImpl(),
                new CursoDAOFileImpl(),
                new DisciplinaDAOFileImpl(),
                new MatrizCurricularDAOFileImpl(),
                new DiarioAvaliacoesDAOFileImpl(),
                new TurmaDAOFileImpl(),
                new MatriculaDAOFileImpl(),
                new UsuarioDAOFileImpl(),
                new PapelInstitucionalDAOFileImpl(),
                new PresencaDAOFileImpl(),
                new SetorDAOFileImpl(),
                new MandatoGestaoDAOFileImpl(),
                new RegraEquivalenciaDAOFileImpl(),
                new AproveitamentoEstudosDAOFileImpl()
            );
        }

        return new DAOs(
            new RegrasInstitucionaisDAOMemoryImpl(),
            new CampusDAOMemoryImpl(),
            new DepartamentoDAOMemoryImpl(),
            new CursoDAOMemoryImpl(),
            new DisciplinaDAOMemoryImpl(),
            new MatrizCurricularDAOMemoryImpl(),
            new DiarioAvaliacoesDAOMemoryImpl(),
            new TurmaDAOMemoryImpl(),
            new MatriculaDAOMemoryImpl(),
            new UsuarioDAOMemoryImpl(),
            new PapelInstitucionalDAOMemoryImpl(),
            new PresencaDAOMemoryImpl(),
            new SetorDAOMemoryImpl(),
            new MandatoGestaoDAOMemoryImpl(),
            new RegraEquivalenciaDAOMemoryImpl(),
            new AproveitamentoEstudosDAOMemoryImpl()
        );
    }
}