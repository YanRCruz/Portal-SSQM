package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.Curso;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class CursoMapper implements CsvMapper<Curso> {

    public static final String[] CABECALHO = {
        "ID",              
        "CODIGO",          
        "NOME",            
        "TURNO",           
        "ENSINO",          
        "PERIODO_INICIAL", 
        "MODALIDADE",      
        "CAMPUS_ID",       
        "DEPARTAMENTO_ID", 
        "ATIVO"            
    };

    @Override
    public String[] paraColunas(Curso curso) {
        String periodo = curso.getPeriodoInicial().getAno()
            + "-"
            + curso.getPeriodoInicial().getSemestre().getCodigo();

        return new String[] {
            curso.getId(),
            curso.getCodigo(),
            curso.getNome(),
            curso.getTurno().name(),
            curso.getEnsino().name(),
            periodo,
            curso.getModalidade().name(),
            curso.getCampusId(),
            curso.getDepartamentoId().orElse(""),
            String.valueOf(curso.isAtivo())
        };
    }

    @Override
    public Curso deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de curso inválido.");
        }

        String idEsperado = colunas[7].trim().toUpperCase()
            + "_Curso_"
            + colunas[1].trim().toUpperCase();

        if (!colunas[0].equals(idEsperado)) {
            throw new IllegalArgumentException("ID de curso incompatível com campus e código.");
        }

        return Curso.recriar(
            colunas[0],
            colunas[1],
            colunas[2],
            Turno.valueOf(colunas[3]),
            NivelEnsino.valueOf(colunas[4]),
            PeriodoLetivo.parsePeriodo(colunas[5]),
            ModalidadeCurso.valueOf(colunas[6]),
            colunas[7],
            vazioOuNulo(colunas[8]),
            Boolean.parseBoolean(colunas[9])
        );
    }

    private String vazioOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}