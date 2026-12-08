package com.ssqm.portal.controller.controllers.tae;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.service.TurmaService;

public class OfertaTurmasController {

    public record TurmaRow(
            String id,
            String codigoTurma,
            String codigoDisciplina,
            String semestre,
            String horario,
            String vagas) {}

    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final TurmaService turmaService;

    public OfertaTurmasController(
            NavegadorSubTelas navegadorSubTelas,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            TurmaService turmaService) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.turmaService = turmaService;
    }

    public List<TurmaRow> listarTurmas(String filtro) {
        List<TurmaRow> linhas = new ArrayList<>();
        String termo = filtro == null ? "" : filtro.trim().toLowerCase();

        try {
            for (Turma turma : turmaService.listarTodasTurmas()) {
                if (turma.getStatus() == StatusTurma.CANCELADA) {
                    continue;
                }

                String codTurma = turma.getCodigo();
                String codDisc = turma.getDisciplinaId();

                if (!termo.isEmpty()
                        && !codTurma.toLowerCase().contains(termo)
                        && !codDisc.toLowerCase().contains(termo)) {
                    continue;
                }

                String semestre = turma.getPeriodo().toString();
                String horario = turma.getHorarios().stream()
                        .map(Object::toString)
                        .collect(Collectors.joining(", "));
                String vagas = turma.getVagasDisponiveis() + "/" + turma.getVagasTotais();

                linhas.add(new TurmaRow(turma.getId(), codTurma, codDisc, semestre, horario, vagas));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao listar turmas", "Não foi possível carregar as turmas ofertadas.", e);
        }

        return linhas;
    }

    public void abrirCriarTurmas(Runnable aoFechar) {
        navegadorJanelas.abrirJanela(JanelaDestino.CRIAR_TURMA, true);
        if (aoFechar != null) {
            aoFechar.run();
        }
    }

    public boolean cancelarTurma(TurmaRow selecionada) {
        if (selecionada == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione uma turma na tabela para cancelar/remover.");
            return false;
        }

        boolean confirmado = exibidor.exibirConfirmacao(
                "Cancelar Turma",
                "Deseja realmente cancelar a turma " + selecionada.codigoTurma() + " (" + selecionada.codigoDisciplina() + ")?");
        if (!confirmado) {
            return false;
        }

        try {
            turmaService.cancelarTurma(selecionada.id());
            exibidor.exibirInfo("Sucesso", "Turma cancelada com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao cancelar turma", e.getMessage(), e);
            return false;
        }
    }
}