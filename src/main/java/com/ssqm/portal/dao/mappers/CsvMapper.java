package com.ssqm.portal.dao.mappers;

public interface CsvMapper<T> {
    String[] paraColunas(T entidade);
    T deColunas(String[] colunas);

    default boolean aceitaCabecalho(String[] cabecalhoLido, String[] cabecalhoAtual) {
        return java.util.Arrays.equals(cabecalhoLido, cabecalhoAtual);
    }

    default boolean aceitaQuantidadeColunas(String[] colunas, int quantidadeAtual) {
        return colunas != null && colunas.length == quantidadeAtual;
    }
}
