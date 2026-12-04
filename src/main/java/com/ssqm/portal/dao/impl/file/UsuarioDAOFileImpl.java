package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.dao.mappers.UsuarioMapper;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;

public class UsuarioDAOFileImpl extends GenericDAOFileImpl<Usuario> implements UsuarioDAO {

    public UsuarioDAOFileImpl() {
        super("usuarios.csv", UsuarioMapper.CABECALHO, new UsuarioMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Usuario usuario) {
        return normalizarCpf(usuario.getCpf().numero());
    }

    @Override
    public Optional<Usuario> buscarPorCpf(String cpf) {
        return buscarPorId(normalizarCpf(cpf));
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }

        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.getEmail().endereco().equalsIgnoreCase(email.trim())) {
                return Optional.of(usuario);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Usuario> listarAtivos() {
        List<Usuario> ativos = new ArrayList<>();
        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.isAtivo()) {
                ativos.add(usuario);
            }
        }
        return ativos;
    }

    private String normalizarCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) return "";
        return new CPF(cpf).numero();
    }
}