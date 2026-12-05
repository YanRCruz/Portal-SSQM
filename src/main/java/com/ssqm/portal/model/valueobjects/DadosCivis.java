package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.model.enums.EstadoCivil;
import com.ssqm.portal.model.enums.Sexo;
import com.ssqm.portal.util.TimeUtils;

public record DadosCivis(
        Identidade identidade,
        Sexo sexo,
        String nomePaiValor,
        String nomeMaeValor,
        EstadoCivil estadoCivil,
        String nacionalidade,
        String naturalidade,
        TituloEleitor tituloEleitorValor,
        DocMilitar docMilitarValor) {

    public DadosCivis {
        if (identidade == null || sexo == null || estadoCivil == null || nacionalidade == null || naturalidade == null) {
            throw new IllegalArgumentException("Preencha os dados civis obrigatórios.");
        }
    }

    public boolean identidadeCorrespondenteAo(CPF cpf) {
        return identidade.correspondeAoCPF(cpf);
    }

    public boolean isQuitacaoMilitarNecessaria(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Informe a data de nascimento.");
        }
        if (sexo != Sexo.MASCULINO) {
            return false;
        }
        if (!nacionalidade.toLowerCase().contains("brasil")) {
            return false;
        }

        LocalDate hoje = TimeUtils.hoje();
        int idade = hoje.getYear() - dataNascimento.getYear();
        if (hoje.isBefore(dataNascimento.plusYears(idade))) {
            idade--;
        }
        return idade >= 18;
    }

    public Optional<String> nomeMae() {
        return Optional.ofNullable(nomeMaeValor);
    }

    public Optional<String> nomePai() {
        return Optional.ofNullable(nomePaiValor);
    }

    public Optional<TituloEleitor> tituloEleitor() {
        return Optional.ofNullable(tituloEleitorValor);
    }

    public Optional<DocMilitar> docMilitar() {
        return Optional.ofNullable(docMilitarValor);
    }

    @Override
    public String toString() {
        return "DadosCivis[ dados pessoais ocultos ]";
    }
}
