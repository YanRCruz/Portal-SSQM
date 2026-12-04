package com.ssqm.portal.dao.impl.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.impl.ArquivoCsv;
import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.dao.mappers.DiarioAvaliacoesMapper;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.util.PathUtils;

public class DiarioAvaliacoesDAOFileImpl implements DiarioAvaliacoesDAO {
    private final Path arquivo = PathUtils.getCaminhoArquivo("diarios_avaliacoes.csv");
    private final Map<String, DiarioAvaliacoes> cache = new HashMap<>();
    private final DiarioAvaliacoesMapper mapper = new DiarioAvaliacoesMapper();

    public DiarioAvaliacoesDAOFileImpl() {
        carregar();
    }

    private void carregar() {
        if (!Files.exists(arquivo)) return;
        try {
            List<String[]> linhas = ArquivoCsv.ler(arquivo);
            for (int i = 0; i < linhas.size(); i++) {
                String[] colunas = linhas.get(i);
                if (i == 0 && colunas.length > 0 && "TURMA_ID".equals(colunas[0])) continue;
                DiarioAvaliacoes diario = mapper.deColunas(colunas);
                cache.put(colunas[0], diario);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler os diários de avaliações.", e);
        }
    }

    private void persistir() {
        List<String[]> linhas = new ArrayList<>();
        for (Map.Entry<String, DiarioAvaliacoes> entrada : cache.entrySet()) {
            linhas.add(mapper.paraColunas(entrada.getKey(), entrada.getValue()));
        }
        try {
            ArquivoCsv.gravar(arquivo, DiarioAvaliacoesMapper.CABECALHO, linhas);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível salvar os diários de avaliações.", e);
        }
    }

    @Override
    public synchronized void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (cache.containsKey(turmaId)) throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
        cache.put(turmaId, diario);
        persistir();
    }

    @Override
    public synchronized Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId) {
        return Optional.ofNullable(cache.get(turmaId));
    }

    @Override
    public synchronized List<DiarioAvaliacoes> listarTodos() {
        return new ArrayList<>(cache.values());
    }

    @Override
    public synchronized void atualizar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (!cache.containsKey(turmaId)) throw new IllegalArgumentException("Diário não encontrado: " + turmaId);
        cache.put(turmaId, diario);
        persistir();
    }

    @Override
    public synchronized void deletar(String turmaId) {
        if (cache.remove(turmaId) != null) persistir();
    }

    private void validar(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || turmaId.trim().isEmpty() || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }
    }
}
