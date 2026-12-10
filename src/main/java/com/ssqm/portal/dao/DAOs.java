package com.ssqm.portal.dao;

import com.ssqm.portal.dao.interfaces.*;

public class DAOs {

    private final RegrasInstitucionaisDAO regrasInstitucionais;
    private final CampusDAO campi;
    private final DepartamentoDAO departamentos;
    private final CursoDAO cursos;
    private final DisciplinaDAO disciplinas;
    private final MatrizCurricularDAO matrizes;
    private final DiarioAvaliacoesDAO diarios;
    private final TurmaDAO turmas;
    private final MatriculaDAO matriculas;
    private final UsuarioDAO usuarios;
    private final PapelInstitucionalDAO papeis;
    private final PresencaDAO presencas;
    private final SetorDAO setores;
    private final MandatoGestaoDAO mandatos;
    private final RegraEquivalenciaDAO regrasEquivalencia;
    private final AproveitamentoEstudosDAO aproveitamentos;

    public DAOs(
        RegrasInstitucionaisDAO regrasInstitucionais,
        CampusDAO campi,
        DepartamentoDAO departamentos,
        CursoDAO cursos,
        DisciplinaDAO disciplinas,
        MatrizCurricularDAO matrizes,
        DiarioAvaliacoesDAO diarios,
        TurmaDAO turmas,
        MatriculaDAO matriculas,
        UsuarioDAO usuarios,
        PapelInstitucionalDAO papeis,
        PresencaDAO presencas,
        SetorDAO setores,
        MandatoGestaoDAO mandatos,
        RegraEquivalenciaDAO regrasEquivalencia,
        AproveitamentoEstudosDAO aproveitamentos
    ) {
        if (
            regrasInstitucionais == null ||
            campi == null ||
            departamentos == null ||
            cursos == null ||
            disciplinas == null ||
            matrizes == null ||
            diarios == null ||
            turmas == null ||
            matriculas == null ||
            usuarios == null ||
            papeis == null ||
            presencas == null ||
            setores == null ||
            mandatos == null ||
            regrasEquivalencia == null ||
            aproveitamentos == null
        ) {
            throw new IllegalArgumentException("Todos os DAOs devem ser informados.");
        }

        this.regrasInstitucionais = regrasInstitucionais;
        this.campi = campi;
        this.departamentos = departamentos;
        this.cursos = cursos;
        this.disciplinas = disciplinas;
        this.matrizes = matrizes;
        this.diarios = diarios;
        this.turmas = turmas;
        this.matriculas = matriculas;
        this.usuarios = usuarios;
        this.papeis = papeis;
        this.presencas = presencas;
        this.setores = setores;
        this.mandatos = mandatos;
        this.regrasEquivalencia = regrasEquivalencia;
        this.aproveitamentos = aproveitamentos;
    }

    public RegrasInstitucionaisDAO regrasInstitucionais() {
        return regrasInstitucionais;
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

    public SetorDAO setores() {
        return setores;
    }

    public MandatoGestaoDAO mandatos() {
        return mandatos;
    }

    public RegraEquivalenciaDAO regrasEquivalencia() {
        return regrasEquivalencia;
    }

    public AproveitamentoEstudosDAO aproveitamentos() {
        return aproveitamentos;
    }
}