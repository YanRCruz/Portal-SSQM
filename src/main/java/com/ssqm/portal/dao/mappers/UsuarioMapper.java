package com.ssqm.portal.dao.mapper;

import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.DocMilitar;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Identidade;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.model.valueobjects.TituloEleitor;
import com.ssqm.portal.model.enums.EstadoCivil;
import com.ssqm.portal.model.enums.Sexo;
import com.ssqm.portal.model.enums.TipoDocMilitar;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.util.CsvUtils;

import java.time.LocalDate;

public class UsuarioMapper implements CsvMapper<Usuario> {

    public static final String[] CABECALHO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME", "EMAIL", "SENHA_HASH", "REGISTRO_ESPECIFICO"
    };

    @Override
    public String[] paraColunas(Usuario usuario) {
        DadosCivis dados = usuario.getDadosCivis();
        Identidade identidade = dados.identidade();
        Endereco endereco = usuario.getEndereco();
        Telefone telefone = usuario.getTelefone();

        TituloEleitor titulo = dados.tituloEleitor().orElse(null);
        DocMilitar documentoMilitar = dados.docMilitar().orElse(null);

        String[] dadosAdicionais = {
                usuario.getnomeSocial().orElse(""),
                usuario.getDataNascimento().toString(),
                Boolean.toString(usuario.isAtivo()),
                telefone.numero(),
                Boolean.toString(telefone.nacional()),
                endereco.cep(),
                endereco.logradouro(),
                endereco.numero(),
                endereco.complemento().orElse(""),
                endereco.cidade(),
                endereco.bairro(),
                endereco.uf().name(),
                identidade.valor(),
                identidade.orgaoExpedidor(),
                identidade.ufEmissao().name(),
                dados.sexo().name(),
                dados.nomePai().orElse(""),
                dados.nomeMae().orElse(""),
                dados.estadoCivil().name(),
                dados.nacionalidade(),
                dados.naturalidade(),
                titulo == null ? "" : titulo.numero(),
                titulo == null ? "" : titulo.dataExpedicao().toString(),
                documentoMilitar == null ? "" : documentoMilitar.numeroRA(),
                documentoMilitar == null ? "" : documentoMilitar.tipo().name(),
                documentoMilitar == null ? "" : documentoMilitar.orgaoExpedidor(),
                documentoMilitar == null ? "" : documentoMilitar.dataExpedicao().toString()
        };

        String registroEspecifico = CsvUtils.juntarCamposInternos(dadosAdicionais);

        return new String[] {
                "USUARIO",
                usuario.getCpf().numero(),
                usuario.getNomeCompleto(),
                usuario.getEmail().endereco(),
                usuario.getSenhaHash(),
                registroEspecifico
        };
    }

    @Override
    public Usuario deColunas(String[] colunas) {
        if (colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Linha de usuarios.csv com quantidade incorreta de colunas.");
        }

        String[] extra = CsvUtils.separarCamposInternos(colunas[5]);
        if (extra.length != 27) {
            throw new IllegalArgumentException("REGISTRO_ESPECIFICO de Usuario deve conter 27 campos.");
        }

        String complemento = valorOuNull(extra[8]);
        Endereco endereco = new Endereco(extra[5], extra[6], extra[7], complemento, extra[9], extra[10], UF.valueOf(extra[11]));

        Telefone telefone = new Telefone(extra[3], Boolean.parseBoolean(extra[4]));

        Identidade identidade = new Identidade(extra[12], extra[13], UF.valueOf(extra[14]));

        TituloEleitor titulo = null;
        if (!extra[21].isEmpty()) {
            titulo = new TituloEleitor(extra[21], LocalDate.parse(extra[22]));
        }

        DocMilitar documentoMilitar = null;
        if (!extra[23].isEmpty()) {
            documentoMilitar = new DocMilitar( extra[23], TipoDocMilitar.valueOf(extra[24]), extra[25], LocalDate.parse(extra[26]));
        }

        DadosCivis dadosCivis = new DadosCivis(
                identidade,
                Sexo.valueOf(extra[15]),
                valorOuNull(extra[16]),
                valorOuNull(extra[17]),
                EstadoCivil.valueOf(extra[18]),
                extra[19],
                extra[20],
                titulo,
                documentoMilitar);

        return Usuario.recriar(
                Boolean.parseBoolean(extra[2]),
                colunas[2],
                valorOuNull(extra[0]),
                LocalDate.parse(extra[1]),
                colunas[4],
                dadosCivis,
                new CPF(colunas[1]),
                new Email(colunas[3]),
                telefone,
                endereco);
    }

    private String valorOuNull(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}
