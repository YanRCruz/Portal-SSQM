package com.ssqm.portal.dao.impl;

import com.ssqm.portal.dao.interfaces.GenericDAO;
import com.ssqm.portal.dao.mapper.CsvMapper;
import com.ssqm.portal.util.PathUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class GenericDAOFileImpl<T> implements GenericDAO<T, String> {

    private final Path arquivo;
    private final String[] cabecalho;
    private final CsvMapper<T> mapper;
    protected final Map<String, T> cacheEmMemoria = new HashMap<>();

    protected GenericDAOFileImpl(String nomeArquivo, String[] cabecalho, CsvMapper<T> mapper) {
        this.arquivo = PathUtils.getCaminhoArquivo(nomeArquivo);
        this.cabecalho = cabecalho;
        this.mapper = mapper;
    }

    protected abstract String obterIdentificador(T entidade);

    protected final synchronized void carregarDoArquivo() {
        if (!Files.exists(arquivo)) {
            return;
        }

        try {
            List<String[]> linhas = ArquivoCsv.ler(arquivo);
            for (int i = 0; i < linhas.size(); i++) {
                String[] colunas = linhas.get(i);

                // essa primeira linha e o cabeçalho do csv
                if (i == 0 && colunas.length > 0 && cabecalho[0].equals(colunas[0])) {
                    continue;
                }

                T entidade = mapper.deColunas(colunas);
                String id = obterIdentificador(entidade);
                if (id != null && !id.trim().isEmpty()) {
                    cacheEmMemoria.put(id, entidade);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao ler " + arquivo.getFileName(), e);
        }
    }

    protected final synchronized void persistirParaArquivo() {
        List<String[]> registros = new ArrayList<>();
        for (T entidade : cacheEmMemoria.values()) {
            registros.add(mapper.paraColunas(entidade));
        }

        try {
            ArquivoCsv.gravar(arquivo, cabecalho, registros);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gravar " + arquivo.getFileName(), e);
        }
    }

    @Override
    public synchronized void salvar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }

        String id = obterIdentificador(entidade);
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador não pode ser vazio.");
        }

        if (cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Já existe um registro com o identificador " + id);
        }

        cacheEmMemoria.put(id, entidade);
        persistirParaArquivo();
    }

    @Override
    public synchronized Optional<T> buscarPorId(String id) {
        return Optional.ofNullable(cacheEmMemoria.get(id));
    }

    @Override
    public synchronized List<T> listarTodos() {
        return new ArrayList<>(cacheEmMemoria.values());
    }

    @Override
    public synchronized void atualizar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }

        String id = obterIdentificador(entidade);
        if (!cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Não existe registro para atualizar: " + id);
        }

        cacheEmMemoria.put(id, entidade);
        persistirParaArquivo();
    }

    @Override
    public synchronized void deletar(String id) {
        if (cacheEmMemoria.remove(id) != null) {
            persistirParaArquivo();
        }
    }
}
