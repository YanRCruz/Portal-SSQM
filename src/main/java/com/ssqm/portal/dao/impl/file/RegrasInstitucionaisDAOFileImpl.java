package com.ssqm.portal.dao.impl.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.impl.ArquivoCsv;
import com.ssqm.portal.dao.interfaces.RegrasInstitucionaisDAO;
import com.ssqm.portal.dao.mappers.RegrasInstitucionaisMapper;
import com.ssqm.portal.exception.infrastructure.PersistenciaException;
import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.util.PathUtils;

public class RegrasInstitucionaisDAOFileImpl implements RegrasInstitucionaisDAO {

    private final Path arquivo = PathUtils.getCaminhoArquivo("regras_institucionais.csv");
    private final RegrasInstitucionaisMapper mapper = new RegrasInstitucionaisMapper();
    private RegrasInstitucionais regrasAtuais;

    public RegrasInstitucionaisDAOFileImpl() {
        carregarDoArquivo();
    }

    private void carregarDoArquivo() {
        if (!Files.exists(arquivo)) {
            return;
        }

        try {
            List<String[]> registros = ArquivoCsv.ler(arquivo);

            if (registros.isEmpty()) {
                return;
            }

            if (!mapper.aceitaCabecalho(registros.get(0), RegrasInstitucionaisMapper.CABECALHO)) {
                throw new IllegalArgumentException("Cabeçalho inválido no arquivo " + arquivo.getFileName());
            }

            if (registros.size() > 2) {
                throw new IllegalArgumentException("O arquivo deve conter apenas uma configuração institucional.");
            }

            if (registros.size() == 2) {
                regrasAtuais = mapper.deColunas(registros.get(1));
            }
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao ler o arquivo " + arquivo.getFileName(), e);
        }
    }

    @Override
    public Optional<RegrasInstitucionais> buscar() {
        return Optional.ofNullable(regrasAtuais);
    }

    @Override
    public void salvarOuAtualizar(RegrasInstitucionais regras) {
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        List<String[]> registros = new ArrayList<>();
        registros.add(mapper.paraColunas(regras));

        try {
            ArquivoCsv.gravar(arquivo, RegrasInstitucionaisMapper.CABECALHO, registros);
            regrasAtuais = regras;
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao gravar o arquivo " + arquivo.getFileName(), e);
        }
    }
}