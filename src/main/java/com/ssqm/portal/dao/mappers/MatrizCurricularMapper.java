package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;
import com.ssqm.portal.util.CsvUtils;
import java.time.Duration;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatrizCurricularMapper implements CsvMapper<MatrizCurricular> {

    public static final String[] CABECALHO = {
        "ID",
        "ATIVO",
        "CURSO_ID",
        "VIGENCIA",
        "EXIGE_TCC",
        "REGIME",
        "PERIODICIDADE",
        "CH",
        "PRAZO_TIPO",
        "PRAZO_VALOR",
        "DURACAO_PADRAO",
        "COMPONENTES",
        "PRE_REQUISITOS",
        "CO_REQUISITOS"
    };

    @Override
    public String[] paraColunas(MatrizCurricular matriz) {
        List<String> componentes = new ArrayList<>();
        List<String> preRequisitos = new ArrayList<>();
        List<String> coRequisitos = new ArrayList<>();

        for (CompCurricular componente : matriz.getGrafo().getVertices()) {
            componentes.add(
                CsvUtils.juntarCamposInternos(
                    new String[] {
                        componente.getDisciplinaId(),
                        componente.getNatureza().name(),
                        String.valueOf(componente.getPeriodoOtimo())
                    }
                )
            );
        }

        for (CompCurricular componente : matriz.getGrafo().getVertices()) {
            for (CompCurricular requisito : matriz.getGrafo().getPreRequisitos(componente)) {
                preRequisitos.add(
                    componente.getDisciplinaId() + "~" + requisito.getDisciplinaId()
                );
            }

            for (CompCurricular requisito : matriz.getGrafo().getCoRequisitos(componente)) {
                if (componente.getDisciplinaId().compareTo(requisito.getDisciplinaId()) < 0) {
                    coRequisitos.add(
                        componente.getDisciplinaId() + "~" + requisito.getDisciplinaId()
                    );
                }
            }
        }

        CargaHoraria carga = matriz.getExigenciaCH();
        PrazoIntegralizacao prazo = matriz.getPrazoMaximo();

        String tipoPrazo = prazo instanceof PrazoAnos ? "ANOS" : "PERIODOS";
        String valorPrazo = prazo instanceof PrazoAnos
            ? ((PrazoAnos) prazo).limiteAnos().toString()
            : String.valueOf(((PrazoPeriodos) prazo).limitePeriodos());
        String periodo = matriz.getVigenciaInicial().getAno()
            + "-"
            + matriz.getVigenciaInicial().getSemestre().getCodigo();

        String[] cargas = {
            carga.chObrigatoria().toString(),
            carga.chOptativa().toString(),
            carga.chEletiva().toString(),
            carga.chAtividadesComplementares().toString(),
            carga.chPraticaProfissional().toString(),
            carga.chEstagioSupervisionado().toString(),
            carga.chExtensao().toString()
        };

        return new String[] {
            matriz.getId(),
            String.valueOf(matriz.isAtivo()),
            matriz.getCursoId(),
            periodo,
            String.valueOf(matriz.isExigeTCC()),
            matriz.getRegime().name(),
            matriz.getPeriodicidade().name(),
            CsvUtils.juntarCamposInternos(cargas),
            tipoPrazo,
            valorPrazo,
            matriz.getDuracaoPadrao().toString(),
            CsvUtils.juntarCamposInternos(componentes.toArray(new String[0])),
            CsvUtils.juntarCamposInternos(preRequisitos.toArray(new String[0])),
            CsvUtils.juntarCamposInternos(coRequisitos.toArray(new String[0]))
        };
    }

    @Override
    public MatrizCurricular deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de matriz curricular inválido.");
        }

        String[] valoresCarga = CsvUtils.separarCamposInternos(colunas[7]);
        if (valoresCarga.length != 7) {
            throw new IllegalArgumentException("Carga horária da matriz inválida.");
        }

        CargaHoraria carga = new CargaHoraria(
            Duration.parse(valoresCarga[0]),
            Duration.parse(valoresCarga[1]),
            Duration.parse(valoresCarga[2]),
            Duration.parse(valoresCarga[3]),
            Duration.parse(valoresCarga[4]),
            Duration.parse(valoresCarga[5]),
            Duration.parse(valoresCarga[6])
        );

        PrazoIntegralizacao prazo;
        if ("ANOS".equals(colunas[8])) {
            prazo = new PrazoAnos(Period.parse(colunas[9]));
        } else if ("PERIODOS".equals(colunas[8])) {
            prazo = new PrazoPeriodos(Integer.parseInt(colunas[9]));
        } else {
            throw new IllegalArgumentException("Tipo de prazo da matriz inválido.");
        }

        GrafoDisciplinas grafo = new GrafoDisciplinas();
        Map<String, CompCurricular> mapa = new HashMap<>();

        for (String item : CsvUtils.separarCamposInternos(colunas[11])) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);
            if (dados.length != 3) {
                throw new IllegalArgumentException("Componente curricular inválido.");
            }

            CompCurricular componente = new CompCurricular(
                colunas[0],
                dados[0],
                NaturezaDisciplina.valueOf(dados[1]),
                Integer.parseInt(dados[2])
            );
            grafo.addComponente(componente);
            mapa.put(dados[0], componente);
        }

        adicionarArestas(colunas[12], mapa, grafo, true);
        adicionarArestas(colunas[13], mapa, grafo, false);

        return MatrizCurricular.recriar(
            colunas[0],
            colunas[2],
            PeriodoLetivo.parsePeriodo(colunas[3]),
            grafo,
            Boolean.parseBoolean(colunas[4]),
            RegimeEnsino.valueOf(colunas[5]),
            Periodicidade.valueOf(colunas[6]),
            carga,
            prazo,
            Period.parse(colunas[10]),
            Boolean.parseBoolean(colunas[1])
        );
    }

    private void adicionarArestas(
        String texto,
        Map<String, CompCurricular> mapa,
        GrafoDisciplinas grafo,
        boolean preRequisito
    ) {
        for (String item : CsvUtils.separarCamposInternos(texto)) {
            if (item.isEmpty()) {
                continue;
            }

            String[] ids = item.split("~", 2);
            if (ids.length != 2 || mapa.get(ids[0]) == null || mapa.get(ids[1]) == null) {
                throw new IllegalArgumentException(
                    "Relação curricular referencia componente inexistente."
                );
            }

            if (preRequisito) {
                grafo.addPreRequisito(mapa.get(ids[0]), mapa.get(ids[1]));
            } else {
                grafo.addCoRequisito(mapa.get(ids[0]), mapa.get(ids[1]));
            }
        }
    }
}