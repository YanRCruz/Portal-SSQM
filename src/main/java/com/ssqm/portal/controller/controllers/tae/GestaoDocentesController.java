package com.ssqm.portal.controller.controllers.tae;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.UsuarioService;

public class GestaoDocentesController {

    public record DocenteRow(String siape, String nome, String email) {}

    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final PapelInstitucionalService papelInstitucionalService;
    private final UsuarioService usuarioService;

    public GestaoDocentesController(
            NavegadorSubTelas navegadorSubTelas,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            PapelInstitucionalService papelInstitucionalService,
            UsuarioService usuarioService) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.papelInstitucionalService = papelInstitucionalService;
        this.usuarioService = usuarioService;
    }

    public List<DocenteRow> listarDocentes(String filtroSiape) {
        List<DocenteRow> linhas = new ArrayList<>();
        String termo = filtroSiape == null ? "" : filtroSiape.trim();

        try {
            for (Docente docente : papelInstitucionalService.listarDocentes()) {
                if (!docente.isAtivo()) {
                    continue;
                }
                String siape = docente.getId();
                if (!termo.isEmpty() && !siape.contains(termo)) {
                    continue;
                }

                String nome = "Usuário não encontrado";
                String email = "-";
                Optional<Usuario> usuarioOpt = usuarioService.buscarPorCpf(new CPF(docente.getIdUsuario()));
                if (usuarioOpt.isPresent()) {
                    Usuario u = usuarioOpt.get();
                    nome = u.getNomeSocial().orElse(u.getNomeCompleto());
                    email = u.getEmail().endereco();
                }

                linhas.add(new DocenteRow(siape, nome, email));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao listar docentes", "Não foi possível carregar os docentes.", e);
        }

        return linhas;
    }

    public void abrirCadastroDocente(Runnable aoFechar) {
        navegadorJanelas.abrirJanela(JanelaDestino.CADASTRO_DOCENTE,true);
        if (aoFechar != null) {
            aoFechar.run();
        }
    }

    public boolean removerDocente(DocenteRow selecionado) {
        if (selecionado == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione um docente na tabela para remover.");
            return false;
        }

        boolean confirmado = exibidor.exibirConfirmacao(
                "Remover Docente",
                "Deseja realmente inativar o vínculo do docente SIAPE " + selecionado.siape() + " (" + selecionado.nome() + ")?");
        if (!confirmado) {
            return false;
        }

        try {
            papelInstitucionalService.inativarDocente(selecionado.siape());
            exibidor.exibirInfo("Sucesso", "Vínculo docente removido com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao remover", e.getMessage(), e);
            return false;
        }
    }
}