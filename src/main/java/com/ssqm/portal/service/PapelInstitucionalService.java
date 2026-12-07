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
        java.util.Optional<Usuario> resultadoUsuario = usuarioDAO.buscarPorCpf(cpf.numero());
        if (!resultadoUsuario.isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado para o CPF informado.");
        }
        Usuario usuario = resultadoUsuario.get();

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
        java.util.Optional<PapelInstitucional> resultadoPapel = papelInstitucionalDAO.buscarPorId(siape.trim());
        if (!resultadoPapel.isPresent()) {
            throw new IllegalArgumentException("Servidor não encontrado: " + siape);
        }
        PapelInstitucional papel = resultadoPapel.get();

        if (!(papel instanceof Servidor)) {
            throw new IllegalArgumentException("O vínculo informado não pertence a um servidor (Docente ou TAE).");
        }
        return (Servidor) papel;
    }

    private Campus obterCampusAtivo(String campusId) {
        validarTexto(campusId, "O identificador do campus");
        java.util.Optional<Campus> resultadoCampus = campusDAO.buscarPorId(campusId.trim());
        if (!resultadoCampus.isPresent()) {
            throw new IllegalArgumentException("Campus não encontrado: " + campusId);
        }
        Campus campus = resultadoCampus.get();
        if (!campus.isAtivo()) {
            throw new IllegalStateException("O campus informado está inativo.");
        }
        return campus;
    }

    private Departamento obterDepartamentoAtivo(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");
        java.util.Optional<Departamento> resultadoDepartamento = departamentoDAO.buscarPorId(departamentoId.trim());
        if (!resultadoDepartamento.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        Departamento depto = resultadoDepartamento.get();
        if (!depto.isAtivo()) {
            throw new IllegalStateException("O departamento informado está inativo.");
        }
        return depto;
    }

    private Curso obterCursoAtivo(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");
        java.util.Optional<Curso> resultadoCurso = cursoDAO.buscarPorId(cursoId.trim());
        if (!resultadoCurso.isPresent()) {
            throw new IllegalArgumentException("Curso não encontrado: " + cursoId);
        }
        Curso curso = resultadoCurso.get();
        if (!curso.isAtivo()) {
            throw new IllegalStateException("O curso informado está inativo.");
        }
        return curso;
    }

    private MatrizCurricular obterMatrizAtiva(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz curricular");
        java.util.Optional<MatrizCurricular> resultadoMatriz = matrizCurricularDAO.buscarPorId(matrizId.trim());
        if (!resultadoMatriz.isPresent()) {
            throw new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId);
        }
        MatrizCurricular matriz = resultadoMatriz.get();
        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular informada está inativa.");
        }
        return matriz;
    }

    private void validarUnidadePorEscopo(EscopoGestao escopo, String unidadeId) {
        switch (escopo) {
            case REITORIA:
            case CAMPUS:
                obterCampusAtivo(unidadeId);
                break;
            case DEPARTAMENTO:
                obterDepartamentoAtivo(unidadeId);
                break;
            case CURSO:
                obterCursoAtivo(unidadeId);
                break;
            default:
                if (!unidadeId.contains("_")) {
                    throw new IllegalArgumentException("Identificador de setor inválido: " + unidadeId);
                }
                break;
        }
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}
