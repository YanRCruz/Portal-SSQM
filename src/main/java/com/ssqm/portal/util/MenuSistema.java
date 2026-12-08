package com.ssqm.portal.util;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public enum MenuSistema {

    MATRICULA("Matrícula em Turmas", "/com/ssqm/portal/view/MatriculaView.fxml", Set.of("DISCENTE")),
    HISTORICO("Meu Histórico", "/com/ssqm/portal/view/HistoricoView.fxml", Set.of("DISCENTE")),
    TURMAS_DOCENTE("Minhas Turmas & Notas", "/com/ssqm/portal/view/LancamentoNotasView.fxml", Set.of("DOCENTE")),
    ESTRUTURA("Estrutura Acadêmica", "/com/ssqm/portal/view/EstruturaAcademicaView.fxml", Set.of("ADMIN", "COORDENADOR")),
    GOVERNANCA("Mandatos de Gestão", "/com/ssqm/portal/view/MandatosView.fxml", Set.of("ADMIN"));

    private final String tituloBotao;
    private final String caminhoFxml;
    private final Set<String> perfisPermitidos;

    MenuSistema(String tituloBotao, String caminhoFxml, Set<String> perfisPermitidos) {
        this.tituloBotao = tituloBotao;
        this.caminhoFxml = caminhoFxml;
        this.perfisPermitidos = perfisPermitidos;
    }

    public String getTituloBotao() {
        return tituloBotao;
    }

    public String getCaminhoFxml() {
        return caminhoFxml;
    }

    public static List<MenuSistema> obterMenusPorPerfil(String perfil) {
        return Arrays.stream(values())
                .filter(menu -> menu.perfisPermitidos.contains(perfil.toUpperCase()))
                .toList();
    }
}