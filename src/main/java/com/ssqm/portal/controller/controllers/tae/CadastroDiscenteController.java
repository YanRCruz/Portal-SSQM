package com.ssqm.portal.controller.controllers.tae;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.service.PapelInstitucionalService;

public class CadastroDiscenteController implements ControllerRedefinivel<EditarDiscenteNav> {

    public record DiscenteLinha(String matricula, String nome, String email) {}

    private final NavegadorJanelas navegadorJanelas;
    private final PapelInstitucionalService papelService;
    private final PapelInstitucionalDAO papelDAO;
    private final UsuarioDAO usuarioDAO;

    private EditarDiscenteNav parametroAtual;

    public CadastroDiscenteController(NavegadorJanelas navegadorJanelas,
                                      PapelInstitucionalService papelService,
                                      PapelInstitucionalDAO papelDAO,
                                      UsuarioDAO usuarioDAO) {
        this.navegadorJanelas = navegadorJanelas;
        this.papelService = papelService;
        this.papelDAO = papelDAO;
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public Class<EditarDiscenteNav> tipoParametro() {
        return EditarDiscenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDiscenteNav parametro) {
        this.parametroAtual = parametro;
    }

    @Override
    public void redefinirEstado() {
        this.parametroAtual = null;
    }

    public List<DiscenteLinha> listar() {
        return papelDAO.listarApenasDiscentes().stream()
                .filter(Discente::isAtivo)
                .map(this::paraLinha)
                .flatMap(Optional::stream)
                .toList();
    }

    public void cadastrar(String matricula, String nome, String email, char[] senha) {
        exigir(matricula, "A matrícula");
        exigir(nome, "O nome");
        exigir(email, "O e-mail");
        if (senha == null || senha.length == 0) {
            throw new IllegalArgumentException("A senha deve ser informada.");
        }
        throw new UnsupportedOperationException(
                "Este formulário não tem CPF, data de nascimento, telefone, endereço, matriz e ingresso.");
    }

    public void remover(DiscenteLinha selecionado) {
        if (selecionado == null) {
            throw new IllegalArgumentException("Selecione um discente para remover.");
        }
        papelService.trancarVinculo(selecionado.matricula());
    }

    public void voltar() {
        navegadorJanelas.fecharJanela(JanelaDestino.CADASTRO_DISCENTE);
    }

    private Optional<DiscenteLinha> paraLinha(Discente d) {
        return usuarioDAO.buscarPorCpf(d.getIdUsuario())
                .map(u -> new DiscenteLinha(
                        d.getNumMatricula(),
                        u.getNomeExibir(),
                        u.getEmail().endereco()));
    }

    private void exigir(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}