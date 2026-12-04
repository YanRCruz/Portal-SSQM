package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;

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
        "TIPO_DISCRIMINADOR", "CPF", "NOME", "EMAIL", "SENHA_HASH", "REGISTRO_ESPECIFICO"
    };

    @Override
    public String[] paraColunas(Usuario usuario) {
        DadosCivis dados = usuario.getDadosCivis();
        Identidade identidade = dados.identidade();
        Endereco endereco = usuario.getEndereco();
        Telefone telefone = usuario.getTelefone();
        TituloEleitor titulo = dados.tituloEleitor().orElse(null);
        DocMilitar militar = dados.docMilitar().orElse(null);

        String[] extras = {
            usuario.getNomeSocial().orElse(""),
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
            militar == null ? "" : militar.numeroRA(),
            militar == null ? "" : militar.tipo().name(),
            militar == null ? "" : militar.orgaoExpedidor(),
            militar == null ? "" : militar.dataExpedicao().toString()
        };

        return new String[] {
            "USUARIO",
            usuario.getCpf().numero(),
            usuario.getNomeCompleto(),
            usuario.getEmail().endereco(),
            usuario.getSenhaHash(),
            CsvUtils.juntarCamposInternos(extras)
        };
    }

    @Override
    public Usuario deColunas(String[] colunas) {
        if (colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Quantidade incorreta de colunas.");
        }

        String[] e = CsvUtils.separarCamposInternos(colunas[5]);
        if (e.length != 27) {
            throw new IllegalArgumentException("REGISTRO_ESPECIFICO inválido.");
        }

        Endereco endereco = new Endereco(
            e[5],
            e[6],
            e[7],
            valorOuNull(e[8]),
            e[9],
            e[10],
            UF.valueOf(e[11])
        );

        Telefone telefone = new Telefone(
            e[3],
            Boolean.parseBoolean(e[4])
        );

        Identidade identidade = new Identidade(
            e[12],
            e[13],
            UF.valueOf(e[14])
        );

        TituloEleitor titulo = e[21].isEmpty()
            ? null
            : new TituloEleitor(e[21], LocalDate.parse(e[22]));

        DocMilitar militar = e[23].isEmpty()
            ? null
            : new DocMilitar(
                e[23],
                TipoDocMilitar.valueOf(e[24]),
                valorOuNull(e[25]),
                LocalDate.parse(e[26])
            );

        DadosCivis dados = new DadosCivis(
            identidade,
            Sexo.valueOf(e[15]),
            valorOuNull(e[16]),
            valorOuNull(e[17]),
            EstadoCivil.valueOf(e[18]),
            e[19],
            e[20],
            titulo,
            militar
        );

        return Usuario.recriar(
            Boolean.parseBoolean(e[2]),
            colunas[2],
            valorOuNull(e[0]),
            LocalDate.parse(e[1]),
            colunas[4],
            new Email(colunas[3]),
            new CPF(colunas[1]),
            telefone,
            endereco,
            dados
        );
    }

    private String valorOuNull(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}