package com.ssqm.portal.controller.controllers.tae;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController.DocenteRow;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.service.EstruturaAcademicaService;
import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.UsuarioService;

public class CadastroDocenteController implements ControllerRedefinivel<EditarDocenteNav> {

    public record DepartamentoItem(String id, String nome) {
        @Override
        public String toString() {
            return id + " - " + nome;
        }
    }

    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final PapelInstitucionalService papelInstitucionalService;
    private final UsuarioService usuarioService;
    private final EstruturaAcademicaService estruturaAcademicaService;

    private String docenteId;
    private boolean somenteLeitura;

    public CadastroDocenteController(
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            PapelInstitucionalService papelInstitucionalService,
            UsuarioService usuarioService,
            EstruturaAcademicaService estruturaAcademicaService) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.papelInstitucionalService = papelInstitucionalService;
        this.usuarioService = usuarioService;
        this.estruturaAcademicaService = estruturaAcademicaService;
    }

    @Override
    public void redefinirEstado() {
        docenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDocenteNav> tipoParametro() {
        return EditarDocenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDocenteNav parametro) {
        redefinirEstado();
        docenteId = parametro.docenteId();
        somenteLeitura = parametro.somenteLeitura();
    }

    public List<DepartamentoItem> listarDepartamentosAtivos() {
        List<DepartamentoItem> itens = new ArrayList<>();
        try {
            for (Departamento d : estruturaAcademicaService.listarDepartamentos()) {
                if (d.isAtivo()) {
                    itens.add(new DepartamentoItem(d.getId(), d.getNome()));
                }
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro", "Não foi possível carregar os departamentos.", e);
        }
        return itens;
    }

    public List<DocenteRow> listarDocentes() {
        List<DocenteRow> linhas = new ArrayList<>();
        try {
            for (Docente docente : papelInstitucionalService.listarDocentes()) {
                if (!docente.isAtivo()) {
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
                linhas.add(new DocenteRow(docente.getId(), nome, email));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro", "Não foi possível listar os docentes.", e);
        }
        return linhas;
    }

    public boolean cadastrarDocente(
            String cpfTexto,
            String siapeTexto,
            String nomeCompleto,
            String emailTexto,
            String senhaTexto,
            DepartamentoItem departamento,
            VinculoDocente vinculo,
            Titulacao titulacao) {
        try {
            if (departamento == null) {
                throw new IllegalArgumentException("Selecione um departamento.");
            }
            CPF cpf = new CPF(cpfTexto == null ? "" : cpfTexto.trim());
            Siape siape = new Siape(siapeTexto == null ? "" : siapeTexto.trim());

            if (usuarioService.buscarPorCpf(cpf).isEmpty()) {
                if (senhaTexto == null || senhaTexto.isEmpty()) {
                    throw new IllegalArgumentException("Informe a senha inicial para o novo usuário.");
                }
                Endereco enderecoPadrao = new Endereco(
                        "45030220", "Av. Amazonas", "3150", null, "Vitória da Conquista", "Centro", UF.BA);

                usuarioService.cadastrarUsuario(
                        nomeCompleto == null ? "" : nomeCompleto.trim(),
                        null,
                        LocalDate.of(1985, 1, 1),
                        senhaTexto.toCharArray(),
                        new Email(emailTexto == null ? "" : emailTexto.trim()),
                        cpf,
                        new Telefone("77999999999", true),
                        enderecoPadrao,
                        null);
            }

            papelInstitucionalService.vincularDocente(cpf, siape, departamento.id(), vinculo, titulacao);
            exibidor.exibirInfo("Cadastro realizado", "Docente cadastrado e vinculado com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Falha no cadastro", e.getMessage(), e);
            return false;
        }
    }

    public boolean removerDocente(DocenteRow selecionado) {
        if (selecionado == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione um docente na tabela para remover.");
            return false;
        }
        if (!exibidor.exibirConfirmacao("Remover Docente", "Deseja desligar o docente SIAPE " + selecionado.siape() + "?")) {
            return false;
        }
        try {
            papelInstitucionalService.inativarDocente(selecionado.siape());
            exibidor.exibirInfo("Sucesso", "Docente desligado com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao remover", e.getMessage(), e);
            return false;
        }
    }

    public void voltar() {
        navegadorJanelas.fecharJanela(JanelaDestino.CADASTRO_DOCENTE);
    }
}
