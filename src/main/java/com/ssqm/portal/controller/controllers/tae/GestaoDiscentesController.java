package com.ssqm.portal.controller.controllers.tae;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.service.PapelInstitucionalService;

public class GestaoDiscentesController {

    
    public record DiscenteResumo(String matricula, String nome, String email) {}

    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final PapelInstitucionalService papelService;
    private final PapelInstitucionalDAO papelDAO;
    private final UsuarioDAO usuarioDAO;

    public GestaoDiscentesController(NavegadorSubTelas subNavegador,
                                     NavegadorJanelas navegadorJanelas,
                                     ExibidorMensagem exibidor,
                                     PapelInstitucionalService papelService,
                                     PapelInstitucionalDAO papelDAO,
                                     UsuarioDAO usuarioDAO) {
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.papelService = papelService;
        this.papelDAO = papelDAO;
        this.usuarioDAO = usuarioDAO;
    }

    public List<DiscenteResumo> listarTodos() {
        return papelDAO.listarApenasDiscentes().stream()
                .filter(Discente::isAtivo)
                .map(this::paraResumo)
                .flatMap(Optional::stream)
                .toList();
    }

    public List<DiscenteResumo> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return listarTodos();
        }
        String chave = normalizar(termo);
        return listarTodos().stream()
                .filter(d -> normalizar(d.matricula()).contains(chave)
                          || normalizar(d.nome()).contains(chave)
                          || normalizar(d.email()).contains(chave))
                .toList();
    }

    public void abrirCadastro() {
    navegadorJanelas.abrirJanela(JanelaDestino.CADASTRO_DISCENTE, true);
    }

    public void remover(DiscenteResumo selecionado) {
        if (selecionado == null) {
            throw new IllegalArgumentException("Selecione um discente para remover.");
        }
        
        papelService.trancarVinculo(selecionado.matricula());
    }

    private Optional<DiscenteResumo> paraResumo(Discente d) {
        return usuarioDAO.buscarPorCpf(d.getIdUsuario())
                .map(u -> new DiscenteResumo(
                        d.getNumMatricula(),
                        u.getNomeExibir(),
                        u.getEmail().endereco()));
    }

    private String normalizar(String s) {
        if (s == null) return "";
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();
    }

    
}