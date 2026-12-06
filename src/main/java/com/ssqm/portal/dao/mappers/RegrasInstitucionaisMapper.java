package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.FaixaConceito;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.util.CsvUtils;
import com.ssqm.portal.util.TimeUtils;

public class RegrasInstitucionaisMapper implements CsvMapper<RegrasInstitucionais> {

    public static final String[] CABECALHO = {
        "ID",
        "FREQUENCIA_MINIMA",
        "NOTA_MAX_ESCALA",
        "MEDIA_APROVACAO_DIRETA",
        "CONCEITO_APROVACAO_DIRETA",
        "MEDIA_APROVACAO_FINAL",
        "CONCEITO_APROVACAO_FINAL",
        "MEDIA_MINIMA_FINAL",
        "CONCEITO_MINIMO_FINAL",
        "MINUTOS_HORA_AULA",
        "QUANTIDADE_UNIDADES",
        "BLOCOS_HORARIO",
        "PERMITE_PROVA_FINAL_CONCEITO",
        "CONVERSAO_CONCEITO_NUM"
    };

    @Override
    public String[] paraColunas(RegrasInstitucionais regras) {
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        return new String[] {
            regras.getId(),
            regras.getFrequenciaMinima().valor().toPlainString(),
            regras.getNotaMaxEscala().toPlainString(),
            regras.getMediaAprovacaoDireta().toPlainString(),
            regras.getConceitoAprovacaoDireta().name(),
            regras.getMediaAprovacaoFinal().toPlainString(),
            regras.getConceitoAprovacaoFinal().name(),
            regras.getMediaMinimaFinal().toPlainString(),
            regras.getConceitoMinimoFinal().name(),
            Integer.toString(regras.getMinutosHoraAula()),
            Integer.toString(regras.getQuantidadeUnidades()),
            serializarBlocos(regras.getBlocosHorario()),
            Boolean.toString(regras.isPermiteProvaFinalConceito()),
            serializarConversao(regras.getConversaoNota())
        };
    }

    @Override
    public RegrasInstitucionais deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de regras institucionais inválido.");
        }

        return RegrasInstitucionais.recriar(
            colunas[0],
            new Percentual(new BigDecimal(colunas[1])),
            new BigDecimal(colunas[2]),
            new BigDecimal(colunas[3]),
            Conceito.valueOf(colunas[4]),
            new BigDecimal(colunas[5]),
            Conceito.valueOf(colunas[6]),
            new BigDecimal(colunas[7]),
            Conceito.valueOf(colunas[8]),
            Integer.parseInt(colunas[9]),
            Integer.parseInt(colunas[10]),
            desserializarBlocos(colunas[11]),
            Boolean.parseBoolean(colunas[12]),
            desserializarConversao(colunas[13])
        );
    }

    private String serializarBlocos(Set<BlocoHorario> blocos) {
        List<String> itens = new ArrayList<>();

        for (BlocoHorario bloco : blocos) {
            String[] dadosBloco = {
                bloco.getCodigo(),
                TimeUtils.formatarHoraIso(bloco.getInicio()),
                TimeUtils.formatarHoraIso(bloco.getFim()),
                Integer.toString(bloco.getQteAulas())
            };

            itens.add(CsvUtils.juntarCamposInternos(dadosBloco));
        }

        return CsvUtils.juntarCamposInternos(itens.toArray(new String[0]));
    }

    private Set<BlocoHorario> desserializarBlocos(String valor) {
        Set<BlocoHorario> blocos = new LinkedHashSet<>();
        String[] itens = CsvUtils.separarCamposInternos(valor);

        for (String item : itens) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);

            if (dados.length != 4) {
                throw new IllegalArgumentException("Bloco horário inválido no CSV.");
            }

            BlocoHorario bloco = new BlocoHorario(
                dados[0],
                TimeUtils.parseHoraIso(dados[1]),
                TimeUtils.parseHoraIso(dados[2]),
                Integer.parseInt(dados[3])
            );

            blocos.add(bloco);
        }

        return blocos;
    }

    private String serializarConversao(ConversaoConceitoNum conversao) {
        List<String> itens = new ArrayList<>();

        String[] dadoMaximo = {
            "MAX",conversao.getNotaMax().toPlainString()
        };

        itens.add(CsvUtils.juntarCamposInternos(dadoMaximo));

        for (FaixaConceito faixa : conversao.getFaixas()) {
            String[] dadosFaixa = {
                faixa.conceito().name(),faixa.notaMinima().toPlainString(),faixa.valorEquivalente().toPlainString()
            };

            itens.add(CsvUtils.juntarCamposInternos(dadosFaixa));
        }

        return CsvUtils.juntarCamposInternos(itens.toArray(new String[0]));
    }

    private ConversaoConceitoNum desserializarConversao(String valor) {
        List<FaixaConceito> faixas = new ArrayList<>();
        BigDecimal notaMax = null;
        String[] itens = CsvUtils.separarCamposInternos(valor);

        for (String item : itens) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);

            if (dados.length == 2 && dados[0].equals("MAX")) {
                notaMax = new BigDecimal(dados[1]);
            } else if (dados.length == 3) {
                FaixaConceito faixa = new FaixaConceito(
                    Conceito.valueOf(dados[0]),
                    new BigDecimal(dados[1]),
                    new BigDecimal(dados[2])
                );

                faixas.add(faixa);
            } else {
                throw new IllegalArgumentException("Faixa de conversão de conceito inválida no CSV.");
            }
        }

        if (notaMax == null) {
            throw new IllegalArgumentException("A escala máxima da conversão não foi informada no CSV.");
        }

        return new ConversaoConceitoNum(faixas, notaMax);
    }
}