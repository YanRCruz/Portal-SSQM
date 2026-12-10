package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.ValidadorSenhaUtil;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;
    private final AutorizacaoService autorizacaoService;

    public UsuarioService(UsuarioDAO usuarioDAO, AutorizacaoService autorizacaoService) {
        
        if (usuarioDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o servico de autorizacao devem ser informados.");
        }
        this.usuarioDAO = usuarioDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Usuario cadastrarUsuario(
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            char[] senhaInicial,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {

        autorizacaoService.exigirSessaoAtiva();

        if (cpf == null || email == null) {
            throw new IllegalArgumentException("CPF e e-mail devem ser informados.");
        }
        if (usuarioDAO.buscarPorCpf(cpf.numero()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este CPF.");
        }
        if (usuarioDAO.buscarPorEmail(email.endereco()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este e-mail.");
        }

        if (senhaInicial == null) {
            throw new IllegalArgumentException("A senha inicial deve ser informada.");
        }

        String senhaHash;

        try {
            ValidadorSenhaUtil.validar(senhaInicial);
            senhaHash = SecurityUtil.gerarHash(senhaInicial);
        } finally {
            SecurityUtil.limparSenha(senhaInicial);
        }

        Usuario usuario = new Usuario(
                nomeCompleto,
                nomeSocial,
                dataNascimento,
                senhaHash,
                email,
                cpf,
                telefone,
                endereco,
                dadosCivis);

        usuarioDAO.salvar(usuario);
        return usuario;
    }

    public void atualizarContatos(CPF cpf, Email novoEmail, Telefone novoTelefone, Endereco novoEndereco) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);

        if (novoEmail == null || novoTelefone == null || novoEndereco == null) {
            throw new IllegalArgumentException("E-mail, telefone e endereco devem ser informados.");
        }

        Usuario usuarioAtual = obterUsuario(cpf);
        Optional<Usuario> usuarioComEmail = usuarioDAO.buscarPorEmail(novoEmail.endereco());

        if (usuarioComEmail.isPresent() && !usuarioComEmail.get().getCpf().equals(usuarioAtual.getCpf())) {
            throw new IllegalArgumentException("O e-mail informado ja pertence a outro usuario.");
        }

        String nomeSocial = usuarioAtual.getNomeSocial().orElse(null);
        Usuario usuarioAtualizado = Usuario.recriar(
                usuarioAtual.isAtivo(),
                usuarioAtual.getNomeCompleto(),
                nomeSocial,
                usuarioAtual.getDataNascimento(),
                usuarioAtual.getSenhaHash(),
                novoEmail,
                usuarioAtual.getCpf(),
                novoTelefone,
                novoEndereco,
                usuarioAtual.getDadosCivis());
        usuarioAtualizado.setTrocaSenhaPendente(usuarioAtual.isTrocaSenhaPendente());
        usuarioDAO.atualizar(usuarioAtualizado);
    }

    public void ativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (!usuario.isAtivo()) {
            usuario.ativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public void desativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (usuario.isAtivo()) {
            usuario.inativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public Optional<Usuario> buscarPorCpf(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);
        return usuarioDAO.buscarPorCpf(cpf.numero());
    }

    private Usuario obterUsuario(CPF cpf) {
        Optional<Usuario> resultado = usuarioDAO.buscarPorCpf(cpf.numero());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Usuario nao encontrado para o CPF informado.");
        }
        return resultado.get();
    }

    private void validarCpf(CPF cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
    }
}
