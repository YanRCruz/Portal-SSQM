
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
import com.ssqm.portal.exception.infrastructure.PersistenciaException;
import com.ssqm.portal.util.PathUtils;

public abstract class GenericDAOFileImpl<T> implements GenericDAO<T, String> {

    private final Path arquivo;
    private final String[] cabecalho;
    private final CsvMapper<T> mapper;

    protected final Map<String, T> cacheEmMemoria = new LinkedHashMap<>();

    protected GenericDAOFileImpl(String nomeArquivo,String[] cabecalho,CsvMapper<T> mapper) {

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

            if (!mapper.aceitaCabecalho(registros.getFirst(), cabecalho)) {
                throw new PersistenciaException("Cabeçalho inválido no arquivo "+ arquivo.getFileName());
            }

            for (int i = 1; i < registros.size(); i++) {
                String[] colunas = registros.get(i);

                if (!mapper.aceitaQuantidadeColunas(colunas, cabecalho.length)) {
                    throw new PersistenciaException("Quantidade de colunas inválida na linha " + (i + 1));
                }

                T entidade;

                try {
                    entidade = mapper.deColunas(colunas);
                } catch (PersistenciaException e) {
                    throw new PersistenciaException("Registro inválido na linha: " + (i+1) + " do arquivo " + arquivo.getFileName());
                }

                String id = obterIdentificador(entidade);

                if (id == null || id.trim().isEmpty()) {
                    throw new PersistenciaException("Registro sem identificador na linha " + (i + 1));
                }

                if (cacheEmMemoria.containsKey(id)) {
                    throw new PersistenciaException("Identificador duplicado: " + id);
                }

                cacheEmMemoria.put(id, entidade);
            }

        } catch (IOException e) {
            throw new PersistenciaException("Erro ao ler o arquivo " + arquivo.getFileName(), e);
        }
    }

    private void persistirParaArquivo(Map<String, T> dados) {
        List<String[]> registros = new ArrayList<>();

        for (T entidade : dados.values()) {
            registros.add(mapper.paraColunas(entidade));
        }

        try {
            ArquivoCsv.gravar(arquivo, cabecalho, registros);
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao gravar o arquivo " + arquivo.getFileName(), e);
        }
    }

    protected T copiarEntidade(T entidade) {
        if (entidade == null) {
            return null;
        }
        return mapper.deColunas(mapper.paraColunas(entidade));
    }

    @Override
    public void salvar(T entidade) {
        validar(entidade);

        T copia = copiarEntidade(entidade);
        String id = validarIdentificador(obterIdentificador(copia));

        if (cacheEmMemoria.containsKey(id)) {
            throw new PersistenciaException("Registro já cadastrado: " + id);
        }

        Map<String, T> novosDados = new LinkedHashMap<>(cacheEmMemoria);
        novosDados.put(id, copia);
        persistirParaArquivo(novosDados);
        cacheEmMemoria.put(id, copia);
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }

        return Optional.ofNullable(copiarEntidade(cacheEmMemoria.get(id.trim())));
    }

    @Override
    public List<T> listarTodos() {
        List<T> resultado = new ArrayList<>();
        for (T entidade : cacheEmMemoria.values()) {
            resultado.add(copiarEntidade(entidade));
        }
        return resultado;
    }

    @Override
    public void atualizar(T entidade) {
        validar(entidade);

        T copia = copiarEntidade(entidade);
        String id = validarIdentificador(obterIdentificador(copia));

        if (!cacheEmMemoria.containsKey(id)) {
            throw new PersistenciaException("Registro não encontrado: " + id);
        }

        Map<String, T> novosDados = new LinkedHashMap<>(cacheEmMemoria);
        novosDados.put(id, copia);
        persistirParaArquivo(novosDados);
        cacheEmMemoria.put(id, copia);
    }

    @Override
    public void deletar(String id) {
        if (id == null || id.trim().isEmpty()) {
            return;
        }

        String idLimpo = id.trim();
        if (!cacheEmMemoria.containsKey(idLimpo)) {
            return;
        }

        Map<String, T> novosDados = new LinkedHashMap<>(cacheEmMemoria);
        novosDados.remove(idLimpo);
        persistirParaArquivo(novosDados);
        cacheEmMemoria.remove(idLimpo);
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
