package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.iointerfaces.*;
import com.ssqm.portal.controller.navigation.iointerfaces.IoInterface;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;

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
                parRoteador(TelaDestino.TROCA_SENHA_OBRIGATORIA, "Troque sua senha"),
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
                parRoteador(JanelaDestino.NOVO_PROTOCOLO, "Novo protocolo", PastaFXMLS.DISCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_FREQUENCIA, "Lancar Frequencia", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_NOTAS, "Lancar Notas", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.CADASTRO_DISCENTE, "Cadastrar Aluno", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_DOCENTE, "Cadastrar Professor", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_TAE, "Cadastrar Técnico", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_DISCIPLINA, "Cadastrar Disciplina", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CRIAR_TURMA, "Criar Turma", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.MATRIZ_CURRICULAR, "Matriz Curricular", PastaFXMLS.TAE)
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
