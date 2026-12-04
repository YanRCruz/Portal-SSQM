package com.ssqm.portal.dao.mappers;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;
import com.ssqm.portal.util.CsvUtils;

public class DisciplinaMapper implements CsvMapper<Disciplina> {

    public static final String[] CABECALHO = {
        "CODIGO",
        "NOME",
        "DEPARTAMENTO_ID",
        "AREA_CODIGO_CAPES",
        "AREA_NOME",
        "CREDITOS",
        "CARGA_HORARIA",
        "EMENTA_RESUMO",
        "ATIVO",
        "ASSUNTOS",
        "SISTEMA_AVALIACAO"
    };

    @Override
    public String[] paraColunas(Disciplina disciplina) {
        List<String> assuntos = new ArrayList<>();

        for (Assunto assunto : disciplina.getAssuntos()) {
            assuntos.add(
                CsvUtils.juntarCamposInternos(
                    new String[] {
                        Integer.toString(assunto.ordem()),
                        assunto.titulo(),
                        assunto.detalhamento(),
                        assunto.cargaHorariaEstimada().toString()
                    }
                )
            );
        }

        return new String[] {
            disciplina.getCodigo(),
            disciplina.getNome(),
            disciplina.getDepartamentoId(),
            disciplina.getArea().codigoCapes(),
            disciplina.getArea().nome(),
            Integer.toString(disciplina.getCreditos()),
            disciplina.getCargaHoraria().toString(),
            disciplina.getEmentaResumo(),
            Boolean.toString(disciplina.isAtivo()),
            CsvUtils.juntarCamposInternos(assuntos.toArray(new String[0])),
            disciplina.getSistemaAvaliacao().name()
        };
    }

    @Override
    public Disciplina deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException(
                "Registro de disciplina com quantidade de colunas inválida."
            );
        }

        List<Assunto> assuntos = new ArrayList<>();

        for (String registro : CsvUtils.separarCamposInternos(colunas[9])) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 4) {
                throw new IllegalArgumentException(
                    "Registro de assunto inválido na disciplina " + colunas[0] + "."
                );
            }

            assuntos.add(
                new Assunto(
                    Integer.parseInt(dados[0]),
                    dados[1],
                    dados[2],
                    Duration.parse(dados[3])
                )
            );
        }

        return Disciplina.recriar(
            colunas[0],
            booleano(colunas[8]),
            colunas[1],
            colunas[2],
            new AreaConhecimento(colunas[3], colunas[4]),
            Integer.parseInt(colunas[5]),
            Duration.parse(colunas[6]),
            colunas[7],
            assuntos,
            TipoSistemaAvaliacao.valueOf(colunas[10])
        );
    }

    private boolean booleano(String valor) {
        if ("true".equalsIgnoreCase(valor)) {
            return true;
        }
        if ("false".equalsIgnoreCase(valor)) {
            return false;
        }
        throw new IllegalArgumentException("Valor booleano inválido: " + valor);
    }
}