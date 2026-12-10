package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public interface ViewControllerParametrizado<P extends ParametroNavegacao> {
    ControllerParametrizado<P> controladorParametrizado();
}
