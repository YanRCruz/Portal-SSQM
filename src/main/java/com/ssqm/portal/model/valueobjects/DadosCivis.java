package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.*;

public record DadosCivis(Identidade identidade, Sexo sexo, String nomePai, String nomeMae, EstadoCivil estadoCivil, String nacionalidade, String naturalidade) {

    public boolean correspondeAoCpf(CPF cpf){
        return identidade().correspondeAoCpf(cpf);
    }
}
