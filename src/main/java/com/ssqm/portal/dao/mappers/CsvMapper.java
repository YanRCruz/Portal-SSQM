package com.ssqm.portal.dao.mapper;

public interface CsvMapper<T> {

    String[] paraColunas(T entidade);

    T deColunas(String[] colunas);
}

// aq ele converte um objeto de dominio em varias colunas csv e vai construir dnv o objeto a partir dessas colunas. 
// Cada implementacao conhece so uma entidade//