package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.interfaces.StatusAtividade;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public abstract sealed class Servidor extends PapelInstitucional implements StatusAtividade permits Docente, TAE {

    private SituacaoFuncional situacao;
    private final Siape siape;

    protected Servidor(
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            Siape matriculaSiape,
            SituacaoFuncional situacaoFuncional) {
        super(matriculaSiape.valor(), idUsuario, perfil, dataInicioVinculo);
        this.siape = Objects.requireNonNull(matriculaSiape, "O SIAPE não pode ser nulo.");
        this.situacao = Objects.requireNonNull(situacaoFuncional, "A situação funcional não pode ser nula.");
    }

    public SituacaoFuncional getSituacaoFuncional() {
        return situacao;
    }

    public Siape getMatriculaSiape() {
        return siape;
    }

    public abstract UnidadeReferencia getUnidadeRef();

    public void registrarFerias() {
        situacao = SituacaoFuncional.FERIAS;
    }

    public void concederLicenca() {
        situacao = SituacaoFuncional.LICENCA;
    }

    public void afastar() {
        situacao = SituacaoFuncional.AFASTADO;
    }

    public void reativar() {
        situacao = SituacaoFuncional.ATIVO;
    }

    public void desligar() {
        situacao = SituacaoFuncional.DESLIGADO;
    }

    @Override
    public boolean isAtivo() {
        return situacao.isVinculoAtivo();
    }

    public CPF getSiape() {
        throw new UnsupportedOperationException("Unimplemented method 'getSiape'");
    }
}