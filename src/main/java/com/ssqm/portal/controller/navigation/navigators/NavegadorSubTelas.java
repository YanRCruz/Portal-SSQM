package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;

public interface NavegadorSubTelas {
    boolean mudarSubTelaCentral(SubTela destino);
    boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro);
}
