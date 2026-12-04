package com.ssqm.portal.dao.impl.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.ssqm.portal.dao.impl.ArquivoCsv;
import com.ssqm.portal.dao.interfaces.GrafoDisciplinasDAO;
import com.ssqm.portal.dao.mappers.GrafoDisciplinasMapper;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.util.PathUtils;

public class GrafoDisciplinasDAOFileImpl implements GrafoDisciplinasDAO {
    private final Path arquivo = PathUtils.getCaminhoArquivo("grafo_disciplinas.csv");
    private final GrafoDisciplinasMapper mapper = new GrafoDisciplinasMapper();
    private GrafoDisciplinas grafo = new GrafoDisciplinas();

    public GrafoDisciplinasDAOFileImpl() {
        carregarArquivo();
    }

    private void carregarArquivo() {
        if (!Files.exists(arquivo)) return;
        try {
            List<String[]> linhas = ArquivoCsv.ler(arquivo);
            if (!linhas.isEmpty() && "TIPO".equals(linhas.get(0)[0])) {
                linhas.remove(0);
            }
            grafo = mapper.deLinhas(linhas);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler o grafo curricular.", e);
        }
    }

    @Override
    public synchronized GrafoDisciplinas carregar() {
        return grafo;
    }

    @Override
    public synchronized void salvar(GrafoDisciplinas novoGrafo) {
        if (novoGrafo == null) throw new IllegalArgumentException("O grafo não pode ser nulo.");
        try {
            ArquivoCsv.gravar(arquivo, GrafoDisciplinasMapper.CABECALHO, mapper.paraLinhas(novoGrafo));
            grafo = novoGrafo;
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível salvar o grafo curricular.", e);
        }
    }
}
