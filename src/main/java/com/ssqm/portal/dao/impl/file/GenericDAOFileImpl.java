package com.ssqm.portal.dao.impl.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.impl.ArquivoCsv;
import com.ssqm.portal.dao.interfaces.GenericDAO;
import com.ssqm.portal.dao.mappers.CsvMapper;
import com.ssqm.portal.util.PathUtils;

public abstract class GenericDAOFileImpl<T> implements GenericDAO<T, String> {

    private final Path arquivo;
    private final String[] cabecalho;
    private final CsvMapper<T> mapper;

    protected final Map<String, T> cacheEmMemoria = new LinkedHashMap<>();

    protected GenericDAOFileImpl(String nomeArquivo, String[] cabecalho, CsvMapper<T> mapper) {
        this.arquivo = PathUtils.getCaminhoArquivo(nomeArquivo);
        this.cabecalho = cabecalho;
        this.mapper = mapper;
    }

    protected abstract String obterIdentificador(T entidade);

    protected void carregarDoArquivo() {
        if (!Files.exists(arquivo)) {
            return;
        }

        try {
            List<String[]> registros = ArquivoCsv.ler(arquivo);

            if (registros.isEmpty()) {
                return;
            }

            if (!mapper.aceitaCabecalho(registros.get(0), cabecalho)) {
                throw new IllegalArgumentException("Cabeçalho inválido no arquivo " + arquivo.getFileName());
            }

            for (int i = 1; i < registros.size(); i++) {
                String[] colunas = registros.get(i);

                if (colunas.length != cabecalho.length) {
                    throw new IllegalArgumentException("Quantidade de colunas inválida na linha " + (i + 1));
                }

                T entidade = mapper.deColunas(colunas);
                String id = obterIdentificador(entidade);

                if (id == null || id.trim().isEmpty()) {
                    throw new IllegalArgumentException("Registro sem identificador na linha " + (i + 1));
                }

                if (cacheEmMemoria.containsKey(id)) {
                    throw new IllegalArgumentException("Identificador duplicado: " + id);
                }

                cacheEmMemoria.put(id, entidade);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao ler o arquivo " + arquivo.getFileName(), e);
        }
    }

    protected void persistirParaArquivo() {
        List<String[]> registros = new ArrayList<>();

        for (T entidade : cacheEmMemoria.values()) {
            registros.add(mapper.paraColunas(entidade));
        }

        try {
            ArquivoCsv.gravar(arquivo, cabecalho, registros);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gravar o arquivo " + arquivo.getFileName(), e);
        }
    }

    @Override
    public void salvar(T entidade) {
        validar(entidade);

        String id = validarIdentificador(obterIdentificador(entidade));

        if (cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro já cadastrado: " + id);
        }

        cacheEmMemoria.put(id, entidade);
        persistirParaArquivo();
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }

        return Optional.ofNullable(cacheEmMemoria.get(id.trim()));
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(cacheEmMemoria.values());
    }

    @Override
    public void atualizar(T entidade) {
        validar(entidade);

        String id = validarIdentificador(obterIdentificador(entidade));

        if (!cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro não encontrado: " + id);
        }

        cacheEmMemoria.put(id, entidade);
        persistirParaArquivo();
    }

    @Override
    public void deletar(String id) {
        if (id == null || id.trim().isEmpty()) {
            return;
        }

        cacheEmMemoria.remove(id.trim());
        persistirParaArquivo();
    }

    private void validar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }
    }

    private String validarIdentificador(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador não pode ser vazio.");
        }

        return id.trim();
    }
}
