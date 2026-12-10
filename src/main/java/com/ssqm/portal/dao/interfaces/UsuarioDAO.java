package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario, String> {

    Optional<Usuario> buscarPorCpf(String cpf);

    Optional<Usuario> buscarPorEmail(String email);

    List<Usuario> listarAtivos();

    void alterarTrocaSenhaPendente(String cpf, boolean pendente);
}