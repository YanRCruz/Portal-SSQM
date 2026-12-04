package com.ssqm.portal.dao;

import com.ssqm.portal.dao.interfaces.*;

public class DAOs {

    private final CampusDAO campi;
    private final DepartamentoDAO departamentos;
    private final CursoDAO cursos;
    private final DisciplinaDAO disciplinas;
    private final GrafoDisciplinasDAO grafoDisciplinas;
    private final MatrizCurricularDAO matrizes;
    private final DiarioAvaliacoesDAO diarios;
    private final TurmaDAO turmas;
    private final MatriculaDAO matriculas;
    private final UsuarioDAO usuarios;
    private final PapelInstitucionalDAO papeis;
    private final PresencaDAO presencas;

    public DAOs(
        CampusDAO campi,
        DepartamentoDAO departamentos,
        CursoDAO cursos,
        DisciplinaDAO disciplinas,
        GrafoDisciplinasDAO grafoDisciplinas,
        MatrizCurricularDAO matrizes,
        DiarioAvaliacoesDAO diarios,
        TurmaDAO turmas,
        MatriculaDAO matriculas,
        UsuarioDAO usuarios,
        PapelInstitucionalDAO papeis,
        PresencaDAO presencas
    ) {
        if (campi == null
                || departamentos == null
                || cursos == null
                || disciplinas == null
                || grafoDisciplinas == null
                || matrizes == null
                || diarios == null
                || turmas == null
                || matriculas == null
                || usuarios == null
                || papeis == null
                || presencas == null) {
            throw new IllegalArgumentException("Todos os DAOs devem ser informados.");
        }

        this.campi = campi;
        this.departamentos = departamentos;
        this.cursos = cursos;
        this.disciplinas = disciplinas;
        this.grafoDisciplinas = grafoDisciplinas;
        this.matrizes = matrizes;
        this.diarios = diarios;
        this.turmas = turmas;
        this.matriculas = matriculas;
        this.usuarios = usuarios;
        this.papeis = papeis;
        this.presencas = presencas;
    }

    public CampusDAO campi() {
        return campi;
    }

    public DepartamentoDAO departamentos() {
        return departamentos;
    }

    public CursoDAO cursos() {
        return cursos;
    }

    public DisciplinaDAO disciplinas() {
        return disciplinas;
    }

    public GrafoDisciplinasDAO grafoDisciplinas() {
        return grafoDisciplinas;
    }

    public MatrizCurricularDAO matrizes() {
        return matrizes;
    }

    public DiarioAvaliacoesDAO diarios() {
        return diarios;
    }

    public TurmaDAO turmas() {
        return turmas;
    }

    public MatriculaDAO matriculas() {
        return matriculas;
    }

    public UsuarioDAO usuarios() {
        return usuarios;
    }

    public PapelInstitucionalDAO papeis() {
        return papeis;
    }

    public PresencaDAO presencas() {
        return presencas;
    }
}