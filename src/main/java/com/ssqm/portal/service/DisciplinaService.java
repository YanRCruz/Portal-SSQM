package com.ssqm.portal.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.exception.infrastructure.EntidadeJaCadastradaException;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;

public class DisciplinaService {

    private final DisciplinaDAO disciplinaDAO;
    private final DepartamentoDAO departamentoDAO;
    private final AutorizacaoService autorizacaoService;

    public DisciplinaService( DisciplinaDAO disciplinaDAO,DepartamentoDAO departamentoDAO, 
        AutorizacaoService autorizacaoService) {

        if (disciplinaDAO == null || departamentoDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o serviço de autorização devem ser informados.");
        }
        this.disciplinaDAO = disciplinaDAO;
        this.departamentoDAO = departamentoDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Disciplina cadastrarDisciplina(
            String codigo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            TipoSistemaAvaliacao sistemaAvaliacao) {
        autorizacaoService.exigirSessaoAtiva();
        
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamento deve ser informado.");
        }
        Optional<Departamento> departamentoResultado = departamentoDAO.buscarPorId(departamentoId.trim());
        
        if (departamentoResultado.isEmpty()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        if (!departamentoResultado.get().isAtivo()) {
            throw new IllegalStateException("Não é possível cadastrar disciplina em departamento inativo.");
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        if (disciplinaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new EntidadeJaCadastradaException("Já existe uma disciplina com esse código.");
        }

        Disciplina disciplina = new Disciplina(codigo, nome, departamentoId, area, creditos,
            cargaHoraria, ementaResumo, sistemaAvaliacao);
        disciplinaDAO.salvar(disciplina);
        return disciplina;
    }

    public void atualizarEmenta(String codigo, String novaEmentaResumo) {
        autorizacaoService.exigirSessaoAtiva();

        if (novaEmentaResumo == null) {
            throw new IllegalArgumentException("A ementa deve ser informada.");
        }

        Disciplina atual = obterDisciplina(codigo);
        Disciplina atualizada = Disciplina.recriar(
                atual.getId(),
                atual.isAtivo(),
                atual.getNome(),
                atual.getDepartamentoId(),
                atual.getArea(),
                atual.getCreditos(),
                atual.getCargaHoraria(),
                novaEmentaResumo,
                atual.getAssuntos(),
                atual.getSistemaAvaliacao());

        disciplinaDAO.atualizar(atualizada);
    }

    public void adicionarAssunto(String codigo, Assunto assunto) {
        autorizacaoService.exigirSessaoAtiva();

        if (assunto == null) {
            throw new IllegalArgumentException("O assunto deve ser informado.");
        }
        Disciplina disciplina = obterDisciplina(codigo);

        if (!disciplina.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar a ementa de disciplina inativa.");
        }
        disciplina.addAssunto(assunto);
        disciplinaDAO.atualizar(disciplina);
    }

    public void inativarDisciplina(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);

        if (disciplina.isAtivo()) {
            disciplina.inativar();
            disciplinaDAO.atualizar(disciplina);
        }
    }

    public String obterEmenta(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);
        return disciplina.getEmentaResumo();
    }

    public List<Disciplina> listarCatalogo() {
        autorizacaoService.exigirSessaoAtiva();
        List<Disciplina> catalogo = disciplinaDAO.listarAtivas();
        return new ArrayList<>(catalogo);
    }

    private Disciplina obterDisciplina(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(codigo.trim());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + codigo);
        }
        return resultado.get();
    }
}
