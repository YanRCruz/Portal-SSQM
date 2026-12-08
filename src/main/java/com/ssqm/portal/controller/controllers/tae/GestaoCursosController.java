package com.ssqm.portal.controller.controllers.tae;

import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.service.DisciplinaService;

public class GestaoCursosController {

    public record DisciplinaRow(String codigo, String nome, String cargaHoraria) {}

    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final DisciplinaService disciplinaService;

    public GestaoCursosController(
            NavegadorSubTelas navegadorSubTelas,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            DisciplinaService disciplinaService) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.disciplinaService = disciplinaService;
    }

    public List<DisciplinaRow> listarDisciplinas(String filtro) {
        List<DisciplinaRow> linhas = new ArrayList<>();
        String termo = filtro == null ? "" : filtro.trim().toLowerCase();

        try {
            for (Disciplina d : disciplinaService.listarCatalogo()) {
                if (!d.isAtivo()) {
                    continue;
                }
                if (!termo.isEmpty()
                        && !d.getCodigo().toLowerCase().contains(termo)
                        && !d.getNome().toLowerCase().contains(termo)) {
                    continue;
                }
                String ch = d.getCargaHoraria().toHours() + "h";
                linhas.add(new DisciplinaRow(d.getCodigo(), d.getNome(), ch));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao listar disciplinas", "Não foi possível carregar o catálogo de disciplinas.", e);
        }

        return linhas;
    }

    public void abrirCadastroDisciplina(Runnable aoFechar) {
        navegadorJanelas.abrirJanela(JanelaDestino.CADASTRO_DISCIPLINA, true);
        if (aoFechar != null) {
            aoFechar.run();
        }
    }

    public boolean removerDisciplina(DisciplinaRow selecionada) {
        if (selecionada == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione uma disciplina na tabela para remover.");
            return false;
        }

        boolean confirmado = exibidor.exibirConfirmacao(
                "Inativar Disciplina",
                "Deseja realmente inativar a disciplina " + selecionada.codigo() + " - " + selecionada.nome() + "?");
        if (!confirmado) {
            return false;
        }

        try {
            disciplinaService.inativarDisciplina(selecionada.codigo());
            exibidor.exibirInfo("Sucesso", "Disciplina inativada com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao remover disciplina", e.getMessage(), e);
            return false;
        }
    }
}