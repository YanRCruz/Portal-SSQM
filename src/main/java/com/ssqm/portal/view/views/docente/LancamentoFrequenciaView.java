package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoFrequenciaController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.LancamentoFrequenciaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class LancamentoFrequenciaView implements ViewControllerParametrizado<LancamentoFrequenciaNav> {
    private final LancamentoFrequenciaController controller;

    public LancamentoFrequenciaView(LancamentoFrequenciaController controller) {
        this.controller = controller;
    }

    @Override
    public LancamentoFrequenciaController controladorParametrizado() {
        return controller;
    }
}
