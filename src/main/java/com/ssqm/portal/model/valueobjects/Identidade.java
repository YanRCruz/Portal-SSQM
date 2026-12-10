package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.UF;

public record Identidade(String valor, String orgaoExpedidor, UF ufEmissao) {

    public Identidade {
        if (valor == null || orgaoExpedidor == null || ufEmissao == null) {
            throw new IllegalArgumentException("Preencha os dados da identidade.");
        }
    }

    public String formatado() {
        return valor + " - " + orgaoExpedidor + "/" + ufEmissao.name();
    }

    public boolean correspondeAoCPF(CPF usuarioCPF) {
        if (usuarioCPF == null) {
            return false;
        }
        return CPF.somenteDigitos(valor).equals(usuarioCPF.numero());
    }

    public boolean isNacional() {
        return ufEmissao.nacional;
    }

    @Override
    public String toString() {
        return "Identidade[ dado oculto ]";
    }
}
