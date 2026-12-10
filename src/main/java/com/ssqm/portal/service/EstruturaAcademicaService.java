package com.ssqm.portal.service;

import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.exception.infrastructure.EntidadeJaCadastradaException;
import com.ssqm.portal.exception.infrastructure.EstadoDominioException;
import com.ssqm.portal.model.entities.Campus;
import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.Curso;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class EstruturaAcademicaService {

    private final CampusDAO campusDAO;
    private final DepartamentoDAO departamentoDAO;
    private final CursoDAO cursoDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final AutorizacaoService autorizacaoService;

    public EstruturaAcademicaService(
            CampusDAO campusDAO,
            DepartamentoDAO departamentoDAO,
            CursoDAO cursoDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            DisciplinaDAO disciplinaDAO,
            AutorizacaoService autorizacaoService) {

        if (campusDAO == null || departamentoDAO == null || cursoDAO == null
            || matrizCurricularDAO == null || disciplinaDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Todas as dependências da estrutura acadêmica devem ser informadas.");
        }
        this.campusDAO = campusDAO;
        this.departamentoDAO = departamentoDAO;
        this.cursoDAO = cursoDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Campus cadastrarCampus(String codigo, String nome, TipoCampus tipo, String campusPaiId, Endereco endereco) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(codigo, "O código do campus");

        if (campusPaiId != null && !campusPaiId.trim().isEmpty()) {
            Campus campusPai = obterCampus(campusPaiId);
            if (!campusPai.isAtivo()) {
                throw new IllegalStateException("O campus de referência está inativo.");
            }
        }

        Campus campus = new Campus(codigo, nome, tipo, campusPaiId, endereco);

        if (campusDAO.buscarPorId(campus.getId()).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe um campus com esse código.");
        }
        campusDAO.salvar(campus);
        return campus;
    }

    public Departamento cadastrarDepartamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        autorizacaoService.exigirSessaoAtiva();
        Campus campus = obterCampus(campusId);

        if (!campus.isAtivo()) {
            throw new IllegalStateException("Não é possível cadastrar departamento em campus inativo.");
        }

        Departamento departamento = new Departamento(codigo, nome, areas, campus.getId());

        if (departamentoDAO.buscarPorId(departamento.getId()).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe um departamento com esse código nesse campus.");
        }
        departamentoDAO.salvar(departamento);
        return departamento;
    }

    public Curso cadastrarCurso(
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId) {

        autorizacaoService.exigirSessaoAtiva();
        Campus campus = obterCampus(campusId);

        if (!campus.isAtivo()) {
            throw new IllegalStateException("Não é possível cadastrar curso em campus inativo.");
        }

        if (departamentoId != null && !departamentoId.trim().isEmpty()) {
            Departamento departamento = obterDepartamento(departamentoId);
            if (!departamento.isAtivo()) {
                throw new IllegalStateException("O departamento informado está inativo.");
            }
            if (!departamento.getCampusId().equals(campus.getId())) {
                throw new EstadoDominioException("O departamento informado não pertence ao campus do curso.");
            }
        }

        Curso curso = new Curso(codigo, nome, turno, ensino, periodoInicial, modalidade,campus.getId(), departamentoId);

        if (cursoDAO.buscarPorId(curso.getId()).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe um curso com esse código nesse campus.");
        }
        cursoDAO.salvar(curso);
        return curso;
    }

    public MatrizCurricular criarMatrizCurricular(
            String matrizId,
            String cursoId,
            PeriodoLetivo vigenciaInicial,
            boolean exigeTCC,
            RegimeEnsino regime,
            Periodicidade periodicidade,
            CargaHoraria exigenciaCH,
            PrazoIntegralizacao prazoMaximo,
            Period duracaoPadrao) {

        autorizacaoService.exigirSessaoAtiva();
        validarTexto(matrizId, "O identificador da matriz");

        if (vigenciaInicial == null || regime == null || periodicidade == null
            || exigenciaCH == null || prazoMaximo == null || duracaoPadrao == null) {
            throw new IllegalArgumentException("Os dados obrigatórios da matriz curricular devem ser informados.");
        }
        Curso curso = obterCurso(cursoId);

        if (!curso.isAtivo()) {
            throw new IllegalStateException("Não é possível criar matriz para curso inativo.");
        }

        if (matrizCurricularDAO.buscarPorId(matrizId).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe uma matriz com esse identificador.");
        }

        MatrizCurricular matriz = new MatrizCurricular(
                matrizId, curso.getId(), vigenciaInicial, new GrafoDisciplinas(), exigeTCC,
                regime, periodicidade, exigenciaCH, prazoMaximo, duracaoPadrao, true);
                
        matrizCurricularDAO.salvar(matriz);
        return matriz;
    }

    public void adicionarComponenteNaMatriz(String matrizId, String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        autorizacaoService.exigirSessaoAtiva();
        MatrizCurricular matriz = obterMatriz(matrizId);

        if (!matriz.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new EstadoDominioException("Não é possível adicionar disciplina inativa à matriz.");
        }
        matriz.addComponente(disciplina.getId(), natureza, periodoOtimo);
        matrizCurricularDAO.atualizar(matriz);
    }

    public void vincularPreRequisito(String matrizId, String disciplinaId, String preRequisitoId) {
        autorizacaoService.exigirSessaoAtiva();
        MatrizCurricular matriz = obterMatriz(matrizId);

        if (!matriz.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);
        Disciplina preRequisito = obterDisciplina(preRequisitoId);

        if (!disciplina.isAtivo() || !preRequisito.isAtivo()) {
            throw new EstadoDominioException("A disciplina e o pré-requisito devem estar ativos.");
        }

        Optional<CompCurricular> componente = matriz.buscarComponente(disciplina.getCodigo());
        Optional<CompCurricular> requisito = matriz.buscarComponente(preRequisito.getCodigo());

        if (componente.isEmpty() || requisito.isEmpty()) {
            throw new EstadoDominioException("A disciplina e seu pré-requisito devem estar na mesma matriz.");
        }

        matriz.addPreRequisito(componente.get(), requisito.get());
        matrizCurricularDAO.atualizar(matriz);
    }

    private Campus obterCampus(String campusId) {

        validarTexto(campusId, "O identificador do campus");
        Optional<Campus> resultado = campusDAO.buscarPorId(campusId.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Campus não encontrado: " + campusId);
        }
        return resultado.get();
    }

    private Departamento obterDepartamento(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");
        Optional<Departamento> resultado = departamentoDAO.buscarPorId(departamentoId.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        return resultado.get();
    }

    private Curso obterCurso(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");
        Optional<Curso> resultado = cursoDAO.buscarPorId(cursoId.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Curso não encontrado: " + cursoId);
        }
        return resultado.get();
    }

    private MatrizCurricular obterMatriz(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz");
        Optional<MatrizCurricular> resultado = matrizCurricularDAO.buscarPorId(matrizId.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId);
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        validarTexto(disciplinaId, "O código da disciplina");
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(disciplinaId.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + disciplinaId);
        }
        return resultado.get();
    }

    private void validarTexto(String valor, String campo) {
        
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }

    public List<Departamento> listarDepartamentos() {
        autorizacaoService.exigirSessaoAtiva();
        return new ArrayList<>(departamentoDAO.listarTodos());
    }


    public List<MatrizCurricular> listarMatrizesAtivas() {
        autorizacaoService.exigirSessaoAtiva();

        List<MatrizCurricular> matrizesAtivas = new ArrayList<>();

        for (MatrizCurricular matriz : matrizCurricularDAO.listarTodos()) {
            if (matriz.isAtivo()) {
                matrizesAtivas.add(matriz);
            }
        }

        return matrizesAtivas;
    }

}
