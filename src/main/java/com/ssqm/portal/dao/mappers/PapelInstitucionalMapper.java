package com.ssqm.portal.dao.mappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.HabilitacaoArea;
import com.ssqm.portal.model.entities.HabilitacaoDisciplina;
import com.ssqm.portal.model.entities.HabilitacaoDocente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.FormaIngresso;
import com.ssqm.portal.model.enums.ModalidadeIngresso;
import com.ssqm.portal.model.enums.NivelEscolaridade;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.enums.SituacaoENADE;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.TipoAproveitamentoCH;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.valueobjects.AproveitamentoCH;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Ingresso;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.RegistroConclusao;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.util.CsvUtils;

public class PapelInstitucionalMapper implements CsvMapper<PapelInstitucional> {

    public static final String[] CABECALHO = {
        "TIPO",
        "ID",
        "USUARIO_ID",
        "PERFIL",
        "DATA_INICIO",
        "SITUACAO_FUNCIONAL",
        "SIAPE",
        "DOCENTE_VINCULO",
        "DOCENTE_TITULACAO",
        "DEPARTAMENTO_ID",
        "HABILITACOES",
        "TAE_CARGO",
        "TAE_SETOR_ID",
        "TAE_CURSO_ID",
        "DISCENTE_PERIODO_SAIDA",
        "DISCENTE_ATIVIDADES",
        "DISCENTE_SITUACAO",
        "DISCENTE_CONCLUSAO",
        "INGRESSO_FORMA",
        "INGRESSO_MODALIDADE",
        "INGRESSO_PERIODO",
        "INGRESSO_INSTITUICAO",
        "INGRESSO_ESCOLARIDADE",
        "MATRIZ_CURRICULAR_ID"
    };

    @Override
    public String[] paraColunas(PapelInstitucional papel) {
        String[] colunas = new String[CABECALHO.length];
        for (int i = 0; i < colunas.length; i++) {
            colunas[i] = "";
        }

        colunas[1] = papel.getId();
        colunas[2] = papel.getIdUsuario();
        colunas[3] = papel.getPerfilAcesso().name();
        colunas[4] = papel.getDataInicioVinculo().toString();

        if (papel instanceof TAE) {
            preencherTAE(colunas, (TAE) papel);
        } else if (papel instanceof Docente) {
            preencherDocente(colunas, (Docente) papel);
        } else if (papel instanceof Discente) {
            preencherDiscente(colunas, (Discente) papel);
        } else {
            throw new IllegalArgumentException("Tipo de papel institucional não suportado.");
        }

        return colunas;
    }

    private void preencherTAE(String[] colunas, TAE tae) {
        colunas[0] = "TAE";
        colunas[5] = tae.getSituacaoFuncional().name();
        colunas[6] = tae.getMatriculaSiape().valor();
        colunas[11] = tae.getCargo().name();
        colunas[12] = tae.getSetorId();
        colunas[13] = tae.getCursoVinculadoId().orElse("");
    }

    private void preencherDocente(String[] colunas, Docente docente) {
        colunas[0] = "DOCENTE";
        colunas[5] = docente.getSituacaoFuncional().name();
        colunas[6] = docente.getMatriculaSiape().valor();
        colunas[7] = docente.getVinculo().name();
        colunas[8] = docente.getTitulacao().name();
        colunas[9] = valorOuVazio(docente.getDepartamentoId());
        colunas[10] = codificarHabilitacoes(docente.getIdUsuario(), docente.getHabilitacoes());
    }

    private void preencherDiscente(String[] colunas, Discente discente) {
        colunas[0] = "DISCENTE";
        if (discente.getPeriodoSaida().isPresent()) {
            colunas[14] = formatarPeriodo(discente.getPeriodoSaida().get());
        }
        colunas[15] = codificarAtividades(discente.getAtividadesExtras());
        colunas[16] = discente.getSituacao().name();
        colunas[17] = codificarConclusao(discente.getConclusao().orElse(null));

        Ingresso ingresso = discente.getIngresso();
        colunas[18] = ingresso.forma().name();
        colunas[19] = ingresso.modalidadeIngresso().name();
        colunas[20] = formatarPeriodo(ingresso.periodoIngresso());
        colunas[21] = valorOuVazio(ingresso.instituicaoOrigem());
        colunas[22] = ingresso.escolaridadeAnterior().name();
        colunas[23] = discente.getMatrizCurricularId();
    }

    @Override
    public PapelInstitucional deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de papel institucional inválido.");
        }

        String id = colunas[1];
        String usuarioId = colunas[2];
        PerfilAcesso perfil = PerfilAcesso.valueOf(colunas[3]);
        LocalDateTime inicio = LocalDateTime.parse(colunas[4]);

        if ("TAE".equals(colunas[0])) {
            if (!id.equals(colunas[6])) {
                throw new IllegalArgumentException(
                    "O ID persistido de TAE deve corresponder ao SIAPE."
                );
            }
            return TAE.recriar(
                usuarioId,
                inicio,
                new Siape(colunas[6]),
                SituacaoFuncional.valueOf(colunas[5]),
                Cargo.valueOf(colunas[11]),
                colunas[12],
                valorOuNulo(colunas[13]),
                perfil
            );
        }

        if ("DOCENTE".equals(colunas[0])) {
            if (!id.equals(colunas[6])) {
                throw new IllegalArgumentException(
                    "O ID persistido de docente deve corresponder ao SIAPE."
                );
            }
            return Docente.recriar(
                usuarioId,
                inicio,
                new Siape(colunas[6]),
                SituacaoFuncional.valueOf(colunas[5]),
                VinculoDocente.valueOf(colunas[7]),
                Titulacao.valueOf(colunas[8]),
                valorOuNulo(colunas[9]),
                decodificarHabilitacoes(usuarioId, colunas[10]),
                perfil
            );
        }

        if ("DISCENTE".equals(colunas[0])) {
            return recriarDiscente(colunas, id, usuarioId, perfil, inicio);
        }

        throw new IllegalArgumentException("Tipo de papel institucional desconhecido: " + colunas[0]);
    }

    private Discente recriarDiscente(
        String[] colunas,
        String id,
        String usuarioId,
        PerfilAcesso perfil,
        LocalDateTime inicio
    ) {
        PeriodoLetivo periodoSaida = null;
        if (!colunas[14].isEmpty()) {
            periodoSaida = PeriodoLetivo.parsePeriodo(colunas[14]);
        }

        Ingresso ingresso = new Ingresso(
            FormaIngresso.valueOf(colunas[18]),
            ModalidadeIngresso.valueOf(colunas[19]),
            PeriodoLetivo.parsePeriodo(colunas[20]),
            valorOuNulo(colunas[21]),
            NivelEscolaridade.valueOf(colunas[22])
        );

        return Discente.recriar(
            id,
            usuarioId,
            perfil,
            inicio,
            periodoSaida,
            decodificarAtividades(colunas[15]),
            SituacaoDiscente.valueOf(colunas[16]),
            decodificarConclusao(colunas[17]),
            ingresso,
            colunas[23]
        );
    }

    private String codificarAtividades(List<AproveitamentoCH> atividades) {
        List<String> registros = new ArrayList<>();
        for (AproveitamentoCH atividade : atividades) {
            String[] dados = {
                atividade.tipo().name(),
                atividade.descricao(),
                atividade.chValidada().toString(),
                atividade.dataHomologacao().toString()
            };
            registros.add(CsvUtils.juntarCamposInternos(dados));
        }
        return CsvUtils.juntarCamposInternos(registros.toArray(new String[0]));
    }

    private List<AproveitamentoCH> decodificarAtividades(String texto) {
        List<AproveitamentoCH> atividades = new ArrayList<>();
        String[] registros = CsvUtils.separarCamposInternos(texto);

        for (String registro : registros) {
            if (registro.isEmpty()) {
                continue;
            }
            String[] dados = CsvUtils.separarCamposInternos(registro);
            atividades.add(
                new AproveitamentoCH(
                    TipoAproveitamentoCH.valueOf(dados[0]),
                    dados[1],
                    Duration.parse(dados[2]),
                    LocalDate.parse(dados[3])
                )
            );
        }
        return atividades;
    }

    private String codificarConclusao(RegistroConclusao conclusao) {
        if (conclusao == null) {
            return "";
        }
        String[] dados = {
            conclusao.dataConclusao().toString(),
            data(conclusao.colacaoGrau()),
            data(conclusao.expedicaoDiploma()),
            data(conclusao.dataENADE()),
            conclusao.situacaoENADE().name(),
            valorOuVazio(conclusao.tituloTCCInformado())
        };
        return CsvUtils.juntarCamposInternos(dados);
    }

    private RegistroConclusao decodificarConclusao(String texto) {
        if (texto.isEmpty()) {
            return null;
        }
        String[] dados = CsvUtils.separarCamposInternos(texto);
        return new RegistroConclusao(
            LocalDate.parse(dados[0]),
            dataNula(dados[1]),
            dataNula(dados[2]),
            dataNula(dados[3]),
            SituacaoENADE.valueOf(dados[4]),
            valorOuNulo(dados[5])
        );
    }

    private String codificarHabilitacoes(String docenteId, List<HabilitacaoDocente> habilitacoes) {
        List<String> registros = new ArrayList<>();

        for (HabilitacaoDocente habilitacao : habilitacoes) {
            String tipo;
            String alvo;

            if (habilitacao instanceof HabilitacaoArea) {
                HabilitacaoArea area = (HabilitacaoArea) habilitacao;
                tipo = "AREA";
                alvo = CsvUtils.juntarCamposInternos(
                    new String[] { area.getArea().codigoCapes(), area.getArea().nome() }
                );
            } else {
                HabilitacaoDisciplina disciplina = (HabilitacaoDisciplina) habilitacao;
                tipo = "DISCIPLINA";
                alvo = disciplina.getDisciplinaId();
            }

            String[] dados = {
                tipo,
                habilitacao.getId(),
                habilitacao.getDataAprovacao().toString(),
                habilitacao.getNumeroPortaria(),
                Integer.toString(habilitacao.getNivelPreferencia()),
                Boolean.toString(habilitacao.isAtivo()),
                data(habilitacao.getDataAtivacao()),
                data(habilitacao.getDataInativacao()),
                alvo
            };
            registros.add(CsvUtils.juntarCamposInternos(dados));
        }

        return CsvUtils.juntarCamposInternos(registros.toArray(new String[0]));
    }

    private List<HabilitacaoDocente> decodificarHabilitacoes(String docenteId, String texto) {
        List<HabilitacaoDocente> habilitacoes = new ArrayList<>();
        String[] registros = CsvUtils.separarCamposInternos(texto);

        for (String registro : registros) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            String id = dados[1];
            LocalDate aprovacao = LocalDate.parse(dados[2]);
            String portaria = dados[3];
            int preferencia = Integer.parseInt(dados[4]);
            boolean ativo = lerBooleano(dados[5]);
            LocalDate ativacao = dataNula(dados[6]);
            LocalDate inativacao = dataNula(dados[7]);

            if ("AREA".equals(dados[0])) {
                String[] area = CsvUtils.separarCamposInternos(dados[8]);
                habilitacoes.add(
                    HabilitacaoArea.recriar(
                        id,
                        aprovacao,
                        portaria,
                        preferencia,
                        ativo,
                        ativacao,
                        inativacao,
                        docenteId,
                        new AreaConhecimento(area[0], area[1])
                    )
                );
            } else {
                habilitacoes.add(
                    HabilitacaoDisciplina.recriar(
                        id,
                        aprovacao,
                        portaria,
                        preferencia,
                        ativo,
                        ativacao,
                        inativacao,
                        docenteId,
                        dados[8]
                    )
                );
            }
        }
        return habilitacoes;
    }

    private boolean lerBooleano(String valor) {
        if ("true".equalsIgnoreCase(valor)) {
            return true;
        }
        if ("false".equalsIgnoreCase(valor)) {
            return false;
        }
        throw new IllegalArgumentException("Valor booleano inválido no CSV: " + valor);
    }

    private String formatarPeriodo(PeriodoLetivo periodo) {
        return periodo.getAno() + "-" + periodo.getSemestre().getCodigo();
    }

    private String data(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.toString();
    }

    private LocalDate dataNula(String texto) {
        if (texto == null || texto.isEmpty()) {
            return null;
        }
        return LocalDate.parse(texto);
    }

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String valorOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}