package com.ssqm.portal.controller.navigation.interfaces;

public interface NavegadorSubTelas {
    boolean mudarSubTelaCentral(SubTela destino);
    boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro);
}
