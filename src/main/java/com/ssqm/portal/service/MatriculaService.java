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
