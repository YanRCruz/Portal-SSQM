package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.interfaces.StatusAtividade;
import com.ssqm.portal.util.TimeUtils;

public sealed class PapelInstitucional extends EntidadeRaiz implements StatusAtividade permits Discente, Servidor {

    private final String idUsuario;
    private PerfilAcesso perfil;
    private final LocalDateTime dataInicioVinculo;

    protected PapelInstitucional(String id, String idUsuario, PerfilAcesso perfil, LocalDateTime dataInicioVinculo) {
        super(id);
        this.idUsuario = validarTexto(idUsuario, "idUsuario");
        this.perfil = Objects.requireNonNull(perfil, "O perfil de acesso não pode ser nulo.");
        this.dataInicioVinculo = Objects.requireNonNull(dataInicioVinculo, "A data de início do vínculo não pode ser nula.");
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public LocalDateTime getDataInicioVinculo() {
        return dataInicioVinculo;
    }

    public void alterarPerfilAcesso(PerfilAcesso novoPerfil) {
        perfil = Objects.requireNonNull(novoPerfil, "O perfil não pode ser nulo.");
    }

    public PerfilAcesso getPerfilAcesso() {
        return perfil;
    }

    @Override
    public boolean isAtivo() {
        return !dataInicioVinculo.isAfter(TimeUtils.agora());
    }

    private static String validarTexto(String valor, String nome) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O " + nome + " não pode ser vazio.");
        }
        return valor.trim();
    }
}