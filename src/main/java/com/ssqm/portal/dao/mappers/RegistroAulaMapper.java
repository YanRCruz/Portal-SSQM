package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.enums.TipoPresenca;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;
import com.ssqm.portal.util.CsvUtils;

public class RegistroAulaMapper implements CsvMapper<RegistroAula> {

    public static final String[] CABECALHO = {
        "ID",
        "TURMA_ID",
        "DATA",
        "BLOCO_CODIGO",
        "BLOCO_INICIO",
        "BLOCO_FIM",
        "BLOCO_QTE_AULAS",
        "CONTEUDO",
        "PRESENCAS"
    };

    @Override
    public String[] paraColunas(RegistroAula registro) {
        String[] presencas = new String[registro.getPresencas().size()];
        int indice = 0;

        for (Map.Entry<String, RegistroPresenca> entrada : registro.getPresencas().entrySet()) {
            RegistroPresenca presenca = entrada.getValue();
            presencas[indice] = CsvUtils.juntarCamposInternos(
                new String[] {
                    entrada.getKey(),
                    String.valueOf(presenca.getQuantidadeFaltas()),
                    presenca.getTipo().name(),
                    textoOuVazio(presenca.getJustificativa())
                }
            );
            indice++;
        }

        BlocoHorario bloco = registro.getBlocoHorario();

        return new String[] {
            registro.getId(),
            registro.getTurmaId(),
            registro.getData().toString(),
            bloco.getCodigo(),
            bloco.getInicio().toString(),
            bloco.getFim().toString(),
            String.valueOf(bloco.getQteAulas()),
            registro.getConteudo(),
            CsvUtils.juntarCamposInternos(presencas)
        };
    }

    @Override
    public RegistroAula deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de aula inválido.");
        }

        Map<String, RegistroPresenca> presencas = new HashMap<>();

        for (String item : CsvUtils.separarCamposInternos(colunas[8])) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);
            if (dados.length != 4) {
                throw new IllegalArgumentException("Registro de presença inválido.");
            }

            String justificativa = dados[3].isEmpty() ? null : dados[3];
            presencas.put(
                dados[0],
                RegistroPresenca.recriar(
                    Integer.parseInt(dados[1]),
                    justificativa,
                    TipoPresenca.valueOf(dados[2])
                )
            );
        }

        BlocoHorario bloco = new BlocoHorario(
            colunas[3],
            LocalTime.parse(colunas[4]),
            LocalTime.parse(colunas[5]),
            Integer.parseInt(colunas[6])
        );

        return RegistroAula.recriar(
            colunas[0],
            presencas,
            colunas[1],
            LocalDate.parse(colunas[2]),
            bloco,
            colunas[7]
        );
    }

    private String textoOuVazio(String valor) {
        return valor == null ? "" : valor;
    }
}