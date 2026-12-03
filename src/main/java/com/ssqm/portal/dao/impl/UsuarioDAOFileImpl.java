package com.ssqm.portal.dao.impl;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.dao.mapper.UsuarioMapper;
import com.ssqm.portal.model.entities.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    public synchronized Optional<Usuario> buscarPorEmail(String email) {
        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.getEmail().endereco().equalsIgnoreCase(email)) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    @Override
    public synchronized List<Usuario> listarAtivos() {
        List<Usuario> resultado = new ArrayList<>();
        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.isAtivo()) {
                resultado.add(usuario);
            }
        }
        return resultado;
    }

    private String normalizarCpf(String cpf) {
        if (cpf == null) {
            return "";
        }
        return cpf.replace(".", "").replace("-", "").trim();
    }
}
