package com.ssqm.portal.dao.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.util.CsvUtils;
import com.ssqm.portal.util.PathUtils;

public class ArquivoCsv {

    public static List<String[]> ler(Path arquivo) throws IOException {
        List<String[]> registros = new ArrayList<>();
        if (!Files.exists(arquivo)) {
            return registros;
        }

        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            StringBuilder registro = new StringBuilder();
            boolean dentroDeAspas = false;

            while ((linha = leitor.readLine()) != null) {
                if (registro.length() > 0) {
                    registro.append('\n');
                }
                registro.append(linha);
                dentroDeAspas = atualizarEstadoAspas(linha, dentroDeAspas);

                if (!dentroDeAspas) {
                    if (!registro.toString().trim().isEmpty()) {
                        registros.add(CsvUtils.separarLinha(registro.toString()));
                    }
                    registro.setLength(0);
                }
            }

            if (registro.length() > 0) {
                throw new IOException("O CSV terminou com um campo entre aspas não finalizado: " + arquivo.getFileName());
            }
        }
        return registros;
    }

    private static boolean atualizarEstadoAspas(String linha, boolean dentroDeAspas) {
        for (int i = 0; i < linha.length(); i++) {
            if (linha.charAt(i) == '"') {
                if (dentroDeAspas && i + 1 < linha.length() && linha.charAt(i + 1) == '"') {
                    i++;
                } else {
                    dentroDeAspas = !dentroDeAspas;
                }
            }
        }
        return dentroDeAspas;
    }

    public static void gravar(Path arquivo, String[] cabecalho, List<String[]> registros) throws IOException {
        if (arquivo == null || cabecalho == null || registros == null) {
            throw new IllegalArgumentException("Arquivo, cabeçalho e registros são obrigatórios.");
        }

        List<String> linhasFormatadas = new ArrayList<>();
        linhasFormatadas.add(CsvUtils.montarLinha(cabecalho));
        for (String[] registro : registros) {
            linhasFormatadas.add(CsvUtils.montarLinha(registro));
        }

        PathUtils.escreverLinhasAtomicamente(arquivo, linhasFormatadas);
    }
}