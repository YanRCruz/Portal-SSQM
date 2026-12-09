package com.ssqm.portal.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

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
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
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
        List<String> turmas = new ArrayList<>();
        turmas.add(turmaId);
        return matricularDiscenteEmTurmas(discenteId, turmas).getFirst();
    }

    public List<MatriculaTurma> matricularDiscenteEmTurmas(String discenteId, List<String> turmasIds) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(discenteId, "O identificador do discente");

        if (turmasIds == null || turmasIds.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos uma turma para a matrícula.");
        }

        Discente discente = obterDiscente(discenteId);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("O discente não possui vínculo ativo.");
        }

        MatrizCurricular matriz = obterMatriz(discente.getMatrizCurricularId());
        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular do discente está inativa.");
        }

        List<MatriculaTurma> historico = matriculaDAO.listarPorDiscente(discente.getId());
        List<Turma> turmasSelecionadas = new ArrayList<>();
        List<CompCurricular> componentesSelecionados = new ArrayList<>();
        List<MatriculaTurma> novasMatriculas = new ArrayList<>();
        Set<String> idsTurmas = new HashSet<>();
        Set<String> disciplinasSelecionadas = new HashSet<>();

        for (String turmaId : turmasIds) {
            validarTexto(turmaId, "O identificador da turma");
            if (!idsTurmas.add(turmaId.trim())) {
                throw new IllegalArgumentException("A mesma turma foi informada mais de uma vez.");
            }

            Turma turma = obterTurma(turmaId);
            if (turma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.TEORICA) {
                throw new IllegalArgumentException("A matrícula deve ser feita na turma teórica. A turma prática é vinculada depois.");
            }
            if (turma.getStatus() == StatusTurma.CANCELADA || turma.getStatus() == StatusTurma.CONCLUIDA) {
                throw new IllegalStateException("Não é possível realizar matrícula em uma turma encerrada ou cancelada.");
            }
            if (!turma.temVaga()) {
                throw new IllegalStateException("A turma não possui vagas disponíveis.");
            }
            if (matriculaDAO.buscarPorDiscenteETurma(discente.getId(), turma.getId()).isPresent()) {
                throw new IllegalStateException("O discente já possui matrícula nessa turma.");
            }
            if (!disciplinasSelecionadas.add(turma.getDisciplinaId())) {
                throw new IllegalArgumentException("Não é possível matricular o discente em duas turmas da mesma disciplina neste conjunto.");
            }

            Optional<CompCurricular> componenteEncontrado = matriz.buscarComponente(turma.getDisciplinaId());
            if (componenteEncontrado.isEmpty()) {
                throw new IllegalStateException("A disciplina da turma não pertence à matriz curricular do discente.");
            }

            CompCurricular componente = componenteEncontrado.get();
            validarPreRequisitos(discente, matriz, componente);
            DiarioAvaliacoes diario = obterDiario(turma.getId());

            MatriculaTurma matricula = new MatriculaTurma(
                    discente.getId(), turma.getId(), diario.getSistemaAvaliacao());
            matricula.confirmarMatricula();

            turmasSelecionadas.add(turma);
            componentesSelecionados.add(componente);
            novasMatriculas.add(matricula);
        }

        validarCoRequisitos(matriz, turmasSelecionadas, componentesSelecionados, historico);

        List<Turma> vagasAtualizadas = new ArrayList<>();
        List<MatriculaTurma> matriculasSalvas = new ArrayList<>();

        try {
            for (Turma turma : turmasSelecionadas) {
                turma.reservarVaga();
                turmaDAO.atualizar(turma);
                vagasAtualizadas.add(turma);
            }

            for (MatriculaTurma matricula : novasMatriculas) {
                matriculaDAO.salvar(matricula);
                matriculasSalvas.add(matricula);
            }
        } catch (RuntimeException e) {
            for (MatriculaTurma matricula : matriculasSalvas) {
                try {
                    matriculaDAO.deletar(matricula.getId());
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            for (Turma turma : vagasAtualizadas) {
                try {
                    turma.liberarVaga();
                    turmaDAO.atualizar(turma);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            throw e;
        }

        return List.copyOf(novasMatriculas);
    }

    public void vincularSubTurmaPratica(String matriculaId, String subTurmaId) {
        autorizacaoService.exigirSessaoAtiva();
        MatriculaTurma matricula = obterMatricula(matriculaId);

        if (!matricula.ocupaVaga()) {
            throw new IllegalStateException("A matrícula não está ativa para receber uma subturma prática.");
        }
        if (matricula.getSubTurmaId().isPresent()) {
            throw new IllegalStateException("A matrícula já possui uma subturma prática vinculada.");
        }

        Turma turmaTeorica = obterTurma(matricula.getTurmaId());
        Turma subturma = obterTurma(subTurmaId);
        if (turmaTeorica.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.TEORICA
                || subturma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.PRATICA
                || subturma.getTurmaPaiId().isEmpty()
                || !subturma.getTurmaPaiId().get().equals(turmaTeorica.getId())) {
            throw new IllegalArgumentException("A subturma prática não pertence à turma teórica da matrícula.");
        }
        if (!turmaTeorica.getDisciplinaId().equals(subturma.getDisciplinaId())
                || !turmaTeorica.getPeriodo().equals(subturma.getPeriodo())) {
            throw new IllegalArgumentException("A subturma deve ter a mesma disciplina e período da turma teórica.");
        }
        if (subturma.getStatus() == StatusTurma.CANCELADA || subturma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A subturma prática está encerrada ou cancelada.");
        }
        if (!subturma.temVaga()) {
            throw new IllegalStateException("A subturma prática não possui vagas disponíveis.");
        }

        subturma.reservarVaga();
        turmaDAO.atualizar(subturma);
        matricula.alterarSubTurma(subturma.getId());
        try {
            matriculaDAO.atualizar(matricula);
        } catch (RuntimeException e) {
            try {
                subturma.liberarVaga();
                turmaDAO.atualizar(subturma);
            } catch (RuntimeException erroRollback) {
                e.addSuppressed(erroRollback);
            }
            throw e;
        }
    }

    public void trancarMatricula(String matriculaId) {
        autorizacaoService.exigirSessaoAtiva();
        MatriculaTurma matricula = obterMatricula(matriculaId);

        if (!matricula.ocupaVaga()) {
            throw new IllegalStateException("A matrícula não ocupa uma vaga e não pode ser trancada.");
        }

        List<Turma> turmasLiberadas = new ArrayList<>();
        Turma turma = obterTurma(matricula.getTurmaId());

        Optional<String> subTurmaId = matricula.getSubTurmaId();
        Turma subTurma = null;
        if (subTurmaId.isPresent()) {
            subTurma = obterTurma(subTurmaId.get());
            if (subTurma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.PRATICA
                    || subTurma.getTurmaPaiId().isEmpty()
                    || !subTurma.getTurmaPaiId().get().equals(turma.getId())) {
                throw new IllegalStateException("A subturma vinculada à matrícula está inconsistente.");
            }
        }

        turma.liberarVaga();
        turmaDAO.atualizar(turma);
        turmasLiberadas.add(turma);

        if (subTurma != null) {
            subTurma.liberarVaga();
            try {
                turmaDAO.atualizar(subTurma);
                turmasLiberadas.add(subTurma);
            } catch (RuntimeException e) {
                try {
                    turma.reservarVaga();
                    turmaDAO.atualizar(turma);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
                throw e;
            }
        }

        matricula.trancar();
        try {
            matriculaDAO.atualizar(matricula);
        } catch (RuntimeException e) {
            for (Turma turmaLiberada : turmasLiberadas) {
                try {
                    turmaLiberada.reservarVaga();
                    turmaDAO.atualizar(turmaLiberada);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            throw e;
        }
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
        if (nota instanceof NotaNumerica) {
            RegrasInstitucionais regras = obterRegrasInstitucionais();
            NotaNumerica notaNumerica = (NotaNumerica) nota;
            if (notaNumerica.valor().compareTo(regras.getNotaMaxEscala()) > 0) {
                throw new IllegalArgumentException("A nota não pode ultrapassar a escala máxima institucional.");
            }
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

        encerrarTurmaEFamilia(turma);
    }

    private void encerrarTurmaEFamilia(Turma turma) {
        List<Turma> familia = new ArrayList<>();
        Turma teorica = turma;

        if (turma.getTipoTurma() == com.ssqm.portal.model.enums.TipoTurma.PRATICA) {
            teorica = obterTurma(turma.getTurmaPaiId().orElse(null));
        }

        familia.add(teorica);
        for (Turma outra : turmaDAO.listarTodos()) {
            if (outra.getTurmaPaiId().isPresent()
                    && outra.getTurmaPaiId().get().equals(teorica.getId())) {
                familia.add(outra);
            }
        }

        Map<String, StatusTurma> estadosOriginais = new LinkedHashMap<>();
        for (Turma integrante : familia) {
            estadosOriginais.put(integrante.getId(), integrante.getStatus());
        }

        List<String> atualizadas = new ArrayList<>();
        try {
            for (Turma integrante : familia) {
                if (integrante.getStatus() == StatusTurma.CANCELADA
                        || integrante.getStatus() == StatusTurma.CONCLUIDA) {
                    continue;
                }
                integrante.encerrarTurma();
                turmaDAO.atualizar(integrante);
                atualizadas.add(integrante.getId());
            }
        } catch (RuntimeException erro) {
            for (String id : atualizadas) {
                try {
                    restaurarStatusTurma(id, estadosOriginais.get(id));
                } catch (RuntimeException erroRollback) {
                    erro.addSuppressed(erroRollback);
                }
            }
            throw erro;
        }
    }

    private void restaurarStatusTurma(String turmaId, StatusTurma statusOriginal) {
        Turma atual = obterTurma(turmaId);
        Turma restaurada = Turma.recriar(
                atual.getId(),
                atual.getTurmaPaiId().orElse(null),
                statusOriginal,
                atual.getVagasDisponiveis(),
                atual.getDocentesId(),
                atual.getHorarios(),
                atual.getRegraRecuperacao().orElse(null),
                atual.getTipoTurma(),
                atual.getCodigo(),
                atual.getDisciplinaId(),
                atual.getPeriodo(),
                atual.getVagasTotais());
        turmaDAO.atualizar(restaurada);
    }

    public List<MatriculaTurma> gerarBoletimDiscente(String discenteId) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(discenteId);

        return List.copyOf(matriculaDAO.listarPorDiscente(discente.getId()));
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

        return List.copyOf(historico);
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

    private void validarCoRequisitos(
            MatrizCurricular matriz,
            List<Turma> turmasSelecionadas,
            List<CompCurricular> componentesSelecionados,
            List<MatriculaTurma> historico) {

        for (int i = 0; i < componentesSelecionados.size(); i++) {
            CompCurricular componente = componentesSelecionados.get(i);
            PeriodoLetivo periodo = turmasSelecionadas.get(i).getPeriodo();

            for (CompCurricular coRequisito : matriz.getGrafo().getCoRequisitos(componente)) {
                String disciplinaId = coRequisito.getDisciplinaId();
                if (disciplinaSelecionadaOuAprovada(disciplinaId, periodo, turmasSelecionadas, historico)) {
                    continue;
                }
                throw new IllegalStateException("O discente deve cursar junto ou já ter sido aprovado no co-requisito "
                        + disciplinaId + ". Para matrícula simultânea, informe as duas turmas no mesmo pedido.");
            }
        }
    }

    private boolean disciplinaSelecionadaOuAprovada(
            String disciplinaId,
            PeriodoLetivo periodo,
            List<Turma> turmasSelecionadas,
            List<MatriculaTurma> historico) {

        for (Turma selecionada : turmasSelecionadas) {
            if (selecionada.getDisciplinaId().equals(disciplinaId)
                    && selecionada.getPeriodo().equals(periodo)) {
                return true;
            }
        }

        for (MatriculaTurma anterior : historico) {
            Optional<Turma> turmaAnteriorResultado = turmaDAO.buscarPorId(anterior.getTurmaId());
            if (turmaAnteriorResultado.isEmpty()) {
                continue;
            }
            Turma turmaAnterior = turmaAnteriorResultado.get();
            if (!turmaAnterior.getDisciplinaId().equals(disciplinaId)) {
                continue;
            }
            if (anterior.getSituacao() == SituacaoMatriculaTurma.CONCLUIDA
                    && anterior.getResultado().isPresent()
                    && anterior.getResultado().get().getDesfecho() == DesfechoMatricula.APROVADO) {
                return true;
            }
            if (anterior.ocupaVaga() && turmaAnterior.getPeriodo().equals(periodo)) {
                return true;
            }
        }
        return false;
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
