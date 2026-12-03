package com.ssqm.portal.dao.impl;

import com.ssqm.portal.util.CsvUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public final class ArquivoCsv {

    private ArquivoCsv() {
    }

    public static List<String[]> ler(Path arquivo) throws IOException {
        List<String[]> linhas = new ArrayList<>();

        if (!Files.exists(arquivo)) {
            return linhas;
        }

        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    linhas.add(CsvUtils.separarLinha(linha));
                }
            }
        }

        return linhas;
    }

    public static void gravar(Path arquivo, String[] cabecalho, List<String[]> registros) throws IOException {
        Path temporario = arquivo.resolveSibling(arquivo.getFileName().toString() + ".tmp");

        try (BufferedWriter escritor = Files.newBufferedWriter(temporario,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            escritor.write(CsvUtils.montarLinha(cabecalho));
            escritor.newLine();

            for (String[] registro : registros) {
                escritor.write(CsvUtils.montarLinha(registro));
                escritor.newLine();
            }
        }

        try {
            Files.move(temporario, arquivo,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
