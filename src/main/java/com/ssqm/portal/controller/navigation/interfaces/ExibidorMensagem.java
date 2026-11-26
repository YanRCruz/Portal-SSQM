package com.ssqm.portal.controller.navigation.interfaces;

public interface ExibidorMensagem {
    void exibirInfo(String cabecalho, String conteudo);
    void exibirAviso(String cabecalho, String conteudo);
    void exibirErro(String cabecalho, String conteudo);
    void exibirErro(String cabecalho, String conteudo, Throwable excecaoDisparada);
    boolean exibirConfirmacao(String cabecalho, String conteudo);
}
