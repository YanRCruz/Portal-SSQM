
package com.ssqm.portal.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.exception.infrastructure.EntidadeJaCadastradaException;
import com.ssqm.portal.exception.infrastructure.EstadoDominioException;
import com.ssqm.portal.model.entities.*;
import com.ssqm.portal.model.enums.*;
import com.ssqm.portal.model.valueobjects.*;
import com.ssqm.portal.util.TimeUtils;

public class PapelInstitucionalService {

    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final UsuarioDAO usuarioDAO;
    private final CursoDAO cursoDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final DepartamentoDAO departamentoDAO;
    private final CampusDAO campusDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final SetorDAO setorDAO;
    private final MandatoGestaoDAO mandatoGestaoDAO;
    private final AutorizacaoService autorizacaoService;
    private final Clock clock;

    public PapelInstitucionalService(
            PapelInstitucionalDAO papelInstitucionalDAO,
            UsuarioDAO usuarioDAO,
            CursoDAO cursoDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            DepartamentoDAO departamentoDAO,
            CampusDAO campusDAO,
            DisciplinaDAO disciplinaDAO,
            AutorizacaoService autorizacaoService,
            Clock clock,
            SetorDAO setorDAO,
            MandatoGestaoDAO mandatoGestaoDAO) {

        if (papelInstitucionalDAO == null || usuarioDAO == null || campusDAO == null
                || departamentoDAO == null || cursoDAO == null || matrizCurricularDAO == null
                || disciplinaDAO == null || setorDAO == null || mandatoGestaoDAO == null
                || autorizacaoService == null || clock == null) {
            throw new IllegalArgumentException("Todas as dependências do PapelInstitucionalService devem ser informadas.");
        }

        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.usuarioDAO = usuarioDAO;
        this.cursoDAO = cursoDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.departamentoDAO = departamentoDAO;
        this.campusDAO = campusDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.setorDAO = setorDAO;
        this.mandatoGestaoDAO = mandatoGestaoDAO;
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
            throw new EntidadeJaCadastradaException("Já existe um vínculo cadastrado com essa matrícula.");
        }

        MatrizCurricular matriz = obterMatrizAtiva(matrizCurricularId);
        Curso curso = obterCursoAtivo(matriz.getCursoId());

        for (Discente existente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (existente.getIdUsuario().equals(usuario.getId()) && existente.isAtivo()) {
                Optional<MatrizCurricular> matrizExistente =
                        matrizCurricularDAO.buscarPorId(existente.getMatrizCurricularId());

                if (matrizExistente.isPresent()
                        && matrizExistente.get().getCursoId().equals(curso.getId())) {
                    throw new EstadoDominioException("O usuário já possui vínculo discente ativo neste curso.");
                }
            }
        }

        LocalDateTime dataHora = LocalDateTime.now(clock);

        Discente discente = new Discente(
                numeroMatricula.trim(),
                usuario.getId(),
                dataHora,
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
            throw new EstadoDominioException("Apenas discentes com vínculo ativo podem solicitar trancamento.");
        }

        discente.trancarMatricula();
        papelInstitucionalDAO.atualizar(discente);
    }

    public void reativarVinculo(String matricula) {
        autorizacaoService.exigirSessaoAtiva();

        Discente discente = obterDiscente(matricula);

        if (discente.isAtivo()) {
            throw new EntidadeJaCadastradaException("O discente já possui vínculo ativo.");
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
            throw new IllegalStateException("Não é possível registrar aproveitamento de carga horária para discente inativo.");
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
            throw new EntidadeJaCadastradaException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        obterDepartamentoAtivo(departamentoId);

        Docente docente = new Docente(
                usuario.getId(),
                LocalDateTime.now(clock),
                siape,
                SituacaoFuncional.ATIVO,
                vinculo,
                titulacao,
                departamentoId.trim());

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

        if (docentePossuiHabilitacao(docente, habilitacao)) {
            throw new EntidadeJaCadastradaException("Essa habilitação já está vinculada ao docente.");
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
            throw new IllegalStateException("Não é possível inativar habilitação de um docente inativo.");
        }

        if (!docentePossuiHabilitacao(docente, habilitacao)) {
            throw new EstadoDominioException("A habilitação informada não pertence a esse docente.");
        }

        docente.inativarHabilitacao(habilitacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void promoverTitulacao(String siapeDocente, Titulacao titulacao) {
        autorizacaoService.exigirSessaoAtiva();

        if (titulacao == null) {
            throw new IllegalArgumentException("A titulação do docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar a titulação de um docente inativo.");
        }

        docente.promoverTitulacao(titulacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void transferirPara(String siapeDocente, String departamentoId) {
        autorizacaoService.exigirSessaoAtiva();
        obterDepartamentoAtivo(departamentoId);

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível transferir um docente inativo.");
        }

        docente.transferirParaDepartamento(departamentoId.trim());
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

        if (siape == null || cargo == null) {
            throw new IllegalArgumentException("SIAPE e cargo do TAE devem ser informados.");
        }

        validarTexto(setorId, "O identificador do setor");

        if (papelInstitucionalDAO.buscarPorId(siape.valor()).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        Campus campus = obterCampusAtivo(campusId);
        Setor setor = obterSetorAtivo(setorId);

        if (!setor.getCampusId().equals(campus.getId())) {
            throw new EstadoDominioException("O setor informado não pertence ao campus do TAE.");
        }

        TAE tae = new TAE(
                usuario.getId(),
                LocalDateTime.now(clock),
                siape,
                SituacaoFuncional.ATIVO,
                cargo,
                setor.getId());

        if (cursoVinculadoId != null && !cursoVinculadoId.trim().isEmpty()) {
            Curso curso = obterCursoAtivo(cursoVinculadoId);

            if (!curso.getCampusId().equals(campus.getId())) {
                throw new EstadoDominioException("O curso vinculado não pertence ao campus do TAE.");
            }

            tae.alocarEm(curso.getId());
        }

        papelInstitucionalDAO.salvar(tae);
        return tae;
    }

    public void alocarTae(String siape, String cursoId) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(cursoId, "O curso");

        TAE servidor = obterTae(siape);
        Curso curso = obterCursoAtivo(cursoId);
        Setor setor = obterSetorAtivo(servidor.getSetorId());

        if (!curso.getCampusId().equals(setor.getCampusId())) {
            throw new EstadoDominioException("O curso não pertence ao mesmo campus do setor do TAE.");
        }

        servidor.alocarEm(curso.getId());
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

        if (funcao == null || portariaNomeacao == null || dataInicio == null
                || dataFim == null || unidade == null) {
            throw new IllegalArgumentException("Função, unidade, portaria e datas de início e fim do mandato devem ser informadas.");
        }

        validarTexto(portariaNomeacao, "A portaria de designação");

        if (funcao.isSomenteDocente() && !(servidor instanceof Docente)) {
            throw new EstadoDominioException("A função de gestão informada só pode ser ocupada por docente.");
        }

        if (unidade.escopo() != funcao.getEscopo()) {
            throw new EstadoDominioException("O escopo da unidade não corresponde à função de gestão.");
        }

        validarUnidadePorEscopo(unidade);

        if (dataFim.isBefore(dataInicio)) {
            throw new EstadoDominioException("A data de término do mandato não pode ser anterior ao início.");
        }

        if (dataEncerramento != null && (dataEncerramento.isBefore(dataInicio) || dataEncerramento.isAfter(dataFim))) {
            throw new IllegalArgumentException("A data de encerramento deve estar dentro do período do mandato.");
        }

        MandatoGestao mandato = new MandatoGestao(
                servidor.getId(),
                unidade,
                funcao,
                portariaNomeacao.trim(),
                dataInicio,
                dataFim,
                dataEncerramento);

        mandatoGestaoDAO.salvar(mandato);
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

        Optional<Usuario> resultadoUsuario = usuarioDAO.buscarPorCpf(cpf.numero());

        if (resultadoUsuario.isEmpty()) {
            throw new EstadoDominioException("Usuário não encontrado para o CPF informado.");
        }

        Usuario usuario = resultadoUsuario.get();

        if (!usuario.isAtivo()) {
            throw new IllegalStateException("Não é possível criar vínculo institucional para usuário inativo.");
        }

        return usuario;
    }

    private Discente obterDiscente(String matricula) {
        validarTexto(matricula, "A matrícula do discente");

        for (Discente discente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (discente.getId().equals(matricula.trim())) {
                return discente;
            }
        }

        throw new EstadoDominioException("Discente não encontrado: " + matricula);
    }

    private Docente obterDocente(String siape) {
        validarTexto(siape, "O SIAPE do docente");

        for (Docente docente : papelInstitucionalDAO.listarApenasDocentes()) {
            if (docente.getId().equals(siape.trim())) {
                return docente;
            }
        }

        throw new EstadoDominioException("Docente não encontrado: " + siape);
    }

    private TAE obterTae(String taeId) {
        validarTexto(taeId, "O identificador do TAE");

        for (TAE tae : papelInstitucionalDAO.listarApenasTAEs()) {
            if (tae.getId().equals(taeId.trim())) {
                return tae;
            }
        }

        throw new EstadoDominioException("TAE não encontrado: " + taeId);
    }

    private Servidor obterServidor(String siape) {
        validarTexto(siape, "O SIAPE do servidor");

        Optional<PapelInstitucional> resultadoPapel =
                papelInstitucionalDAO.buscarPorId(siape.trim());

        if (resultadoPapel.isEmpty()) {
            throw new EstadoDominioException("Servidor não encontrado: " + siape);
        }

        PapelInstitucional papel = resultadoPapel.get();

        if (!(papel instanceof Servidor)) {
            throw new EstadoDominioException("O vínculo informado não pertence a um servidor (Docente ou TAE).");
        }

        return (Servidor) papel;
    }

    private Campus obterCampusAtivo(String campusId) {
        validarTexto(campusId, "O identificador do campus");

        Optional<Campus> resultadoCampus = campusDAO.buscarPorId(campusId.trim());

        if (resultadoCampus.isEmpty()) {
            throw new EstadoDominioException("Campus não encontrado: " + campusId);
        }

        Campus campus = resultadoCampus.get();

        if (!campus.isAtivo()) {
            throw new IllegalStateException("O campus informado está inativo.");
        }

        return campus;
    }

    private Departamento obterDepartamentoAtivo(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");

        Optional<Departamento> resultadoDepartamento =
                departamentoDAO.buscarPorId(departamentoId.trim());

        if (resultadoDepartamento.isEmpty()) {
            throw new EstadoDominioException("Departamento não encontrado: " + departamentoId);
        }

        Departamento departamento = resultadoDepartamento.get();

        if (!departamento.isAtivo()) {
            throw new IllegalStateException("O departamento informado está inativo.");
        }

        return departamento;
    }

    private Curso obterCursoAtivo(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");

        Optional<Curso> resultadoCurso = cursoDAO.buscarPorId(cursoId.trim());

        if (resultadoCurso.isEmpty()) {
            throw new EstadoDominioException("Curso não encontrado: " + cursoId);
        }

        Curso curso = resultadoCurso.get();

        if (!curso.isAtivo()) {
            throw new IllegalStateException("O curso informado está inativo.");
        }

        return curso;
    }

    private MatrizCurricular obterMatrizAtiva(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz curricular");

        Optional<MatrizCurricular> resultadoMatriz =
                matrizCurricularDAO.buscarPorId(matrizId.trim());

        if (resultadoMatriz.isEmpty()) {
            throw new EstadoDominioException("Matriz curricular não encontrada: " + matrizId);
        }

        MatrizCurricular matriz = resultadoMatriz.get();

        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular informada está inativa.");
        }

        return matriz;
    }

    private Setor obterSetorAtivo(String setorId) {
        validarTexto(setorId, "O identificador do setor");

        Optional<Setor> resultadoSetor = setorDAO.buscarPorId(setorId.trim());

        if (resultadoSetor.isEmpty()) {
            throw new EstadoDominioException("Setor não encontrado: " + setorId);
        }

        Setor setor = resultadoSetor.get();

        if (!setor.isAtivo()) {
            throw new IllegalStateException("O setor informado está inativo.");
        }

        obterCampusAtivo(setor.getCampusId());

        return setor;
    }

    private void validarUnidadePorEscopo(UnidadeReferencia unidade) {
        if (unidade == null || unidade.escopo() == null) {
            throw new IllegalArgumentException("A unidade de gestão deve possuir um escopo válido.");
        }

        validarTexto(unidade.unidadeId(), "O identificador da unidade de gestão");

        if (unidade.escopo() == EscopoGestao.REITORIA) {
            Campus campus = obterCampusAtivo(unidade.unidadeId());

            if (!campus.isReitoria()) {
                throw new EstadoDominioException("A unidade informada não é a Reitoria.");
            }

        } else if (unidade.escopo() == EscopoGestao.CAMPUS) {
            obterCampusAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.DEPARTAMENTO) {
            obterDepartamentoAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.CURSO) {
            obterCursoAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.SETOR) {
            obterSetorAtivo(unidade.unidadeId());

        } else {
            throw new EstadoDominioException("O escopo da unidade de gestão é inválido.");
        }
    }

    private boolean docentePossuiHabilitacao(
            Docente docente,
            HabilitacaoDocente habilitacao) {

        for (HabilitacaoDocente habilitacaoAtual : docente.getHabilitacoes()) {
            if (habilitacaoAtual.equals(habilitacao)) {
                return true;
            }
        }

        return false;
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }

    public List<Docente> listarDocentes() {
        autorizacaoService.exigirSessaoAtiva();
        return new ArrayList<>(papelInstitucionalDAO.listarApenasDocentes());
    }


    public List<Discente> listarDiscentes() {
        autorizacaoService.exigirSessaoAtiva();

        return new ArrayList<>(
                papelInstitucionalDAO.listarApenasDiscentes());
    }

    public void inativarDocente(String siapeDocente) {
        autorizacaoService.exigirSessaoAtiva();
        Docente docente = obterDocente(siapeDocente);
        if (!docente.isAtivo()) {
            throw new IllegalStateException("O docente já está inativo.");
        }
        docente.desligar();
        papelInstitucionalDAO.atualizar(docente);
    }

    public void inativarDiscente(String matriculaDiscente) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(matriculaDiscente);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("O discente já está inativo.");
        }
        discente.desligar(new PeriodoLetivo(Year.of(TimeUtils.hoje().getYear()), SemestreLetivo.SEM_1));
        papelInstitucionalDAO.atualizar(discente);
    }
}
