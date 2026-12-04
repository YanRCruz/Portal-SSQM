package com.ssqm.portal.dao.mappers;

import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.util.CsvUtils;

public class DepartamentoMapper implements CsvMapper<Departamento> {

    public static final String[] CABECALHO = {
        "ID",
        "CODIGO",
        "NOME",
        "CAMPUS_ID",
        "AREAS",
        "ATIVO"
    };

    @Override
    public String[] paraColunas(Departamento departamento) {
        String[] areas = new String[departamento.getAreas().size()];
        int indice = 0;

        for (AreaConhecimento area : departamento.getAreas()) {
            areas[indice] = CsvUtils.juntarCamposInternos(
                new String[] { area.getCodigoCapes(), area.getNome() }
            );
            indice++;
        }

        return new String[] {
            departamento.getId(),
            departamento.getCodigo(),
            departamento.getNome(),
            departamento.getCampusId(),
            CsvUtils.juntarCamposInternos(areas),
            String.valueOf(departamento.isAtivo())
        };
    }

    @Override
    public Departamento deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de departamento inválido.");
        }

        String idEsperado = colunas[3].trim().toUpperCase()
            + "_Departamento_"
            + colunas[1].trim().toUpperCase();

        if (!colunas[0].equals(idEsperado)) {
            throw new IllegalArgumentException("ID de departamento incompatível com campus e código.");
        }

        Set<AreaConhecimento> areas = new HashSet<>();
        for (String registro : CsvUtils.separarCamposInternos(colunas[4])) {
            if (registro.isEmpty()) {
                continue;
            }
            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 2) {
                throw new IllegalArgumentException("Área de conhecimento inválida.");
            }
            areas.add(new AreaConhecimento(dados[0], dados[1]));
        }

        return Departamento.recriar(
            colunas[0],
            colunas[1],
            colunas[2],
            areas,
            colunas[3],
            Boolean.parseBoolean(colunas[5])
        );
    }
}