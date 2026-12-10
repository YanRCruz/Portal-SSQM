package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;
import java.util.Arrays;

import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.enums.EstadoCivil;
import com.ssqm.portal.model.enums.Sexo;
import com.ssqm.portal.model.enums.TipoDocMilitar;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.DocMilitar;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Identidade;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.model.valueobjects.TituloEleitor;
import com.ssqm.portal.util.CsvUtils;

public class UsuarioMapper implements CsvMapper<Usuario> {

    public static final String[] CABECALHO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME_COMPLETO", "NOME_SOCIAL", "DATA_NASCIMENTO",
        "SENHA_HASH", "EMAIL", "ATIVO", "TELEFONE", "TELEFONE_NACIONAL", "CEP",
        "LOGRADOURO", "NUMERO_ENDERECO", "COMPLEMENTO", "CIDADE", "BAIRRO", "UF_ENDERECO",
        "IDENTIDADE_VALOR", "IDENTIDADE_ORGAO", "IDENTIDADE_UF", "SEXO", "NOME_PAI",
        "NOME_MAE", "ESTADO_CIVIL", "NACIONALIDADE", "NATURALIDADE", "TITULO_ELEITOR",
        "TITULO_DATA_EXPEDICAO", "DOC_MILITAR_NUMERO", "DOC_MILITAR_TIPO",
        "DOC_MILITAR_ORGAO", "DOC_MILITAR_DATA_EXPEDICAO", "TROCA_SENHA_PENDENTE"
    };

    private static final String[] CABECALHO_ANTERIOR = Arrays.copyOf(CABECALHO, CABECALHO.length - 1);

    private static final String[] CABECALHO_ANTIGO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME_COMPLETO", "EMAIL", "SENHA_HASH",
        "REGISTRO_ESPECIFICO"
    };

    @Override
    public boolean aceitaCabecalho(String[] lido, String[] atual) {
        return Arrays.equals(lido, atual)
                || Arrays.equals(lido, CABECALHO_ANTERIOR)
                || Arrays.equals(lido, CABECALHO_ANTIGO);
    }

    @Override
    public boolean aceitaQuantidadeColunas(String[] colunas, int quantidadeAtual) {
        return colunas != null && (colunas.length == quantidadeAtual
                || colunas.length == CABECALHO_ANTERIOR.length
                || colunas.length == CABECALHO_ANTIGO.length);
    }

    @Override
    public String[] paraColunas(Usuario usuario) {
        DadosCivis dados = usuario.getDadosCivis();
        Endereco endereco = usuario.getEndereco();
        Telefone telefone = usuario.getTelefone();

        String identidadeValor = "";
        String identidadeOrgao = "";
        String identidadeUf = "";
        String sexo = "";
        String nomePai = "";
        String nomeMae = "";
        String estadoCivil = "";
        String nacionalidade = "";
        String naturalidade = "";
        String numeroTitulo = "";
        String dataTitulo = "";
        String numeroMilitar = "";
        String tipoMilitar = "";
        String orgaoMilitar = "";
        String dataMilitar = "";

        if (dados != null) {
            Identidade identidade = dados.identidade();
            identidadeValor = identidade.valor();
            identidadeOrgao = identidade.orgaoExpedidor();
            identidadeUf = identidade.ufEmissao().name();
            sexo = dados.sexo().name();
            nomePai = dados.nomePai().orElse("");
            nomeMae = dados.nomeMae().orElse("");
            estadoCivil = dados.estadoCivil().name();
            nacionalidade = dados.nacionalidade();
            naturalidade = dados.naturalidade();

            TituloEleitor titulo = dados.tituloEleitor().orElse(null);
            if (titulo != null) {
                numeroTitulo = titulo.numero();
                dataTitulo = titulo.dataExpedicao().toString();
            }

            DocMilitar militar = dados.docMilitar().orElse(null);
            if (militar != null) {
                numeroMilitar = militar.numeroRA();
                tipoMilitar = militar.tipo().name();
                orgaoMilitar = valorOuVazio(militar.orgaoExpedidor());
                dataMilitar = militar.dataExpedicao().toString();
            }
        }

        return new String[] {
            "USUARIO", usuario.getCpf().numero(), usuario.getNomeCompleto(),
            usuario.getNomeSocial().orElse(""), usuario.getDataNascimento().toString(),
            usuario.getSenhaHash(), usuario.getEmail().endereco(),
            Boolean.toString(usuario.isAtivo()), telefone.numero(),
            Boolean.toString(telefone.nacional()), endereco.cep(), endereco.logradouro(),
            endereco.numero(), endereco.complemento().orElse(""), endereco.cidade(),
            endereco.bairro(), endereco.uf().name(), identidadeValor,
            identidadeOrgao, identidadeUf, sexo,
            nomePai, nomeMae, estadoCivil,
            nacionalidade, naturalidade, numeroTitulo, dataTitulo,
            numeroMilitar, tipoMilitar, orgaoMilitar, dataMilitar,
            Boolean.toString(usuario.isTrocaSenhaPendente())
        };
    }

    @Override
    public Usuario deColunas(String[] colunas) {
        if (colunas != null && colunas.length == 6 && "USUARIO".equals(colunas[0])) {
            return lerFormatoAntigo(colunas);
        }

        if (colunas == null || (colunas.length != CABECALHO.length
                && colunas.length != CABECALHO_ANTERIOR.length)
                || !"USUARIO".equals(colunas[0])) {
            throw new IllegalArgumentException("Registro de usuário inválido.");
        }

        Endereco endereco = new Endereco(
            colunas[10], colunas[11], colunas[12], valorOuNulo(colunas[13]),
            colunas[14], colunas[15], UF.valueOf(colunas[16])
        );
        Telefone telefone = new Telefone(colunas[8], lerBooleano(colunas[9]));

        DadosCivis dados = null;
        if (!colunas[17].isEmpty()) {
            Identidade identidade = new Identidade(
                colunas[17], colunas[18], UF.valueOf(colunas[19])
            );

            TituloEleitor titulo = null;
            if (!colunas[26].isEmpty()) {
                titulo = new TituloEleitor(colunas[26], LocalDate.parse(colunas[27]));
            }

            DocMilitar militar = null;
            if (!colunas[28].isEmpty()) {
                militar = new DocMilitar(
                    colunas[28], TipoDocMilitar.valueOf(colunas[29]),
                    valorOuNulo(colunas[30]), LocalDate.parse(colunas[31])
                );
            }

            dados = new DadosCivis(
                identidade, Sexo.valueOf(colunas[20]), valorOuNulo(colunas[21]),
                valorOuNulo(colunas[22]), EstadoCivil.valueOf(colunas[23]),
                colunas[24], colunas[25], titulo, militar
            );
        }

        Usuario usuario = Usuario.recriar(
            lerBooleano(colunas[7]), colunas[2], valorOuNulo(colunas[3]),
            LocalDate.parse(colunas[4]), colunas[5], new Email(colunas[6]),
            new CPF(colunas[1]), telefone, endereco, dados
        );

        if (colunas.length == CABECALHO.length) {
            usuario.setTrocaSenhaPendente(lerBooleano(colunas[32]));
        }
        return usuario;
    }

    private Usuario lerFormatoAntigo(String[] colunas) {
        String[] dadosAntigos = CsvUtils.separarCamposInternos(colunas[5]);
        if (dadosAntigos.length != 27) {
            throw new IllegalArgumentException("Registro antigo de usuário inválido.");
        }

        Endereco endereco = new Endereco(
            dadosAntigos[5], dadosAntigos[6], dadosAntigos[7], valorOuNulo(dadosAntigos[8]),
            dadosAntigos[9], dadosAntigos[10], UF.valueOf(dadosAntigos[11])
        );
        Telefone telefone = new Telefone(dadosAntigos[3], lerBooleano(dadosAntigos[4]));
        Identidade identidade = new Identidade(
            dadosAntigos[12], dadosAntigos[13], UF.valueOf(dadosAntigos[14])
        );

        TituloEleitor titulo = null;
        if (!dadosAntigos[21].isEmpty()) {
            titulo = new TituloEleitor(dadosAntigos[21], LocalDate.parse(dadosAntigos[22]));
        }

        DocMilitar militar = null;
        if (!dadosAntigos[23].isEmpty()) {
            militar = new DocMilitar(
                dadosAntigos[23], TipoDocMilitar.valueOf(dadosAntigos[24]),
                valorOuNulo(dadosAntigos[25]), LocalDate.parse(dadosAntigos[26])
            );
        }

        DadosCivis dados = new DadosCivis(
            identidade, Sexo.valueOf(dadosAntigos[15]), valorOuNulo(dadosAntigos[16]),
            valorOuNulo(dadosAntigos[17]), EstadoCivil.valueOf(dadosAntigos[18]),
            dadosAntigos[19], dadosAntigos[20], titulo, militar
        );

        return Usuario.recriar(
            lerBooleano(dadosAntigos[2]), colunas[2], valorOuNulo(dadosAntigos[0]),
            LocalDate.parse(dadosAntigos[1]), colunas[4], new Email(colunas[3]),
            new CPF(colunas[1]), telefone, endereco, dados
        );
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

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String valorOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}