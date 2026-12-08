package com.ssqm.portal.controller.controllers.tae;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.controller.controllers.tae.GestaoCursosController.DisciplinaRow;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDisciplinaNav;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.service.DisciplinaService;

public class CadastroDisciplinaController implements ControllerRedefinivel<EditarDisciplinaNav> {

    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final DisciplinaService disciplinaService;
    private final DepartamentoDAO departamentoDAO;

    private String disciplinaId;

    public CadastroDisciplinaController(
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            DisciplinaService disciplinaService,
            DepartamentoDAO departamentoDAO) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.disciplinaService = disciplinaService;
        this.departamentoDAO = departamentoDAO;
    }

    @Override
    public void redefinirEstado() {
        disciplinaId = null;
    }

    @Override
    public Class<EditarDisciplinaNav> tipoParametro() {
        return EditarDisciplinaNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDisciplinaNav parametro) {
        redefinirEstado();
        disciplinaId = parametro.disciplinaId();
    }

    public List<DisciplinaRow> listarDisciplinas() {
        List<DisciplinaRow> linhas = new ArrayList<>();
        try {
            for (Disciplina d : disciplinaService.listarCatalogo()) {
                if (!d.isAtivo()) {
                    continue;
                }
                linhas.add(new DisciplinaRow(d.getCodigo(), d.getNome(), d.getCargaHoraria().toHours() + "h"));
            }
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao listar disciplinas", e.getMessage(), e);
        }
        return linhas;
    }

    public boolean cadastrarDisciplina(String codigo, String nome, String cargaHorariaTexto) {
        try {
            if (nome == null || nome.trim().isEmpty()) {
                throw new IllegalArgumentException("Informe o nome da disciplina.");
            }
            if (cargaHorariaTexto == null || cargaHorariaTexto.trim().isEmpty()) {
                throw new IllegalArgumentException("Informe a carga horária em horas.");
            }

            long horas;
            try {
                horas = Long.parseLong(cargaHorariaTexto.trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("A carga horária deve ser um número inteiro de horas.");
            }

            Departamento departamento = departamentoDAO.listarTodos().stream()
                    .filter(Departamento::isAtivo)
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("Nenhum departamento ativo encontrado para vincular a disciplina."));

            AreaConhecimento areaPadrao = new AreaConhecimento("1.01.01.00-1", "Ciências Exatas e Tecnológicas");
            int creditos = Math.max(1, (int) (horas / 15));

            disciplinaService.cadastrarDisciplina(
                    codigo == null ? null : codigo.trim().toUpperCase(),
                    nome.trim(),
                    departamento.getId(),
                    areaPadrao,
                    creditos,
                    Duration.ofHours(horas),
                    "Ementa a ser detalhada.",
                    TipoSistemaAvaliacao.values()[0]);

            exibidor.exibirInfo("Sucesso", "Disciplina cadastrada com sucesso.");
            return true;
        } catch (RuntimeException e) {
            exibidor.exibirErro("Erro ao cadastrar disciplina", e.getMessage(), e);
            return false;
        }
    }

    public boolean removerDisciplina(DisciplinaRow selecionada) {
        if (selecionada == null) {
            exibidor.exibirAviso("Seleção necessária", "Selecione uma disciplina na tabela para remover.");
            return false;
        }
        if (!exibidor.exibirConfirmacao("Inativar Disciplina", "Deseja inativar a disciplina " + selecionada.codigo() + "?")) {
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

    public void voltar() {
        navegadorJanelas.fecharJanela(JanelaDestino.CADASTRO_DISCIPLINA);
    }
}
