package com.ssqm.portal.controller.navigation.navigators;

public interface ControllerRedefinivel<P extends ParametroNavegacao> extends ControllerParametrizado<P> {
    void redefinirEstado();
}
