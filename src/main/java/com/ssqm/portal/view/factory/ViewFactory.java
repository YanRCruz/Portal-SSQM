package com.ssqm.portal.view.factory;

import javafx.util.Callback;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ViewFactory implements Callback<Class<?>, Object> {
    private final Map<Class<?>, Supplier<?>> mapeadorConstrutorParametrizado = new HashMap<>();

    public <V> void registrar(Class<V> classView, Supplier<? extends V> fornecedor) {
        mapeadorConstrutorParametrizado.put(classView, fornecedor);
    }
    @Override
    public Object call(Class<?> tipoView) {
        Supplier<?> fornecedor = mapeadorConstrutorParametrizado.get(tipoView);

        if (fornecedor != null) {
            return fornecedor.get(); // Retorna o que está após a seta da função lambda.
        }

        try {
            return tipoView.getDeclaredConstructor().newInstance(); // Tenta criar com o construtor padrão.
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao instanciar a classe View no factory: " + tipoView.getName(), e);
        }
    }
}
