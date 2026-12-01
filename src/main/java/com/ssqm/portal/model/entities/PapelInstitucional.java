package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.interfaces.StatusAtividade;

import java.time.LocalDateTime;
import java.util.List;

public class PapelInstitucional extends EntidadeRaiz implements StatusAtividade {
    private String idUsuario;
    private LocalDateTime dataInicioVinculo;
    private PerfilAcesso perfis;

    public PapelInstitucional(String id, String idUsuario, LocalDateTime dataInicioVinculo) {
        super(id);
        this.idUsuario = idUsuario;
        this.dataInicioVinculo = dataInicioVinculo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public LocalDateTime getDataInicioVinculo() {
        return dataInicioVinculo;
    }

    @Override
    public boolean isAtivo() {
        return false;////////////////////////////////////////
    }
}
