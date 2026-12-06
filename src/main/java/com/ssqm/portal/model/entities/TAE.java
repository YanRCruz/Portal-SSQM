package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Optional;

import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public non-sealed class TAE extends Servidor {

    private final Cargo cargo;
    private final String setorId;
    private String cursoVinculadoId;

    public TAE(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId) {
        this(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                cargo,
                setorId,
                null,
                PerfilAcesso.COMUM,
                false);
    }

    private TAE(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId,
            String cursoVinculadoId,
            PerfilAcesso perfil,
            boolean restauracao) {
        super(idUsuario, perfil, dataInicioVinculo, siape, situacaoFuncional);
        if (cargo == null || setorId == null || setorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados do TAE não podem ser nulos.");
        }
        this.cargo = cargo;
        this.setorId = setorId.trim();
        this.cursoVinculadoId = cursoVinculadoId == null || cursoVinculadoId.trim().isEmpty()? null : cursoVinculadoId.trim();
    }

    public static TAE recriar(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId,
            String cursoVinculadoId,
            PerfilAcesso perfil) {
        if (idUsuario == null
                || dataInicioVinculo == null
                || siape == null
                || situacaoFuncional == null
                || cargo == null
                || setorId == null
                || perfil == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new TAE(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                cargo,
                setorId,
                cursoVinculadoId,
                perfil,
                true);
    }

    public void alocarEm(String cursoId) {
        if (cursoId == null || cursoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O cursoId não pode ser vazio.");
        }
        cursoVinculadoId = cursoId.trim();
    }

    public void desalocar() {
        cursoVinculadoId = null;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public String getSetorId() {
        return setorId;
    }

    public Optional<String> getCursoVinculadoId() {
        return Optional.ofNullable(cursoVinculadoId);
    }

    @Override
    public UnidadeReferencia getUnidadeRef() {
        return new UnidadeReferencia(EscopoGestao.SETOR, setorId);
    }
}