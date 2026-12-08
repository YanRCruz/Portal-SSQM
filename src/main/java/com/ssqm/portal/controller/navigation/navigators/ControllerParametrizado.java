package com.ssqm.portal.controller.navigation.navigators;

public interface ControllerParametrizado<P extends ParametroNavegacao> {
    Class<P> tipoParametro();

    void aoReceberParametro(P parametro);

    default void receberParametro(ParametroNavegacao parametro) {
        if (!tipoParametro().isInstance(parametro)) {
            String recebido = (parametro == null) ? "null" : parametro.getClass().getSimpleName();
            throw new IllegalArgumentException("Parâmetro do controller " + getClass().getSimpleName() + " inválido! Foi obtido: " + recebido);
        }

        aoReceberParametro(tipoParametro().cast(parametro));
    }
}
