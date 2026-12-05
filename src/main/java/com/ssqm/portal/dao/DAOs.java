package com.ssqm.portal.dao;

import com.ssqm.portal.dao.interfaces.AproveitamentoEstudosDAO;
import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.RegraEquivalenciaDAO;
import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;

public class DAOs {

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
            AproveitamentoEstudosDAO aproveitamentos) {
        if (campi == null || departamentos == null || cursos == null || disciplinas == null
                || matrizes == null || diarios == null || turmas == null || matriculas == null
                || usuarios == null || papeis == null || presencas == null || setores == null
                || mandatos == null || regrasEquivalencia == null || aproveitamentos == null) {
            throw new IllegalArgumentException("Todos os DAOs devem ser informados.");
        }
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

    public CampusDAO campi() { return campi; }
    public DepartamentoDAO departamentos() { return departamentos; }
    public CursoDAO cursos() { return cursos; }
    public DisciplinaDAO disciplinas() { return disciplinas; }
    public MatrizCurricularDAO matrizes() { return matrizes; }
    public DiarioAvaliacoesDAO diarios() { return diarios; }
    public TurmaDAO turmas() { return turmas; }
    public MatriculaDAO matriculas() { return matriculas; }
    public UsuarioDAO usuarios() { return usuarios; }
    public PapelInstitucionalDAO papeis() { return papeis; }
    public PresencaDAO presencas() { return presencas; }
    public SetorDAO setores() { return setores; }
    public MandatoGestaoDAO mandatos() { return mandatos; }
    public RegraEquivalenciaDAO regrasEquivalencia() { return regrasEquivalencia; }
    public AproveitamentoEstudosDAO aproveitamentos() { return aproveitamentos; }
}
