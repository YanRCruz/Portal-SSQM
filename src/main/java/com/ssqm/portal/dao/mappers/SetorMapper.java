package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.Setor;
import com.ssqm.portal.model.enums.TipoSetor;

public class SetorMapper implements CsvMapper<Setor> {

    public static final String[] CABECALHO = {"ID", "CAMPUS_ID", "TIPO_SETOR"};

    @Override
    public String[] paraColunas(Setor setor) {
        return new String[] {
            setor.getId(),
            setor.getCampusId(),
            setor.getTipoSetor().name()
        };
    }

    @Override
    public Setor deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de setor inválido.");
        }
        return Setor.recriar(
            colunas[0],
            colunas[1],
            TipoSetor.valueOf(colunas[2])
        );
    }
}
