
## Arquivo: src\main\java\com\ssqm\portal\service\DisciplinaService.java
```java
package com.ssqm.portal.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;

public class DisciplinaService {

    private final DisciplinaDAO disciplinaDAO;
    private final DepartamentoDAO departamentoDAO;
    private final AutorizacaoService autorizacaoService;

    public DisciplinaService( DisciplinaDAO disciplinaDAO,DepartamentoDAO departamentoDAO, 
        AutorizacaoService autorizacaoService) {

        if (disciplinaDAO == null || departamentoDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o serviço de autorização devem ser informados.");
        }
        this.disciplinaDAO = disciplinaDAO;
        this.departamentoDAO = departamentoDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Disciplina cadastrarDisciplina(
            String codigo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            TipoSistemaAvaliacao sistemaAvaliacao) {
        autorizacaoService.exigirSessaoAtiva();
        
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamento deve ser informado.");
        }
        Optional<Departamento> departamentoResultado = departamentoDAO.buscarPorId(departamentoId.trim());
        
        if (!departamentoResultado.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        if (!departamentoResultado.get().isAtivo()) {
            throw new IllegalArgumentException("Não é possível cadastrar disciplina em departamento inativo.");
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        if (disciplinaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Já existe uma disciplina com esse código.");
        }

        Disciplina disciplina = new Disciplina(codigo, nome, departamentoId, area, creditos,
            cargaHoraria, ementaResumo, sistemaAvaliacao);
        disciplinaDAO.salvar(disciplina);
        return disciplina;
    }

    public void atualizarEmenta(String codigo, String novaEmentaResumo) {
        autorizacaoService.exigirSessaoAtiva();

        if (novaEmentaResumo == null) {
            throw new IllegalArgumentException("A ementa deve ser informada.");
        }

        Disciplina atual = obterDisciplina(codigo);
        Disciplina atualizada = Disciplina.recriar(
                atual.getId(),
                atual.isAtivo(),
                atual.getNome(),
                atual.getDepartamentoId(),
                atual.getArea(),
                atual.getCreditos(),
                atual.getCargaHoraria(),
                novaEmentaResumo,
                atual.getAssuntos(),
                atual.getSistemaAvaliacao());

        disciplinaDAO.atualizar(atualizada);
    }

    public void adicionarAssunto(String codigo, Assunto assunto) {
        autorizacaoService.exigirSessaoAtiva();

        if (assunto == null) {
            throw new IllegalArgumentException("O assunto deve ser informado.");
        }
        Disciplina disciplina = obterDisciplina(codigo);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível alterar a ementa de disciplina inativa.");
        }
        disciplina.addAssunto(assunto);
        disciplinaDAO.atualizar(disciplina);
    }

    public void inativarDisciplina(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);

        if (disciplina.isAtivo()) {
            disciplina.inativar();
            disciplinaDAO.atualizar(disciplina);
        }
    }

    public String obterEmenta(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);
        return disciplina.getEmentaResumo();
    }

    public List<Disciplina> listarCatalogo() {
        autorizacaoService.exigirSessaoAtiva();
        List<Disciplina> catalogo = disciplinaDAO.listarAtivas();
        return new ArrayList<>(catalogo);
    }

    private Disciplina obterDisciplina(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(codigo.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + codigo);
        }
        return resultado.get();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\service\EstruturaAcademicaService.java
```java
package com.ssqm.portal.service;

import java.time.Period;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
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
                throw new IllegalArgumentException("O campus de referência está inativo.");
            }
        }

        Campus campus = new Campus(codigo, nome, tipo, campusPaiId, endereco);

        if (campusDAO.buscarPorId(campus.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um campus com esse código.");
        }
        campusDAO.salvar(campus);
        return campus;
    }

    public Departamento cadastrarDepartamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        autorizacaoService.exigirSessaoAtiva();
        Campus campus = obterCampus(campusId);

        if (!campus.isAtivo()) {
            throw new IllegalArgumentException("Não é possível cadastrar departamento em campus inativo.");
        }

        Departamento departamento = new Departamento(codigo, nome, areas, campus.getId());

        if (departamentoDAO.buscarPorId(departamento.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um departamento com esse código nesse campus.");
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
            throw new IllegalArgumentException("Não é possível cadastrar curso em campus inativo.");
        }

        if (departamentoId != null && !departamentoId.trim().isEmpty()) {
            Departamento departamento = obterDepartamento(departamentoId);
            if (!departamento.isAtivo()) {
                throw new IllegalArgumentException("O departamento informado está inativo.");
            }
            if (!departamento.getCampusId().equals(campus.getId())) {
                throw new IllegalArgumentException("O departamento informado não pertence ao campus do curso.");
            }
        }

        Curso curso = new Curso(codigo, nome, turno, ensino, periodoInicial, modalidade,campus.getId(), departamentoId);

        if (cursoDAO.buscarPorId(curso.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um curso com esse código nesse campus.");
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
            throw new IllegalArgumentException("Não é possível criar matriz para curso inativo.");
        }

        if (matrizCurricularDAO.buscarPorId(matrizId).isPresent()) {
            throw new IllegalArgumentException("Já existe uma matriz com esse identificador.");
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
            throw new IllegalArgumentException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível adicionar disciplina inativa à matriz.");
        }
        matriz.addComponente(disciplina.getId(), natureza, periodoOtimo);
        matrizCurricularDAO.atualizar(matriz);
    }

    public void vincularPreRequisito(String matrizId, String disciplinaId, String preRequisitoId) {
        autorizacaoService.exigirSessaoAtiva();
        MatrizCurricular matriz = obterMatriz(matrizId);

        if (!matriz.isAtivo()) {
            throw new IllegalArgumentException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);
        Disciplina preRequisito = obterDisciplina(preRequisitoId);

        if (!disciplina.isAtivo() || !preRequisito.isAtivo()) {
            throw new IllegalArgumentException("A disciplina e o pré-requisito devem estar ativos.");
        }

        Optional<CompCurricular> componente = matriz.buscarComponente(disciplina.getCodigo());
        Optional<CompCurricular> requisito = matriz.buscarComponente(preRequisito.getCodigo());

        if (!componente.isPresent() || !requisito.isPresent()) {
            throw new IllegalArgumentException("A disciplina e seu pré-requisito devem estar na mesma matriz.");
        }

        matriz.addPreRequisito(componente.get(), requisito.get());
        matrizCurricularDAO.atualizar(matriz);
    }

    private Campus obterCampus(String campusId) {

        validarTexto(campusId, "O identificador do campus");
        Optional<Campus> resultado = campusDAO.buscarPorId(campusId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Campus não encontrado: " + campusId);
        }
        return resultado.get();
    }

    private Departamento obterDepartamento(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");
        Optional<Departamento> resultado = departamentoDAO.buscarPorId(departamentoId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        return resultado.get();
    }

    private Curso obterCurso(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");
        Optional<Curso> resultado = cursoDAO.buscarPorId(cursoId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Curso não encontrado: " + cursoId);
        }
        return resultado.get();
    }

    private MatrizCurricular obterMatriz(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz");
        Optional<MatrizCurricular> resultado = matrizCurricularDAO.buscarPorId(matrizId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId);
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        validarTexto(disciplinaId, "O código da disciplina");
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(disciplinaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + disciplinaId);
        }
        return resultado.get();
    }

    private void validarTexto(String valor, String campo) {
        
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\service\MatriculaService.java
```java
package com.ssqm.portal.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.RegrasInstitucionaisDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoConceito;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoFinal;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoNumerico;
import com.ssqm.portal.model.domainservices.CalculadoraMedia;
import com.ssqm.portal.model.domainservices.CalculadoraMediaCon;
import com.ssqm.portal.model.domainservices.CalculadoraMediaNum;
import com.ssqm.portal.model.entities.Avaliacao;
import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.DesfechoMatricula;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class MatriculaService {

    private final MatriculaDAO matriculaDAO;
    private final TurmaDAO turmaDAO;
    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final PresencaDAO presencaDAO;
    private final DiarioAvaliacoesDAO diarioAvaliacoesDAO;
    private final RegrasInstitucionaisDAO regrasInstitucionaisDAO;
    private final AutorizacaoService autorizacaoService;
    private final Clock clock;

    public MatriculaService(
            MatriculaDAO matriculaDAO,
            TurmaDAO turmaDAO,
            PapelInstitucionalDAO papelInstitucionalDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            PresencaDAO presencaDAO,
            DiarioAvaliacoesDAO diarioAvaliacoesDAO,
            RegrasInstitucionaisDAO regrasInstitucionaisDAO,
            AutorizacaoService autorizacaoService,
            Clock clock) {

        if (matriculaDAO == null || turmaDAO == null || papelInstitucionalDAO == null
            || matrizCurricularDAO == null || presencaDAO == null || diarioAvaliacoesDAO == null
            || regrasInstitucionaisDAO == null || autorizacaoService == null || clock == null) {
            throw new IllegalArgumentException("Todas as dependências do MatriculaService devem ser informadas.");
        }

        this.matriculaDAO = matriculaDAO;
        this.turmaDAO = turmaDAO;
        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.presencaDAO = presencaDAO;
        this.diarioAvaliacoesDAO = diarioAvaliacoesDAO;
        this.regrasInstitucionaisDAO = regrasInstitucionaisDAO;
        this.autorizacaoService = autorizacaoService;
        this.clock = clock;
    }

    public MatriculaTurma matricularDiscente(String discenteId, String turmaId) {
        autorizacaoService.exigirSessaoAtiva();

        validarTexto(discenteId, "O identificador do discente");
        validarTexto(turmaId, "O identificador da turma");

        Discente discente = obterDiscente(discenteId);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("O discente não possui vínculo ativo.");
        }

        Turma turma = obterTurma(turmaId);
        if (turma.getStatus() == StatusTurma.CANCELADA || turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("Não é possível realizar matrícula em uma turma encerrada ou cancelada.");
        }

        if (!turma.temVaga()) {
            throw new IllegalStateException("A turma não possui vagas disponíveis.");
        }

        if (matriculaDAO.buscarPorDiscenteETurma(discenteId, turmaId).isPresent()) {
            throw new IllegalStateException("O discente já possui um registro de matrícula nessa turma.");
        }

        MatrizCurricular matriz = obterMatriz(discente.getMatrizCurricularId());

        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular do discente está inativa.");
        }

        Optional<CompCurricular> componenteEncontrado = matriz.buscarComponente(turma.getDisciplinaId());
        if (componenteEncontrado.isEmpty()) {
            throw new IllegalStateException("A disciplina da turma não pertence à matriz curricular do discente.");
        }
        CompCurricular componente = componenteEncontrado.get();

        validarPreRequisitos(discente, matriz, componente);

        DiarioAvaliacoes diario = obterDiario(turmaId);

        MatriculaTurma matricula = new MatriculaTurma(discente.getId(), turma.getId(), diario.getSistemaAvaliacao());
        matricula.confirmarMatricula();

        turma.reservarVaga();
        matriculaDAO.salvar(matricula);
        turmaDAO.atualizar(turma);

        return matricula;
    }

    public void trancarMatricula(String matriculaId) {
        autorizacaoService.exigirSessaoAtiva();
        MatriculaTurma matricula = obterMatricula(matriculaId);

        if (!matricula.ocupaVaga()) {
            throw new IllegalStateException("A matrícula não ocupa uma vaga e não pode ser trancada.");
        }

        Turma turma = obterTurma(matricula.getTurmaId());
        turma.liberarVaga();
        turmaDAO.atualizar(turma);

        Optional<String> subTurmaId = matricula.getSubTurmaId();

        if (subTurmaId.isPresent() && !subTurmaId.get().equals(turma.getId())) {
            Turma subTurma = obterTurma(subTurmaId.get());
            subTurma.liberarVaga();
            turmaDAO.atualizar(subTurma);
        }

        matricula.trancar();
        matriculaDAO.atualizar(matricula);
    }

    public void lancarNotas(String matriculaId, String avaliacaoId, Nota nota) {
        autorizacaoService.exigirSessaoAtiva();

        validarTexto(matriculaId, "O identificador da matrícula");
        validarTexto(avaliacaoId, "O identificador da avaliação");

        if (nota == null) {
            throw new IllegalArgumentException("A nota deve ser informada.");
        }

        MatriculaTurma matricula = obterMatricula(matriculaId);
        if (!matricula.getSituacao().isPermiteLancamento()) {
            throw new IllegalStateException("A situação atual da matrícula não permite lançamento de notas.");
        }

        DiarioAvaliacoes diario = obterDiario(matricula.getTurmaId());

        if (!diario.possuiAvaliacao(avaliacaoId)) {
            throw new IllegalArgumentException("A avaliação informada não pertence ao diário da turma.");
        }
        if (!diario.getSistemaAvaliacao().compativelCom(nota)) {
            throw new IllegalArgumentException("A nota não é compatível com o sistema de avaliação da turma.");
        }

        matricula.adicionarNota(avaliacaoId, nota);
        matriculaDAO.atualizar(matricula);
    }

    public void registrarFrequencia(String matriculaId, LocalDate data, RegistroPresenca registro) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(matriculaId, "O identificador da matrícula");

        if (data == null || registro == null) {
            throw new IllegalArgumentException("A data e o registro de presença devem ser informados.");
        }
        if (data.isAfter(LocalDate.now(clock))) {
            throw new IllegalArgumentException("Não é possível registrar frequência em uma data futura.");
        }

        MatriculaTurma matricula = obterMatricula(matriculaId);
        if (!matricula.getSituacao().isPermiteLancamento()) {
            throw new IllegalStateException("A situação atual da matrícula não permite registro de frequência.");
        }

        Optional<RegistroAula> registroEncontrado = presencaDAO.buscarPorTurmaEData(matricula.getTurmaId(), data);
        if (registroEncontrado.isEmpty()) {
            throw new IllegalArgumentException("Não existe registro de aula para a turma na data informada.");
        }

        RegistroAula aula = registroEncontrado.get();
        if (registro.getQuantidadeFaltas() > aula.getQuantidadeAulas()) {
            throw new IllegalArgumentException("A quantidade de faltas não pode superar a quantidade de aulas do registro.");
        }

        aula.registrarPresenca(matricula.getId(), registro);
        presencaDAO.atualizar(aula);
    }

    public void fecharTurmaEMatriculas(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CANCELADA || turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A turma já está encerrada ou cancelada.");
        }

        List<MatriculaTurma> matriculas = matriculaDAO.listarPorTurma(turmaId);
        List<MatriculaTurma> matriculasAtivas = new ArrayList<>();

        for (MatriculaTurma matricula : matriculas) {
            if (matricula.getSituacao() == SituacaoMatriculaTurma.EM_CURSO || matricula.getSituacao() == SituacaoMatriculaTurma.RESERVADA) {
                matriculasAtivas.add(matricula);
            }
        }

        if (!matriculasAtivas.isEmpty()) {
            DiarioAvaliacoes diario = obterDiario(turmaId);
            RegrasInstitucionais regras = obterRegrasInstitucionais();
            RegraRecuperacao regraRecuperacao = obterRegraRecuperacao(turma);
            CalculadoraMedia calculadora = obterCalculadora(diario.getSistemaAvaliacao(), regras);
            AvaliadorResultadoFinal avaliador = obterAvaliador(diario.getSistemaAvaliacao());

            for (MatriculaTurma matricula : matriculasAtivas) {
                List<com.ssqm.portal.model.valueobjects.NotaAvaliada> notasAvaliadas = diario.gerarNotasAvaliadas(matricula.getNotas());
                Nota notaFinal = calculadora.calcularMediaFinal(notasAvaliadas, regraRecuperacao);
                boolean realizouProvaFinal = realizouProvaFinal(diario, matricula);
                Percentual frequencia = calcularFrequencia(matricula);
                ResultadoConclusaoMatricula resultado = avaliador.avaliar(notaFinal, frequencia, realizouProvaFinal, regras);

                matricula.concluirMatricula(resultado);
                matriculaDAO.atualizar(matricula);
            }
        }

        turma.encerrarTurma();
        turmaDAO.atualizar(turma);
    }

    public List<MatriculaTurma> gerarBoletimDiscente(String discenteId) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(discenteId);

        return new ArrayList<>(matriculaDAO.listarPorDiscente(discente.getId()));
    }

    public List<MatriculaTurma> gerarHistoricoEscolar(String discenteId) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(discenteId);
        List<MatriculaTurma> historico = new ArrayList<>();

        for (MatriculaTurma matricula : matriculaDAO.listarPorDiscente(discente.getId())) {
            if (matricula.getSituacao() == SituacaoMatriculaTurma.CONCLUIDA) {
                historico.add(matricula);
            }
        }

        return historico;
    }

    private void validarPreRequisitos(Discente discente, MatrizCurricular matriz, CompCurricular componente) {
        List<CompCurricular> preRequisitos = matriz.getPreRequisitos(componente);

        for (CompCurricular requisito : preRequisitos) {
            boolean aprovado = false;
            List<MatriculaTurma> historico = matriculaDAO.listarPorDiscente(discente.getId());

            for (MatriculaTurma matriculaAnterior : historico) {
                if (matriculaAnterior.getSituacao() != SituacaoMatriculaTurma.CONCLUIDA
                        || matriculaAnterior.getResultado().isEmpty()
                        || matriculaAnterior.getResultado().get().getDesfecho() != DesfechoMatricula.APROVADO) {
                    continue;
                }

                Optional<Turma> turmaAnterior = turmaDAO.buscarPorId(matriculaAnterior.getTurmaId());
                if (turmaAnterior.isPresent() && turmaAnterior.get().getDisciplinaId().equals(requisito.getDisciplinaId())) {
                    aprovado = true;
                    break;
                }
            }

            if (!aprovado) {
                throw new IllegalStateException("O discente ainda não foi aprovado em um dos pré-requisitos da disciplina.");
            }
        }
    }

    private Percentual calcularFrequencia(MatriculaTurma matricula) {
        List<RegistroAula> aulas = presencaDAO.listarPorTurma(matricula.getTurmaId());
        int totalAulas = 0;
        int aulasPresentes = 0;

        for (RegistroAula aula : aulas) {
            int quantidadeAulas = aula.getQuantidadeAulas();
            int quantidadePresencas = aula.getQtePresencas(matricula.getId());

            if (quantidadePresencas > quantidadeAulas) {
                quantidadePresencas = quantidadeAulas;
            }

            totalAulas += quantidadeAulas;
            aulasPresentes += quantidadePresencas;
        }

        if (totalAulas == 0) {
            return new Percentual(BigDecimal.ZERO);
        }

        BigDecimal percentual = BigDecimal.valueOf(aulasPresentes)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(totalAulas), 2, RoundingMode.HALF_UP);
        return new Percentual(percentual);
    }

    private boolean realizouProvaFinal(DiarioAvaliacoes diario, MatriculaTurma matricula) {
        for (Avaliacao avaliacao : diario.getAvaliacoes()) {
            if (avaliacao.getTipo() == TipoAvaliacao.PROVA_FINAL && matricula.getNotas().containsKey(avaliacao.getId())) {
                return true;
            }
        }
        return false;
    }

    private CalculadoraMedia obterCalculadora(TipoSistemaAvaliacao sistema, RegrasInstitucionais regras) {
        if (sistema == TipoSistemaAvaliacao.NUMERICO) {
            return new CalculadoraMediaNum();
        }
        if (sistema == TipoSistemaAvaliacao.CONCEITO) {
            return new CalculadoraMediaCon(regras.getConversaoNota());
        }
        throw new IllegalArgumentException("Sistema de avaliação não reconhecido.");
    }

    private AvaliadorResultadoFinal obterAvaliador(TipoSistemaAvaliacao sistema) {
        if (sistema == TipoSistemaAvaliacao.NUMERICO) {
            return new AvaliadorResultadoNumerico();
        }
        if (sistema == TipoSistemaAvaliacao.CONCEITO) {
            return new AvaliadorResultadoConceito();
        }
        throw new IllegalArgumentException("Sistema de avaliação não reconhecido.");
    }

    private RegraRecuperacao obterRegraRecuperacao(Turma turma) {
        if (turma.getRegraRecuperacao().isPresent()) {
            return turma.getRegraRecuperacao().get();
        }

        Optional<String> turmaPaiId = turma.getTurmaPaiId();

        if (turmaPaiId.isPresent()) {
            Turma turmaPai = obterTurma(turmaPaiId.get());

            if (turmaPai.getRegraRecuperacao().isPresent()) {
                return turmaPai.getRegraRecuperacao().get();
            }
        }

        return RegraRecuperacao.NENHUMA;
    }

    private Discente obterDiscente(String discenteId) {
        validarTexto(discenteId, "O identificador do discente");

        for (Discente discente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (discente.getId().equals(discenteId.trim())) {
                return discente;
            }
        }

        throw new IllegalArgumentException("Discente não encontrado.");
    }

    private Turma obterTurma(String turmaId) {
        validarTexto(turmaId, "O identificador da turma");
        Optional<Turma> turma = turmaDAO.buscarPorId(turmaId.trim());

        if (turma.isEmpty()) {
            throw new IllegalArgumentException("Turma não encontrada.");
        }
        return turma.get();
    }

    private MatriculaTurma obterMatricula(String matriculaId) {
        validarTexto(matriculaId, "O identificador da matrícula");
        Optional<MatriculaTurma> matricula = matriculaDAO.buscarPorId(matriculaId.trim());

        if (matricula.isEmpty()) {
            throw new IllegalArgumentException("Matrícula não encontrada.");
        }
        return matricula.get();
    }

    private MatrizCurricular obterMatriz(String matrizId) {
        Optional<MatrizCurricular> matriz = matrizCurricularDAO.buscarPorId(matrizId);
        if (matriz.isEmpty()) {
            throw new IllegalArgumentException("A matriz curricular do discente não foi encontrada.");
        }
        return matriz.get();
    }

    private DiarioAvaliacoes obterDiario(String turmaId) {
        Optional<DiarioAvaliacoes> diario = diarioAvaliacoesDAO.buscarPorTurma(turmaId);
        if (diario.isEmpty()) {
            throw new IllegalStateException("O diário de avaliações da turma não foi encontrado.");
        }
        return diario.get();
    }

    private RegrasInstitucionais obterRegrasInstitucionais() {
        Optional<RegrasInstitucionais> regras = regrasInstitucionaisDAO.buscar();
        if (regras.isEmpty()) {
            throw new IllegalStateException("As regras institucionais não foram cadastradas.");
        }
        return regras.get();
    }

    private void validarTexto(String valor, String nome) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(nome + " deve ser informado.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\service\PapelInstitucionalService.java
```java
package com.ssqm.portal.service;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.*;
import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.TipoSetor;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.valueobjects.*;

public class PapelInstitucionalService {

    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final UsuarioDAO usuarioDAO;
    private final CursoDAO cursoDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final DepartamentoDAO departamentoDAO;
    private final CampusDAO campusDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final AutorizacaoService autorizacaoService;
    private final Clock clock;

    public PapelInstitucionalService(PapelInstitucionalDAO papelInstitucionalDAO,
                                     UsuarioDAO usuarioDAO, CursoDAO cursoDAO,
                                     MatrizCurricularDAO matrizCurricularDAO,
                                     DepartamentoDAO departamentoDAO,
                                     CampusDAO campusDAO, DisciplinaDAO disciplinaDAO,
                                     AutorizacaoService autorizacaoService,
                                     Clock clock) {

        if (papelInstitucionalDAO == null || usuarioDAO == null || campusDAO == null
                || departamentoDAO == null || cursoDAO == null || matrizCurricularDAO == null
                || disciplinaDAO == null || autorizacaoService == null || clock == null) {
            throw new IllegalArgumentException("Todas as dependências do PapelInstitucionalService devem ser informadas.");
        }

        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.usuarioDAO = usuarioDAO;
        this.cursoDAO = cursoDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.departamentoDAO = departamentoDAO;
        this.campusDAO = campusDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.autorizacaoService = autorizacaoService;
        this.clock = clock;
    }

    public Discente vincularDiscente(
            CPF cpfUsuario,
            String numeroMatricula,
            String matrizCurricularId,
            Ingresso ingresso) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);
        validarTexto(numeroMatricula, "O número de matrícula");

        if (ingresso == null) {
            throw new IllegalArgumentException("Os dados de ingresso devem ser informados.");
        }

        if (papelInstitucionalDAO.buscarPorId(numeroMatricula.trim()).isPresent()) {
            throw new IllegalArgumentException("Já existe um vínculo cadastrado com essa matrícula.");
        }

        MatrizCurricular matriz = obterMatrizAtiva(matrizCurricularId);
        Curso curso = obterCursoAtivo(matriz.getCursoId());

        for (Discente existente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (existente.getIdUsuario().equals(usuario.getId()) && existente.isAtivo()) {
                Optional<MatrizCurricular> matrizExistente = matrizCurricularDAO.buscarPorId(existente.getMatrizCurricularId());
                if (matrizExistente.isPresent() && matrizExistente.get().getCursoId().equals(curso.getId())) {
                    throw new IllegalStateException("O usuário já possui vínculo discente ativo neste curso.");
                }
            }
        }

        LocalDate hoje = LocalDate.now(clock);
        Discente discente = new Discente(
                numeroMatricula.trim(),
                usuario.getId(),
                hoje.atTime(LocalTime.now()),
                ingresso,
                matriz.getId());

        papelInstitucionalDAO.salvar(discente);
        return discente;
    }



    public void registrarConclusao(String matricula, PeriodoLetivo periodo, RegistroConclusao dados) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null || dados == null) {
            throw new IllegalArgumentException("O período letivo e os dados de conclusão do discente devem ser informados.");
        }

        Discente discente = obterDiscente(matricula);

        discente.registrarConclusao(dados, periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void trancarVinculo(String matricula) {
        autorizacaoService.exigirSessaoAtiva();

        Discente discente = obterDiscente(matricula);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("Apenas discentes com vínculo ativo podem solicitar trancamento.");
        }

        discente.trancarMatricula();
        papelInstitucionalDAO.atualizar(discente);
    }

    public void reativarVinculo(String matricula) {
        autorizacaoService.exigirSessaoAtiva();

        Discente discente = obterDiscente(matricula);
        if (discente.isAtivo()) {
            throw new IllegalStateException("O discente já possui vínculo ativo.");
        }

        discente.reativarVinculo();
        papelInstitucionalDAO.atualizar(discente);
    }

    public void jubilarDiscente(String matricula, PeriodoLetivo periodo) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo do jubilamento deve ser informado.");
        }
        Discente discente = obterDiscente(matricula);

        discente.jubilar(periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void desligarDiscente(String matricula, PeriodoLetivo periodo) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo do desligamento deve ser informado.");
        }

        Discente discente = obterDiscente(matricula);

        discente.desligar(periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void registrarAtividadeExtra(String matricula, AproveitamentoCH atividadeExtra) {
        autorizacaoService.exigirSessaoAtiva();
        if (atividadeExtra == null) {
            throw new IllegalArgumentException("Os dados da atividade complementar devem ser informados.");
        }

        Discente discente = obterDiscente(matricula);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("Não é possível registrar aproveitamento de carga horaria para discente inativo.");
        }



        discente.adicionarAproveitamento(atividadeExtra);
        papelInstitucionalDAO.atualizar(discente);
    }

    public Docente vincularDocente(
            CPF cpfUsuario,
            Siape siape,
            String departamentoId,
            VinculoDocente vinculo,
            Titulacao titulacao) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);

        if (siape == null || vinculo == null || titulacao == null) {
            throw new IllegalArgumentException("SIAPE, vínculo e titulação do docente devem ser informados.");
        }

        if (papelInstitucionalDAO.buscarPorId(siape.valor()).isPresent()) {
            throw new IllegalArgumentException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        Departamento departamento = obterDepartamentoAtivo(departamentoId);

        LocalDate hoje = LocalDate.now(clock);
        Docente docente = new Docente(usuario.getId(),
                hoje.atTime(LocalTime.now()),
                siape,
                SituacaoFuncional.ATIVO, vinculo,
                titulacao,
                departamentoId);

        papelInstitucionalDAO.salvar(docente);
        return docente;
    }

    public void adicionarHabilitacaoDocente(String siapeDocente, HabilitacaoDocente habilitacao) {
        autorizacaoService.exigirSessaoAtiva();
        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);
        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível adicionar habilitação a um docente inativo.");
        }

        docente.adicionarHabilitacao(habilitacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void inativarHabilitacaoDocente(String siapeDocente, HabilitacaoDocente habilitacao) {
        autorizacaoService.exigirSessaoAtiva();
        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);
        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível adicionar habilitação a um docente inativo.");
        }

        docente.inativarHabilitacao(habilitacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void promoverTitulacao(String siapeDocente, Titulacao titulacao) {
        autorizacaoService.exigirSessaoAtiva();
        if (titulacao == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);
        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível adicionar habilitação a um docente inativo.");
        }

        docente.promoverTitulacao(titulacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void transferirPara(String siapeDocente, String departamentiId) {
        autorizacaoService.exigirSessaoAtiva();
        if (departamentiId == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);
        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível adicionar habilitação a um docente inativo.");
        }

        docente.transferirParaDepartamento(departamentiId);
        papelInstitucionalDAO.atualizar(docente);
    }


    public TAE vincularTae(
            CPF cpfUsuario,
            Siape siape,
            Cargo cargo,
            String campusId,
            String setorId,
            String cursoVinculadoId) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);

        if (siape == null || cargo == null || setorId == null) {
            throw new IllegalArgumentException("SIAPE, cargo e setor do TAE devem ser informados.");
        }

        if (papelInstitucionalDAO.buscarPorId(siape.valor()).isPresent()) {
            throw new IllegalArgumentException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        Campus campus = obterCampusAtivo(campusId);

        if (cursoVinculadoId != null && !cursoVinculadoId.trim().isEmpty()) {
            Curso curso = obterCursoAtivo(cursoVinculadoId);
            if (!curso.getCampusId().equals(campus.getId())) {
                throw new IllegalArgumentException("O curso vinculado não pertence ao campus do TAE.");
            }
        }

        LocalDate hoje = LocalDate.now(clock);
        TAE tae = new TAE(usuario.getId(),hoje.atTime(LocalTime.now()), siape, SituacaoFuncional.ATIVO, cargo, setorId);

        papelInstitucionalDAO.salvar(tae);
        return tae;
    }

    public void alocarTae(String siape,String cursoId) {
        autorizacaoService.exigirSessaoAtiva();
        if (cursoId == null) {
            throw new IllegalArgumentException("O novo setor deve ser informado.");
        }

        TAE servidor = obterTae(siape);
        servidor.alocarEm(cursoId);
        papelInstitucionalDAO.atualizar(servidor);
    }

    public void desalocarTae(String siape) {
        autorizacaoService.exigirSessaoAtiva();

        TAE servidor = obterTae(siape);
        servidor.desalocar();
        papelInstitucionalDAO.atualizar(servidor);
    }

    public MandatoGestao registrarMandatoGestao(
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {

        autorizacaoService.exigirSessaoAtiva();
        Servidor servidor = obterServidor(servidorId);

        if (!servidor.isAtivo()) {
            throw new IllegalStateException("Não é possível atribuir mandato de gestão a servidor inativo.");
        }
        if (funcao == null || portariaNomeacao == null || dataInicio == null || unidade == null) {
            throw new IllegalArgumentException("Função, escopo, unidade e data de início do mandato devem ser informados.");
        }
        validarTexto(portariaNomeacao, "A portaria de designação");

        if (dataFim != null && dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de término do mandato não pode ser anterior ao início.");
        }

        MandatoGestao mandato = new MandatoGestao( servidorId,
                 unidade,
                 funcao,
                 portariaNomeacao,
                 dataInicio,
                 dataFim,
                 dataEncerramento);

        papelInstitucionalDAO.atualizar(servidor);
        return mandato;
    }

    public List<PapelInstitucional> listarPapeisPorUsuario(String usuarioId) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(usuarioId, "O identificador do usuário");
        return new ArrayList<>(papelInstitucionalDAO.listarPorUsuario(usuarioId.trim()));
    }


    private Usuario obterUsuarioAtivo(CPF cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF do usuário deve ser informado.");
        }
        Usuario usuario = usuarioDAO.buscarPorCpf(cpf.numero())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado para o CPF informado."));

        if (!usuario.isAtivo()) {
            throw new IllegalStateException("Não é possível criar vínculo institucional para usuário inativo.");
        }
        return usuario;
    }

    private Discente obterDiscente(String matricula) {
        validarTexto(matricula, "A matrícula do discente");
        for (Discente d : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (d.getId().equals(matricula.trim())) {
                return d;
            }
        }
        throw new IllegalArgumentException("Discente não encontrado: " + matricula);
    }

    private Docente obterDocente(String siape) {
        validarTexto(siape, "O SIAPE do docente");
        for (Docente d : papelInstitucionalDAO.listarApenasDocentes()) {
            if (d.getId().equals(siape.trim())) {
                return d;
            }
        }
        throw new IllegalArgumentException("Docente não encontrado: " + siape);
    }

    private TAE obterTae(String taeId) {
        validarTexto(taeId, "O identificador do TAE");

        TAE tae = null;

        for (TAE t: papelInstitucionalDAO.listarApenasTAEs()) {
            if (t.getId().equals(taeId.trim())) {
                tae = t;
            }
        }

        if (tae== null) {
            throw new IllegalArgumentException("TAE não encontrado: " + taeId);
        }

        return tae;
    }

    private Servidor obterServidor(String siape) {
        validarTexto(siape, "O SIAPE do servidor");
        PapelInstitucional papel = papelInstitucionalDAO.buscarPorId(siape.trim())
                .orElseThrow(() -> new IllegalArgumentException("Servidor não encontrado: " + siape));

        if (!(papel instanceof Servidor servidor)) {
            throw new IllegalArgumentException("O vínculo informado não pertence a um servidor (Docente ou TAE).");
        }
        return servidor;
    }

    private Campus obterCampusAtivo(String campusId) {
        validarTexto(campusId, "O identificador do campus");
        Campus campus = campusDAO.buscarPorId(campusId.trim())
                .orElseThrow(() -> new IllegalArgumentException("Campus não encontrado: " + campusId));
        if (!campus.isAtivo()) {
            throw new IllegalStateException("O campus informado está inativo.");
        }
        return campus;
    }

    private Departamento obterDepartamentoAtivo(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");
        Departamento depto = departamentoDAO.buscarPorId(departamentoId.trim()).orElseThrow(() -> new IllegalArgumentException("Departamento não encontrado: " + departamentoId));
        if (!depto.isAtivo()) {
            throw new IllegalStateException("O departamento informado está inativo.");
        }
        return depto;
    }

    private Curso obterCursoAtivo(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");
        Curso curso = cursoDAO.buscarPorId(cursoId.trim())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado: " + cursoId));
        if (!curso.isAtivo()) {
            throw new IllegalStateException("O curso informado está inativo.");
        }
        return curso;
    }

    private MatrizCurricular obterMatrizAtiva(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz curricular");
        MatrizCurricular matriz = matrizCurricularDAO.buscarPorId(matrizId.trim())
                .orElseThrow(() -> new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId));
        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular informada está inativa.");
        }
        return matriz;
    }

    private void validarUnidadePorEscopo(EscopoGestao escopo, String unidadeId) {
        switch (escopo) {
            case REITORIA, CAMPUS -> obterCampusAtivo(unidadeId);
            case DEPARTAMENTO -> obterDepartamentoAtivo(unidadeId);
            case CURSO -> obterCursoAtivo(unidadeId);
            default -> {
                // Caso haja escopo de SETOR (ex: campusId_TIPOSETOR), valida o campus prefixado
                if (!unidadeId.contains("_")) {
                    throw new IllegalArgumentException("Identificador de setor inválido: " + unidadeId);
                }
            }
        }
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\service\TurmaService.java
```java

package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaService {

    private final TurmaDAO turmaDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final PresencaDAO presencaDAO;
    private final AutorizacaoService autorizacaoService;

    public TurmaService(
            TurmaDAO turmaDAO,
            DisciplinaDAO disciplinaDAO,
            PapelInstitucionalDAO papelInstitucionalDAO,
            PresencaDAO presencaDAO,
            AutorizacaoService autorizacaoService) {

        if (turmaDAO == null || disciplinaDAO == null || papelInstitucionalDAO == null
            || presencaDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Todos os DAOs e o serviço de autorização devem ser informados.");
        }

        this.turmaDAO = turmaDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.presencaDAO = presencaDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Turma criarTurma(
            TipoTurma tipoTurma,
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao) {

        autorizacaoService.exigirSessaoAtiva();

        if (tipoTurma == null || periodo == null || docentesId == null || horarios == null) {
            throw new IllegalArgumentException("Tipo, período, docentes e horários devem ser informados.");
        }

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da turma deve ser informado.");
        }

        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina deve ser informada.");
        }

        if (turmaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Já existe uma turma com o código informado.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível criar turma para uma disciplina inativa.");
        }

        if (horarios.isEmpty()) {
            throw new IllegalArgumentException("A turma deve possuir pelo menos um horário.");
        }

        validarHorariosDaTurma(horarios);

        Set<String> docentes = new HashSet<>(docentesId);

        for (String docenteId : docentes) {
            Docente docente = obterDocente(docenteId);

            validarDocenteParaDisciplina(docente, disciplina);
            validarChoqueHorario(docenteId, periodo, horarios, null);
        }
        Turma turma;

        if (tipoTurma == TipoTurma.TEORICA) {
            if (turmaPaiId != null && !turmaPaiId.trim().isEmpty()) {
                throw new IllegalArgumentException("Turma teórica não deve possuir turma-pai.");
            }

            turma = Turma.criarTeorica(
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios,
                    regraRecuperacao);

        } else if (tipoTurma == TipoTurma.PRATICA) {
            Turma turmaPai = obterTurma(turmaPaiId);
            turma = Turma.criarPratica(
                    turmaPai.getId(),
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios);

        } else {
            throw new IllegalArgumentException("Tipo de turma inválido.");
        }
        turmaDAO.salvar(turma);
        return turma;
    }

    public void alocarDocente(String turmaId, String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível alocar docente em uma turma encerrada ou cancelada.");
        }

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }

        String idNormalizado = docenteId.trim();

        if (turma.getDocentesId().contains(idNormalizado)) {
            throw new IllegalArgumentException("O docente já está alocado nesta turma.");
        }

        Docente docente = obterDocente(idNormalizado);
        Disciplina disciplina = obterDisciplina(turma.getDisciplinaId());

        validarDocenteParaDisciplina(docente, disciplina);
        validarChoqueHorario(idNormalizado, turma.getPeriodo(),turma.getHorarios(),turma.getId());

        turma.adicionarDocente(idNormalizado);
        turmaDAO.atualizar(turma);
    }

    public RegistroAula registrarAulaDiario(
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível registrar aula em uma turma encerrada ou cancelada.");
        }

        if (data == null || blocoHorario == null || conteudo == null) {
            throw new IllegalArgumentException("Data, bloco de horário e conteúdo devem ser informados.");
        }

        if (presencaDAO.buscarPorTurmaEData(turma.getId(), data).isPresent()) {
            throw new IllegalArgumentException("Já existe registro de aula para esta turma na data informada.");
        }

        RegistroAula registro = new RegistroAula(turma.getId(),data, blocoHorario, conteudo);

        HorarioAula horarioDoRegistro = registro.getHorarioAula();
        boolean horarioEncontrado = false;

        for (HorarioAula horario : turma.getHorarios()) {
            if (horario.equals(horarioDoRegistro)) {
                horarioEncontrado = true;
                break;
            }
        }

        if (!horarioEncontrado) {
            throw new IllegalArgumentException("O bloco informado não corresponde ao horário cadastrado para a turma.");
        }
        presencaDAO.salvar(registro);

        if (turma.getStatus() == StatusTurma.ABERTA) {
            turma.iniciarTurma();
            turmaDAO.atualizar(turma);
        }
        return registro;
    }

    public void encerrarTurma(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Uma turma cancelada não pode ser encerrada.");
        }

        if (turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A turma já está encerrada.");
        }
        turma.encerrarTurma();
        turmaDAO.atualizar(turma);
    }

    public List<Turma> listarTurmasPorDocente(String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }
        obterDocente(docenteId.trim());
        return new ArrayList<>(turmaDAO.listarPorDocente(docenteId.trim()));
    }

    public List<Turma> listarTurmasPorPeriodo(PeriodoLetivo periodo) {

        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo deve ser informado.");
        }

        return new ArrayList<>(turmaDAO.listarPorPeriodo(periodo));
    }

    private Turma obterTurma(String turmaId) {
        if (turmaId == null || turmaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador da turma deve ser informado.");
        }

        Optional<Turma> resultado = turmaDAO.buscarPorId(turmaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Turma não encontrada.");
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorId(disciplinaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada.");
        }

        return resultado.get();
    }

    private Docente obterDocente(String docenteId) {
        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do docente deve ser informado.");
        }

        List<Docente> docentes = papelInstitucionalDAO.listarApenasDocentes();

        for (Docente docente : docentes) {
            if (docente.getId().equals(docenteId.trim())) {

                if (!docente.isAtivo()) {
                    throw new IllegalArgumentException("O docente informado não está ativo.");
                }
                return docente;
            }
        }

        throw new IllegalArgumentException("Docente não encontrado.");
    }

    private void validarDocenteParaDisciplina(Docente docente, Disciplina disciplina) {
        if (!docente.isHabilitadoPara(disciplina)) {
            throw new IllegalArgumentException("O docente não possui habilitação ativa para lecionar esta disciplina.");
        }
    }

    private void validarChoqueHorario(
            String docenteId,
            PeriodoLetivo periodo,
            Set<HorarioAula> horariosNovos,
            String turmaIgnoradaId) {

        List<Turma> turmasDoDocente = turmaDAO.listarPorDocente(docenteId);

        for (Turma outraTurma : turmasDoDocente) {
            if (turmaIgnoradaId != null && outraTurma.getId().equals(turmaIgnoradaId)) {
                continue;
            }

            if (!outraTurma.getPeriodo().equals(periodo) || outraTurma.getStatus() == StatusTurma.CANCELADA || outraTurma.getStatus() == StatusTurma.CONCLUIDA) {
                continue;
            }

            for (HorarioAula horarioNovo : horariosNovos) {
                for (HorarioAula horarioExistente : outraTurma.getHorarios()) {
                    if (horarioNovo.isConflitante(horarioExistente)) {
                        throw new IllegalArgumentException("O docente já possui turma em horário conflitante neste período.");
                    }
                }
            }
        }
    }

    private void validarHorariosDaTurma(Set<HorarioAula> horarios) {
        List<HorarioAula> lista = new ArrayList<>(horarios);

        for (int i=0; i <lista.size(); i++) {
            for (int j= i+1; j <lista.size(); j++) {
                if (lista.get(i).isConflitante(lista.get(j))) {
                    throw new IllegalArgumentException("A turma possui horários conflitantes entre si.");
                }
            }
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\service\UsuarioService.java
```java
package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.ValidadorSenhaUtil;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;
    private final AutorizacaoService autorizacaoService;

    public UsuarioService(UsuarioDAO usuarioDAO, AutorizacaoService autorizacaoService) {
        
        if (usuarioDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o servico de autorizacao devem ser informados.");
        }
        this.usuarioDAO = usuarioDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Usuario cadastrarUsuario(
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            char[] senhaInicial,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {

        autorizacaoService.exigirSessaoAtiva();

        if (cpf == null || email == null) {
            throw new IllegalArgumentException("CPF e e-mail devem ser informados.");
        }
        if (usuarioDAO.buscarPorCpf(cpf.numero()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este CPF.");
        }
        if (usuarioDAO.buscarPorEmail(email.endereco()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este e-mail.");
        }

        if (senhaInicial == null) {
            throw new IllegalArgumentException("A senha inicial deve ser informada.");
        }

        String senhaHash;

        try {
            ValidadorSenhaUtil.validar(senhaInicial);
            senhaHash = SecurityUtil.gerarHash(senhaInicial);
        } finally {
            SecurityUtil.limparSenha(senhaInicial);
        }

        Usuario usuario = new Usuario(
                nomeCompleto,
                nomeSocial,
                dataNascimento,
                senhaHash,
                email,
                cpf,
                telefone,
                endereco,
                dadosCivis);

        usuarioDAO.salvar(usuario);
        return usuario;
    }

    public void atualizarContatos(CPF cpf, Email novoEmail, Telefone novoTelefone, Endereco novoEndereco) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);

        if (novoEmail == null || novoTelefone == null || novoEndereco == null) {
            throw new IllegalArgumentException("E-mail, telefone e endereco devem ser informados.");
        }

        Usuario usuarioAtual = obterUsuario(cpf);
        Optional<Usuario> usuarioComEmail = usuarioDAO.buscarPorEmail(novoEmail.endereco());

        if (usuarioComEmail.isPresent() && !usuarioComEmail.get().getCpf().equals(usuarioAtual.getCpf())) {
            throw new IllegalArgumentException("O e-mail informado ja pertence a outro usuario.");
        }

        String nomeSocial = usuarioAtual.getNomeSocial().orElse(null);
        Usuario usuarioAtualizado = Usuario.recriar(
                usuarioAtual.isAtivo(),
                usuarioAtual.getNomeCompleto(),
                nomeSocial,
                usuarioAtual.getDataNascimento(),
                usuarioAtual.getSenhaHash(),
                novoEmail,
                usuarioAtual.getCpf(),
                novoTelefone,
                novoEndereco,
                usuarioAtual.getDadosCivis());
        usuarioAtualizado.setTrocaSenhaPendente(usuarioAtual.isTrocaSenhaPendente());
        usuarioDAO.atualizar(usuarioAtualizado);
    }

    public void ativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (!usuario.isAtivo()) {
            usuario.ativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public void desativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (usuario.isAtivo()) {
            usuario.inativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public Optional<Usuario> buscarPorCpf(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);
        return usuarioDAO.buscarPorCpf(cpf.numero());
    }

    private Usuario obterUsuario(CPF cpf) {
        Optional<Usuario> resultado = usuarioDAO.buscarPorCpf(cpf.numero());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Usuario nao encontrado para o CPF informado.");
        }
        return resultado.get();
    }

    private void validarCpf(CPF cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
    }
}

```
