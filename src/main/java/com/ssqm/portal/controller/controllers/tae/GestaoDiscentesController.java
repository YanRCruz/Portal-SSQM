
package com.ssqm.portal.controller.controllers.tae;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;

import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.UsuarioService;

public class GestaoDiscentesController {

    public record DiscenteRow(
            String matricula,
            String nome,
            String email,
            String situacao) {
    }

    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private final PapelInstitucionalService papelInstitucionalService;
    private final UsuarioService usuarioService;

    public GestaoDiscentesController(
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

    public List<DiscenteRow> listarDiscentes(String filtroMatricula) {
        List<DiscenteRow> linhas = new ArrayList<>();

        String termo = filtroMatricula == null
                ? ""
                : filtroMatricula.trim();

        try {
            for (Discente discente : papelInstitucionalService.listarDiscentes()) {

                String matricula = discente.getNumMatricula();

                if (!termo.isEmpty() && !matricula.contains(termo)) {
                    continue;
                }

                String nome = "Usuário não encontrado";
                String email = "-";

                Optional<Usuario> usuarioOpt =
                        usuarioService.buscarPorCpf(new CPF(discente.getIdUsuario()));

                if (usuarioOpt.isPresent()) {
                    Usuario usuario = usuarioOpt.get();

                    nome = usuario.getNomeSocial()
                            .orElse(usuario.getNomeCompleto());

                    email = usuario.getEmail().endereco();
                }

                linhas.add(new DiscenteRow(
                        matricula,
                        nome,
                        email,
                        discente.getSituacao().name()));
            }

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Erro ao listar discentes",
                    "Não foi possível carregar os discentes.",
                    e);
        }

        return linhas;
    }

    public void abrirCadastroDiscente() {
        navegadorJanelas.abrirJanela(
                JanelaDestino.CADASTRO_DISCENTE,
                true);
    }

    public boolean trancarDiscente(DiscenteRow selecionado) {

        if (selecionado == null) {
            exibidor.exibirAviso(
                    "Seleção necessária",
                    "Selecione um discente na tabela.");
            return false;
        }

        boolean confirmado = exibidor.exibirConfirmacao(
                "Trancar vínculo",
                "Deseja realmente trancar o vínculo do discente "
                        + selecionado.matricula()
                        + " (" + selecionado.nome() + ")?");

        if (!confirmado) {
            return false;
        }

        try {
            papelInstitucionalService.trancarVinculo(
                    selecionado.matricula());

            exibidor.exibirInfo(
                    "Sucesso",
                    "Vínculo discente trancado com sucesso.");

            return true;

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Erro ao trancar vínculo",
                    e.getMessage(),
                    e);

            return false;
        }
    }

    public boolean reativarDiscente(DiscenteRow selecionado) {

        if (selecionado == null) {
            exibidor.exibirAviso(
                    "Seleção necessária",
                    "Selecione um discente na tabela.");
            return false;
        }

        boolean confirmado = exibidor.exibirConfirmacao(
                "Reativar vínculo",
                "Deseja reativar o vínculo do discente "
                        + selecionado.matricula()
                        + " (" + selecionado.nome() + ")?");

        if (!confirmado) {
            return false;
        }

        try {
            papelInstitucionalService.reativarVinculo(
                    selecionado.matricula());

            exibidor.exibirInfo(
                    "Sucesso",
                    "Vínculo discente reativado com sucesso.");

            return true;

        } catch (RuntimeException e) {
            exibidor.exibirErro(
                    "Erro ao reativar vínculo",
                    e.getMessage(),
                    e);

            return false;
        }
    }
}
