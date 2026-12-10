package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.Campus;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.model.valueobjects.Endereco;

public class CampusMapper implements CsvMapper<Campus> {

    public static final String[] CABECALHO = {
        "ID",            
        "CODIGO",        
        "NOME",          
        "TIPO",          
        "CAMPUS_PAI_ID", 
        "CEP",           
        "LOGRADOURO",   
        "NUMERO",        
        "COMPLEMENTO",   
        "CIDADE",        
        "BAIRRO",        
        "UF",            
        "ATIVO"          
    };

    @Override
    public String[] paraColunas(Campus campus) {
        Endereco endereco = campus.getEndereco();
        return new String[] {
            campus.getId(),
            campus.getCodigo(),
            campus.getNome(),
            campus.getTipo().name(),
            campus.getCampusPaiId().orElse(""),
            endereco.cep(),
            endereco.logradouro(),
            endereco.numero(),
            textoOuVazio(endereco.complementoValor()),
            endereco.cidade(),
            endereco.bairro(),
            endereco.uf().name(),
            String.valueOf(campus.isAtivo())
        };
    }

    @Override
    public Campus deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de campus inválido.");
        }

        if (!colunas[0].equals(colunas[1].trim().toUpperCase())) {
            throw new IllegalArgumentException("O ID do campus deve ser igual ao código.");
        }

        Endereco endereco = new Endereco(
            colunas[5],
            colunas[6],
            colunas[7],
            vazioOuNulo(colunas[8]),
            colunas[9],
            colunas[10],
            UF.valueOf(colunas[11])
        );

        return Campus.recriar(
            colunas[0],
            colunas[1],
            colunas[2],
            TipoCampus.valueOf(colunas[3]),
            vazioOuNulo(colunas[4]),
            endereco,
            Boolean.parseBoolean(colunas[12])
        );
    }

    private String textoOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String vazioOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}