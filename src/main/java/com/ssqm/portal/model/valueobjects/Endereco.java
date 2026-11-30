package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.UF;

import java.util.Optional;

public record Endereco(String cep, String logradouro, String numero, String complemento,  String cidade, String bairro, UF uf) {
    public String cepFormatado(){
        return cep;
    }

    public String formatado(){
        return "FOEMATAR";/////////////////////////////////////////////////////////
    }

    public Optional<String> getComplemento(){
        return Optional.ofNullable(complemento);
    }
}
