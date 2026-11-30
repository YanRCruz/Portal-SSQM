package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.valueobjects.Siape;

import java.time.LocalDateTime;

public abstract class Servidor extends PapelInstitucional{

    private SituacaoFuncional situacao;
    private Siape siape;

    protected Servidor(String id, String idUsuario, LocalDateTime dataInicioVinculo) {
        super(id, idUsuario, dataInicioVinculo);
    }
    public SituacaoFuncional getSituacaoFuncional() {
        return situacao;
    }

    public Siape getMatriculaSiape() {
        return siape;
    }

    public void registrarFerias(){
        this.situacao = SituacaoFuncional.FERIAS;
    }


}
