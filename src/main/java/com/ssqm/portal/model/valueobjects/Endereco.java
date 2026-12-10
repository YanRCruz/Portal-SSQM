package com.ssqm.portal.model.valueobjects;

import java.util.Optional;

import com.ssqm.portal.model.enums.UF;

public record Endereco(
        String cep,
        String logradouro,
        String numero,
        String complementoValor,
        String cidade,
        String bairro,
        UF uf) {

    public Endereco {
        if (cep == null || logradouro == null || numero == null || cidade == null || bairro == null || uf == null) {
            throw new IllegalArgumentException("Preencha os dados obrigatórios do endereço.");
        }
    }

    public String cepFormatado() {
        if (!uf.nacional) {
            return cep;
        }
        String digitos = CPF.somenteDigitos(cep);
        if (digitos.length() == 8) {
            return digitos.substring(0, 5) + "-" + digitos.substring(5, 8);
        }
        return cep;
    }

    public String formatado() {
        String resultado = logradouro + ", " + numero;
        if (complementoValor != null && !complementoValor.trim().isEmpty()) {
            resultado = resultado + ", " + complementoValor;
        }
        resultado = resultado + ", " + bairro + ", " + cidade + "/" + uf.name() + ", CEP: " + cepFormatado();
        return resultado;
    }

    public Optional<String> complemento() {
        return Optional.ofNullable(complementoValor);
    }

    @Override
    public String toString() {
        return "Endereco[ dados ocultos ]";
    }
}
