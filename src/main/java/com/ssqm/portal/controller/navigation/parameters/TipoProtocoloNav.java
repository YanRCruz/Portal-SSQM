package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.model.enums.TipoSolicitacaoProtocolo;

public record TipoProtocoloNav(TipoSolicitacaoProtocolo tipoSolicitacao, String turmaId) implements ParametroNavegacao {
    public TipoProtocoloNav {
        if (tipoSolicitacao == null) {
            throw new IllegalArgumentException("Tipo de solicitação não pode ser null");
        }
    }
}
