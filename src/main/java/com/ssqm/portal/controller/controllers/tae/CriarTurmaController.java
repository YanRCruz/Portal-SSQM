package com.ssqm.portal.controller.controllers.tae;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController.TurmaRow;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.DiaSemana;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.service.DisciplinaService;
import com.ssqm.portal.service.TurmaService;

public class CriarTurmaController {

    public record DisciplinaItem(String codigo, String nome) {
        @Override
        public String toString() {
            return codigo;
        }
    }

    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final TurmaService turmaService;
    private final DisciplinaService disciplinaService;

    public CriarTurmaController(
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            TurmaService turmaService,
            DisciplinaService disciplinaService) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.turmaService = turmaService;
        this.disciplinaService = disciplinaService;
    }

    public List<DisciplinaItem> listarDisciplinasAtivas() {
        List<DisciplinaItem> itens = new ArrayList<>();
        try {
            for (Disciplina d : disciplinaService.listarCatalogo()) {
                if (d.isAtivo()) {
                    itens.add(new DisciplinaItem(d.getCodigo(), d.getNome()));
                }
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro", "Não foi possível carregar as disciplinas cadastradas.", e);
        }
        return itens;
    }

    public List<TurmaRow> listarTurmasAtivas() {
        List<TurmaRow> linhas = new ArrayList<>();
        try {
            for (Turma turma : turmaService.listarTodasTurmas()) {
                if (turma.getStatus() == StatusTurma.CANCELADA) {
                    continue;
                }
                String horario = turma.getHorarios().stream()
                        .map(h -> h.diaSemana().name() + " " + h.blocoHorario().inicio() + "-" + h.blocoHorario().fim())
                        .collect(Collectors.joining(", "));
                String vagas = turma.getVagasDisponiveis() + "/" + turma.getVagasTotais();

                linhas.add(new TurmaRow(
                        turma.getId(),
                        turma.getCodigo(),
                        turma.getDisciplinaId(),
                        turma.getPeriodo().formatado(),
                        horario,
                        vagas));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro", "Não foi possível listar as turmas.", e);
        }
        return linhas;
    }

    public boolean criarTurma(
            DisciplinaItem disciplina,
            String codigoTurma,
            String semestreTexto,
            String horarioTexto,
            String vagasTexto) {
        try {
            if (disciplina == null) {
                throw new IllegalArgumentException("Selecione uma disciplina.");
            }
            if (codigoTurma == null || codigoTurma.trim().isEmpty()) {
                throw new IllegalArgumentException("Informe o código da turma (ex: T01).");
            }

            PeriodoLetivo periodo = parsePeriodoFlexivel(semestreTexto);
            Set<HorarioAula> horarios = parseHorariosFlexivel(horarioTexto);
            int vagas = parseVagas(vagasTexto);

            turmaService.criarTurma(
                    TipoTurma.TEORICA,
                    null,
                    codigoTurma.trim().toUpperCase(),
                    disciplina.codigo(),
                    periodo,
                    Set.of(),
                    vagas,
                    horarios,
                    RegraRecuperacao.values()[0]);

            exibidor.exibirInfo("Sucesso", "Turma " + codigoTurma.trim().toUpperCase() + " criada com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao criar turma", e.getMessage(), e);
            return false;
        }
    }

    public boolean removerTurma(TurmaRow selecionada) {
        if (selecionada == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione uma turma na tabela para remover.");
            return false;
        }
        if (!exibidor.exibirConfirmacao("Cancelar Turma", "Deseja cancelar a turma " + selecionada.codigoTurma() + "?")) {
            return false;
        }
        try {
            turmaService.cancelarTurma(selecionada.id());
            exibidor.exibirInfo("Sucesso", "Turma cancelada com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao remover turma", e.getMessage(), e);
            return false;
        }
    }

    public void voltar() {
        navegadorJanelas.fecharJanela(JanelaDestino.CRIAR_TURMA);
    }

    private PeriodoLetivo parsePeriodoFlexivel(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o semestre (ex: 2026.2).");
        }
        String limpo = texto.trim().toUpperCase();
        if (limpo.contains(".") && !limpo.contains("-")) {
            int ponto = limpo.indexOf('.');
            limpo = limpo.substring(0, ponto) + "-" + limpo.substring(ponto + 1);
        }
        return PeriodoLetivo.parsePeriodo(limpo);
    }

    private int parseVagas(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a quantidade de vagas.");
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("A quantidade de vagas deve ser um número inteiro válido.");
        }
    }

    private Set<HorarioAula> parseHorariosFlexivel(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o horário (ex: SEG/QUA 08:00).");
        }

        Set<HorarioAula> resultado = new HashSet<>();
        String[] grupos = texto.trim().toUpperCase().split(",");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("H:mm");

        for (String grupo : grupos) {
            String[] partes = grupo.trim().split("\\s+");
            if (partes.length < 2) {
                throw new IllegalArgumentException("Formato de horário inválido. Use: SEG/QUA 08:00 ou SEG 08:00-10:00.");
            }

            String[] diasStr = partes[0].split("/");
            String horaStr = partes[1];

            LocalTime inicio;
            LocalTime fim;
            try {
                if (horaStr.contains("-")) {
                    String[] horas = horaStr.split("-");
                    inicio = LocalTime.parse(horas[0], fmt);
                    fim = LocalTime.parse(horas[1], fmt);
                } else {
                    inicio = LocalTime.parse(horaStr, fmt);
                    fim = inicio.plusMinutes(100);
                }
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Hora inválida: " + horaStr + ". Use o padrão HH:mm (ex: 08:00).");
            }

            for (String diaToken : diasStr) {
                DiaSemana dia;
                try {
                    dia = DiaSemana.valueOf(diaToken.trim());
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Dia da semana inválido: " + diaToken + ". Use SEG, TER, QUA, QUI, SEX ou SAB.");
                }
                BlocoHorario bloco = new BlocoHorario(dia.name() + "_" + inicio, inicio, fim, 2);
                resultado.add(new HorarioAula(bloco, dia));
            }
        }

        return resultado;
    }
}
