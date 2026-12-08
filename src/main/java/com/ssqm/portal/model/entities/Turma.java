package com.ssqm.portal.model.entities;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class Turma extends EntidadeRaiz {

    private final TipoTurma tipoTurma;
    private final String turmaPaiId;
    private final String codigo;
    private final String disciplinaId;
    private final PeriodoLetivo periodo;
    private final Set<String> docentesId;
    private int vagasDisponiveis;
    private int vagasTotais;
    private final Set<HorarioAula> horarios;
    private StatusTurma status;
    private final RegraRecuperacao regraRecuperacao;

    private Turma(
            String id,
            TipoTurma tipoTurma,
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasDisponiveis,
            int vagasTotais,
            Set<HorarioAula> horarios,
            StatusTurma status,
            RegraRecuperacao regraRecuperacao,
            boolean restauracao) {
        super(id);
        if (tipoTurma == null || codigo == null || disciplinaId == null
                || periodo == null || docentesId == null || horarios == null || status == null) {
            throw new IllegalArgumentException("Os dados da turma não podem ser nulos.");
        }
        validarCodigo(codigo);
        if (disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina da turma deve ser informada.");
        }
        validarVagas(vagasTotais);
        if (vagasDisponiveis < 0 || vagasDisponiveis > vagasTotais) {
            throw new IllegalArgumentException("As vagas disponíveis devem estar entre zero e o total de vagas.");
        }
        if (horarios.isEmpty()) {
            throw new IllegalArgumentException("A turma deve possuir pelo menos um horário.");
        }
        for (String docenteId : docentesId) {
            if (docenteId == null || docenteId.trim().isEmpty()) {
                throw new IllegalArgumentException("A lista de docentes contém identificador inválido.");
            }
        }
        for (HorarioAula horario : horarios) {
            if (horario == null) {
                throw new IllegalArgumentException("A lista de horários contém valor nulo.");
            }
        }
        if (tipoTurma == TipoTurma.PRATICA) {
            if (turmaPaiId == null || turmaPaiId.trim().isEmpty() || regraRecuperacao != null) {
                throw new IllegalArgumentException("Turma prática exige turma-pai e não pode possuir regra de recuperação.");
            }
        } else if (tipoTurma == TipoTurma.TEORICA) {
            if (turmaPaiId != null && !turmaPaiId.trim().isEmpty()) {
                throw new IllegalArgumentException("Turma teórica não pode possuir turma-pai.");
            }
            if (regraRecuperacao == null) {
                throw new IllegalArgumentException("Turma teórica deve possuir regra de recuperação.");
            }
        }

        this.tipoTurma = tipoTurma;
        this.turmaPaiId = tipoTurma == TipoTurma.PRATICA ? turmaPaiId.trim() : null;
        this.codigo = codigo.trim().toUpperCase();
        this.disciplinaId = disciplinaId.trim();
        this.periodo = periodo;
        this.docentesId = new HashSet<>(docentesId);
        this.vagasDisponiveis = vagasDisponiveis;
        this.vagasTotais = vagasTotais;
        this.horarios = new HashSet<>(horarios);
        this.status = status;
        this.regraRecuperacao = regraRecuperacao;
    }

    public static Turma criarPratica(
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios) {
        if (turmaPaiId == null || turmaPaiId.trim().isEmpty()) {
            throw new IllegalArgumentException("Turma prática deve informar turmaPaiId.");
        }
        validarVagas(vagasTotais);
        validarCodigo(codigo);
        return new Turma(
                UUID.randomUUID().toString(),
                TipoTurma.PRATICA,
                turmaPaiId.trim(),
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasTotais,
                vagasTotais,
                horarios,
                StatusTurma.ABERTA,
                null,
                false);
    }

    public static Turma criarTeorica(
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao) {
        validarVagas(vagasTotais);
        validarCodigo(codigo);
        if (regraRecuperacao == null) {
            throw new IllegalArgumentException("Turma teórica deve informar regra de recuperação.");
        }
        return new Turma(
                UUID.randomUUID().toString(),
                TipoTurma.TEORICA,
                null,
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasTotais,
                vagasTotais,
                horarios,
                StatusTurma.ABERTA,
                regraRecuperacao,
                false);
    }

    public static Turma recriar(
            String id,
            String turmaPaiId,
            StatusTurma status,
            int vagasDisponiveis,
            Set<String> docentesId,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao,
            TipoTurma tipoTurma,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            int vagasTotais) {
        return new Turma(
                id,
                tipoTurma,
                turmaPaiId,
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasDisponiveis,
                vagasTotais,
                horarios,
                status,
                regraRecuperacao,
                true);
    }

    public TipoTurma getTipoTurma() {
        return tipoTurma;
    }

    public Optional<String> getTurmaPaiId() {
        return Optional.ofNullable(turmaPaiId);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public PeriodoLetivo getPeriodo() {
        return periodo;
    }

    public Set<String> getDocentesId() {
        return Set.copyOf(docentesId);
    }

    public int getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public int getVagasTotais() {
        return vagasTotais;
    }

    public Set<HorarioAula> getHorarios() {
        return Set.copyOf(horarios);
    }

    public StatusTurma getStatus() {
        return status;
    }

    public Optional<RegraRecuperacao> getRegraRecuperacao() {
        return Optional.ofNullable(regraRecuperacao);
    }

    public void alterarVagasTotais(int novoTotal) {
        validarVagas(novoTotal);
        int ocupadas = vagasTotais - vagasDisponiveis;
        if (novoTotal <= ocupadas) {
            throw new IllegalArgumentException("O novo total deve ser maior que as vagas ocupadas.");
        }
        vagasTotais = novoTotal;
        vagasDisponiveis = novoTotal - ocupadas;
    }

    public void removerHorario(HorarioAula horario) {
        horarios.remove(horario);
    }

    public void adicionarHorario(HorarioAula horario) {
        if (horario == null) {
            throw new IllegalArgumentException("O horário não pode ser nulo.");
        }
        horarios.add(horario);
    }

    public void liberarVaga() {
        if (vagasDisponiveis < vagasTotais) {
            vagasDisponiveis++;
        }
    }

    public void reservarVaga() {
        if (!temVaga()) {
            throw new IllegalStateException("Não há vaga disponível.");
        }
        vagasDisponiveis--;
    }

    public boolean temVaga() {
        return vagasDisponiveis > 0;
    }

    public void removerDocente(String docenteId) {
        docentesId.remove(docenteId);
    }

    public void adicionarDocente(String docenteId) {
        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docenteId não pode ser vazio.");
        }
        docentesId.add(docenteId.trim());
    }

    public boolean isTurmaPratica() {
        return tipoTurma == TipoTurma.PRATICA;
    }

    public void iniciarTurma() {
        status = StatusTurma.ANDAMENTO;
    }

    public void cancelarTurma() {
        status = StatusTurma.CANCELADA;
    }

    public void encerrarTurma() {
        status = StatusTurma.CONCLUIDA;
    }

    private static void validarVagas(int vagas) {
        if (vagas <= 0) {
            throw new IllegalArgumentException("A quantidade total de vagas deve ser positiva.");
        }
    }

    private static void validarCodigo(String codigo) {
        if (codigo == null || !codigo.trim().toUpperCase().matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código da turma deve ter de 2 a 10 caracteres alfanuméricos.");
        }
    }
}