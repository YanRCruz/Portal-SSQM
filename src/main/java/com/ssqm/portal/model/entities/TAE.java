package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.Cargo;

import java.time.LocalDateTime;
import java.util.Optional;

public class TAE extends Servidor{

    private Cargo cargo;
    private String setorId;
    private String cursoVinculadoId;

    public TAE(String id, String idUsuario, LocalDateTime dataInicioVinculo, Cargo cargo, String setorId, String cursoVinculadoId) {
        super(id, idUsuario, dataInicioVinculo);
        this.cargo = cargo;
        this.setorId = setorId;
        this.cursoVinculadoId = cursoVinculadoId;
    }

    public TAE recriar(String id, String idUsuario, LocalDateTime dataInicioVinculo, Cargo cargo, String setorId, String cursoVinculadoId){
        return new TAE(id, idUsuario, dataInicioVinculo, cargo, setorId, cursoVinculadoId);
    }

    public void alocarEm(String cursoId){
        this.cursoVinculadoId = cursoId;
    }

    public void desalocar(){
        this.cursoVinculadoId = "";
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
}
