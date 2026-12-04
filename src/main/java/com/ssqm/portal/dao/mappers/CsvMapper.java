package com.ssqm.portal.dao.mappers;

public interface CsvMapper<T> {
    String[] paraColunas(T objeto);
    T deColunas(String[] colunas);
}
