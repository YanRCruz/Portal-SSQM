package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.TipoProtocoloNav;
import com.ssqm.portal.model.enums.TipoSolicitacaoProtocolo;

public class NovoProtocoloController implements ControllerRedefinivel<TipoProtocoloNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private TipoSolicitacaoProtocolo tipoSolicitacao;
    private String turmaId;

    public NovoProtocoloController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        tipoSolicitacao = null;
        turmaId = null;
    }

    @Override
    public Class<TipoProtocoloNav> tipoParametro() {
        return TipoProtocoloNav.class;
    }

    @Override
    public void aoReceberParametro(TipoProtocoloNav parametro) {
        redefinirEstado();
        tipoSolicitacao = parametro.tipoSolicitacao();
        turmaId = parametro.turmaId();
    }
}
