package com.ssqm.portal.util;

public record VinculoAcesso(
    String tipoPerfil,      // Ex.: "DISCENTE", "DOCENTE", "COORDENADOR", "GESTOR"
    String titulo,          // Ex.: "Discente - Ciência da Computação"
    String subtitulo,       // Ex.: "Matrícula: 202410045 • Campus Vitória da Conquista"
    String referenciaId     // Ex.: ID do discente, servidor ou mandato de gestão
) {}