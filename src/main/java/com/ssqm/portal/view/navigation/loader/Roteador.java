package com.ssqm.portal.view.navigation.loader;

import com.ssqm.portal.controller.navigation.enums.*;
import com.ssqm.portal.controller.navigation.interfaces.IoInterface;
import com.ssqm.portal.controller.navigation.interfaces.SubTela;

import java.util.HashMap;
import java.util.Map;

public class Roteador {
    private final Map<IoInterface, ConfiguracaoRotas> roteador = new HashMap<>();

    public Roteador() {
        mapearTelasRaiz();
        mapearModais();
        mapearSubTelas();
    }

    private void mapearTelasRaiz() {
        roteador.putAll(Map.ofEntries(
                parRoteador(TelaDestino.LOGIN, "Portal SSQM - Login"),
                parRoteador(TelaDestino.RECUPERAR_SENHA, "Recuperar Senha"),
                parRoteador(TelaDestino.VISUALIZADOR_DOC, "Visualizar Documento"),
                parRoteador(TelaDestino.DISCENTE_SHELL, "Portal do Aluno", PastaFXMLS.DISCENTE),
                parRoteador(TelaDestino.DOCENTE_SHELL, "Portal do Professor", PastaFXMLS.DOCENTE),
                parRoteador(TelaDestino.TAE_SHELL, "Portal Administrativo", PastaFXMLS.TAE)
        ));
    }

    private void mapearModais() {
        roteador.putAll(Map.ofEntries(
                parRoteador(JanelaDestino.SELECIONAR_PERFIL, "Selecionar Perfil"),
                parRoteador(JanelaDestino.CADASTRO_DISCENTE, "Cadastro Aluno", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CRIAR_TURMA, "Criar Turma", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.LANCAMENTO_FREQUENCIA, "Lancar Frequencia", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_NOTAS, "Lancar Notas", PastaFXMLS.DOCENTE)
        ));
    }

    private void mapearSubTelas() {
        addSubTela(SubTelaDiscenteDestino.values(), PastaFXMLS.DISCENTE);
        addSubTela(SubTelaDocenteDestino.values(), PastaFXMLS.DOCENTE);
        addSubTela(SubTelaTAEDestino.values(), PastaFXMLS.TAE);
    }

    public ConfiguracaoRotas getConfiguracaoTela(IoInterface destino) throws IllegalArgumentException {
        ConfiguracaoRotas config = roteador.get(destino);

        if (config == null) {
            throw new IllegalArgumentException("Nao ha endereco mapeado para esse destino.");
        }

        return config;
    }

    private void addSubTela(SubTela[] subTelas, PastaFXMLS pasta) {
        for (SubTela s: subTelas) {
            roteador.put(s, new ConfiguracaoRotas(pasta.getPasta() + "/" + getFxmlEquivalente(s), null));
        }
    }

    private String getFxmlEquivalente(IoInterface tela) {
        return tela.name().toLowerCase().replace('_', '-');
    }

    private Map.Entry<IoInterface, ConfiguracaoRotas> parRoteador(IoInterface tela, String titulo) {
        return Map.entry(tela, new ConfiguracaoRotas(getFxmlEquivalente(tela), titulo));
    }

    private Map.Entry<IoInterface, ConfiguracaoRotas> parRoteador(IoInterface tela, String titulo, PastaFXMLS pasta) {
        return Map.entry(tela, new ConfiguracaoRotas(pasta.getPasta() + "/" + getFxmlEquivalente(tela), titulo));
    }
}
