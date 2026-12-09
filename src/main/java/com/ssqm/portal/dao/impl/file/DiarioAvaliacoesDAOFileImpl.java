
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
import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.dao.mappers.DiarioAvaliacoesMapper;
import com.ssqm.portal.exception.infrastructure.PersistenciaException;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.util.PathUtils;

public class DiarioAvaliacoesDAOFileImpl implements DiarioAvaliacoesDAO {

    private final Path arquivo = PathUtils.getCaminhoArquivo("diarios_avaliacoes.csv");

    private final Map<String, DiarioAvaliacoes> cache = new LinkedHashMap<>();

    private final DiarioAvaliacoesMapper mapper = new DiarioAvaliacoesMapper();

    public DiarioAvaliacoesDAOFileImpl() {
        carregar();
    }

    private void carregar() {
        if (!Files.exists(arquivo)) {
            return;
        }

        try {
            List<String[]> linhas = ArquivoCsv.ler(arquivo);

            if (linhas.isEmpty()) {
                return;
            }

            if (!mapper.aceitaCabecalho(linhas.getFirst(),DiarioAvaliacoesMapper.CABECALHO)) {
                throw new PersistenciaException("Cabeçalho inválido no arquivo de diários.");
            }

            for (int i = 1; i < linhas.size(); i++) {
                String[] colunas = linhas.get(i);

                DiarioAvaliacoes diario = mapper.deColunas(colunas);
                String turmaId = colunas[0];

                if (cache.containsKey(turmaId)) {
                    throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
                }

                cache.put(turmaId, diario);
            }

        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível ler os diários de avaliações.", e);
        }
    }

    private void persistir() {
        List<String[]> linhas = new ArrayList<>();

        for (Map.Entry<String, DiarioAvaliacoes> entrada : cache.entrySet()) {
            linhas.add(mapper.paraColunas(entrada.getKey(),entrada.getValue()));
        }

        try {
            ArquivoCsv.gravar(arquivo,DiarioAvaliacoesMapper.CABECALHO,linhas);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível salvar os diários de avaliações.", e);
        }
    }

    @Override
    public void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);

        if (cache.containsKey(turmaId)) {
            throw new PersistenciaException("Já existe diário para a turma: " + turmaId);
        }

        cache.put(turmaId, diario);
        persistir();
    }

    @Override
    public Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId) {
        if (turmaId == null || turmaId.trim().isEmpty()) {
            return Optional.empty();
        }

        return Optional.ofNullable(cache.get(turmaId.trim()));
    }

    @Override
    public List<DiarioAvaliacoes> listarTodos() {
        return new ArrayList<>(cache.values());
    }

    @Override
    public void atualizar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);

        if (!cache.containsKey(turmaId)) {
            throw new PersistenciaException("Diário não encontrado: " + turmaId);
        }

        cache.put(turmaId, diario);
        persistir();
    }

    @Override
    public void deletar(String turmaId) {
        if (turmaId == null || turmaId.trim().isEmpty()) {
            return;
        }

        if (cache.containsKey(turmaId)) {
            cache.remove(turmaId);
            persistir();
        }
    }

    private void validar(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || turmaId.trim().isEmpty()|| diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }

        if (!turmaId.trim().equals(diario.getId())) {
            throw new PersistenciaException("O ID do diário deve corresponder ao ID da turma.");
        }
    }
}
