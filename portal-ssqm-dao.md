
## Arquivo: src\main\java\com\ssqm\portal\dao\DAOs.java
```java
package com.ssqm.portal.dao;

import com.ssqm.portal.dao.interfaces.*;

public class DAOs {

    private final RegrasInstitucionaisDAO regrasInstitucionais;
    private final CampusDAO campi;
    private final DepartamentoDAO departamentos;
    private final CursoDAO cursos;
    private final DisciplinaDAO disciplinas;
    private final MatrizCurricularDAO matrizes;
    private final DiarioAvaliacoesDAO diarios;
    private final TurmaDAO turmas;
    private final MatriculaDAO matriculas;
    private final UsuarioDAO usuarios;
    private final PapelInstitucionalDAO papeis;
    private final PresencaDAO presencas;
    private final SetorDAO setores;
    private final MandatoGestaoDAO mandatos;
    private final RegraEquivalenciaDAO regrasEquivalencia;
    private final AproveitamentoEstudosDAO aproveitamentos;

    public DAOs(
        RegrasInstitucionaisDAO regrasInstitucionais,
        CampusDAO campi,
        DepartamentoDAO departamentos,
        CursoDAO cursos,
        DisciplinaDAO disciplinas,
        MatrizCurricularDAO matrizes,
        DiarioAvaliacoesDAO diarios,
        TurmaDAO turmas,
        MatriculaDAO matriculas,
        UsuarioDAO usuarios,
        PapelInstitucionalDAO papeis,
        PresencaDAO presencas,
        SetorDAO setores,
        MandatoGestaoDAO mandatos,
        RegraEquivalenciaDAO regrasEquivalencia,
        AproveitamentoEstudosDAO aproveitamentos
    ) {
        if (
            regrasInstitucionais == null ||
            campi == null ||
            departamentos == null ||
            cursos == null ||
            disciplinas == null ||
            matrizes == null ||
            diarios == null ||
            turmas == null ||
            matriculas == null ||
            usuarios == null ||
            papeis == null ||
            presencas == null ||
            setores == null ||
            mandatos == null ||
            regrasEquivalencia == null ||
            aproveitamentos == null
        ) {
            throw new IllegalArgumentException("Todos os DAOs devem ser informados.");
        }

        this.regrasInstitucionais = regrasInstitucionais;
        this.campi = campi;
        this.departamentos = departamentos;
        this.cursos = cursos;
        this.disciplinas = disciplinas;
        this.matrizes = matrizes;
        this.diarios = diarios;
        this.turmas = turmas;
        this.matriculas = matriculas;
        this.usuarios = usuarios;
        this.papeis = papeis;
        this.presencas = presencas;
        this.setores = setores;
        this.mandatos = mandatos;
        this.regrasEquivalencia = regrasEquivalencia;
        this.aproveitamentos = aproveitamentos;
    }

    public RegrasInstitucionaisDAO regrasInstitucionais() {
        return regrasInstitucionais;
    }

    public CampusDAO campi() {
        return campi;
    }

    public DepartamentoDAO departamentos() {
        return departamentos;
    }

    public CursoDAO cursos() {
        return cursos;
    }

    public DisciplinaDAO disciplinas() {
        return disciplinas;
    }

    public MatrizCurricularDAO matrizes() {
        return matrizes;
    }

    public DiarioAvaliacoesDAO diarios() {
        return diarios;
    }

    public TurmaDAO turmas() {
        return turmas;
    }

    public MatriculaDAO matriculas() {
        return matriculas;
    }

    public UsuarioDAO usuarios() {
        return usuarios;
    }

    public PapelInstitucionalDAO papeis() {
        return papeis;
    }

    public PresencaDAO presencas() {
        return presencas;
    }

    public SetorDAO setores() {
        return setores;
    }

    public MandatoGestaoDAO mandatos() {
        return mandatos;
    }

    public RegraEquivalenciaDAO regrasEquivalencia() {
        return regrasEquivalencia;
    }

    public AproveitamentoEstudosDAO aproveitamentos() {
        return aproveitamentos;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\GerenciadorDados.java
```java
package com.ssqm.portal.dao;

import com.ssqm.portal.dao.impl.file.*;
import com.ssqm.portal.dao.impl.memory.*;

public final class GerenciadorDados {

    private GerenciadorDados() {
    }

    public static DAOs criar(ModoPersistencia modo) {
        if (modo == null) {
            throw new IllegalArgumentException("O modo de persistência não pode ser nulo.");
        }

        if (modo == ModoPersistencia.ARQUIVO_CSV) {
            return new DAOs(
                new RegrasInstitucionaisDAOFileImpl(),
                new CampusDAOFileImpl(),
                new DepartamentoDAOFileImpl(),
                new CursoDAOFileImpl(),
                new DisciplinaDAOFileImpl(),
                new MatrizCurricularDAOFileImpl(),
                new DiarioAvaliacoesDAOFileImpl(),
                new TurmaDAOFileImpl(),
                new MatriculaDAOFileImpl(),
                new UsuarioDAOFileImpl(),
                new PapelInstitucionalDAOFileImpl(),
                new PresencaDAOFileImpl(),
                new SetorDAOFileImpl(),
                new MandatoGestaoDAOFileImpl(),
                new RegraEquivalenciaDAOFileImpl(),
                new AproveitamentoEstudosDAOFileImpl()
            );
        }

        return new DAOs(
            new RegrasInstitucionaisDAOMemoryImpl(),
            new CampusDAOMemoryImpl(),
            new DepartamentoDAOMemoryImpl(),
            new CursoDAOMemoryImpl(),
            new DisciplinaDAOMemoryImpl(),
            new MatrizCurricularDAOMemoryImpl(),
            new DiarioAvaliacoesDAOMemoryImpl(),
            new TurmaDAOMemoryImpl(),
            new MatriculaDAOMemoryImpl(),
            new UsuarioDAOMemoryImpl(),
            new PapelInstitucionalDAOMemoryImpl(),
            new PresencaDAOMemoryImpl(),
            new SetorDAOMemoryImpl(),
            new MandatoGestaoDAOMemoryImpl(),
            new RegraEquivalenciaDAOMemoryImpl(),
            new AproveitamentoEstudosDAOMemoryImpl()
        );
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\ModoPersistencia.java
```java
package com.ssqm.portal.dao;

public enum ModoPersistencia {

    MEMORIA,
    ARQUIVO_CSV

}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\ArquivoCsv.java
```java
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
```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\AproveitamentoEstudosDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.AproveitamentoEstudosDAO;
import com.ssqm.portal.dao.mappers.AproveitamentoEstudosMapper;
import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public class AproveitamentoEstudosDAOFileImpl extends GenericDAOFileImpl<AproveitamentoEstudos> implements AproveitamentoEstudosDAO {

    public AproveitamentoEstudosDAOFileImpl() {
        super("aproveitamentos-estudos.csv", AproveitamentoEstudosMapper.CABECALHO, new AproveitamentoEstudosMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(AproveitamentoEstudos entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\CampusDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.mappers.CampusMapper;
import com.ssqm.portal.model.entities.Campus;

public class CampusDAOFileImpl extends GenericDAOFileImpl<Campus> implements CampusDAO {

    public CampusDAOFileImpl() {
        super("campi.csv", CampusMapper.CABECALHO, new CampusMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Campus entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\CursoDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.mappers.CursoMapper;
import com.ssqm.portal.model.entities.Curso;

public class CursoDAOFileImpl extends GenericDAOFileImpl<Curso> implements CursoDAO {

    public CursoDAOFileImpl() {
        super("cursos.csv", CursoMapper.CABECALHO, new CursoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Curso entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\DepartamentoDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.mappers.DepartamentoMapper;
import com.ssqm.portal.model.entities.Departamento;

public class DepartamentoDAOFileImpl extends GenericDAOFileImpl<Departamento> implements DepartamentoDAO {

    public DepartamentoDAOFileImpl() {
        super("departamentos.csv", DepartamentoMapper.CABECALHO, new DepartamentoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Departamento entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\DiarioAvaliacoesDAOFileImpl.java
```java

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

            if (!mapper.aceitaCabecalho(linhas.get(0),DiarioAvaliacoesMapper.CABECALHO)) {
                throw new IllegalArgumentException("Cabeçalho inválido no arquivo de diários.");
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
            throw new IllegalStateException("Não foi possível ler os diários de avaliações.", e);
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
            throw new IllegalStateException("Não foi possível salvar os diários de avaliações.", e);
        }
    }

    @Override
    public void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);

        if (cache.containsKey(turmaId)) {
            throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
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
            throw new IllegalArgumentException("Diário não encontrado: " + turmaId);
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
            throw new IllegalArgumentException("O ID do diário deve corresponder ao ID da turma.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\DisciplinaDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.mappers.DisciplinaMapper;
import com.ssqm.portal.model.entities.Disciplina;

public class DisciplinaDAOFileImpl extends GenericDAOFileImpl<Disciplina> implements DisciplinaDAO {

    public DisciplinaDAOFileImpl() {
        super("disciplinas.csv", DisciplinaMapper.CABECALHO, new DisciplinaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Disciplina disciplina) {
        return disciplina.getCodigo();
    }

    @Override
    public Optional<Disciplina> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        return buscarPorId(codigo.trim().toUpperCase(Locale.ROOT));
    }

    @Override
    public List<Disciplina> listarAtivas() {
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.isAtivo()) {
                resultado.add(disciplina);
            }
        }
        return resultado;
    }

    @Override
    public List<Disciplina> listarPorDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.getDepartamentoId().equals(departamentoId.trim())) {
                resultado.add(disciplina);
            }
        }
        return resultado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\GenericDAOFileImpl.java
```java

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

            if (!mapper.aceitaCabecalho(registros.get(0), cabecalho)) {
                throw new IllegalArgumentException("Cabeçalho inválido no arquivo "+ arquivo.getFileName());
            }

            for (int i = 1; i < registros.size(); i++) {
                String[] colunas = registros.get(i);

                if (colunas.length != cabecalho.length) {
                    throw new IllegalArgumentException("Quantidade de colunas inválida na linha "+ (i + 1));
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

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\MandatoGestaoDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.dao.mappers.MandatoGestaoMapper;
import com.ssqm.portal.model.entities.MandatoGestao;

public class MandatoGestaoDAOFileImpl extends GenericDAOFileImpl<MandatoGestao> implements MandatoGestaoDAO {

    public MandatoGestaoDAOFileImpl() {
        super("mandatos-gestao.csv", MandatoGestaoMapper.CABECALHO, new MandatoGestaoMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MandatoGestao entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\MatriculaDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.dao.mappers.MatriculaMapper;
import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;

public class MatriculaDAOFileImpl extends GenericDAOFileImpl<MatriculaTurma> implements MatriculaDAO {

    public MatriculaDAOFileImpl() {
        super("matriculas.csv", MatriculaMapper.CABECALHO, new MatriculaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MatriculaTurma matricula) {
        return matricula.getId();
    }

    @Override
    public List<MatriculaTurma> listarPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorTurma(String turmaId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getSituacao() == situacao) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarEmCursoPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getSituacao() == SituacaoMatriculaTurma.EM_CURSO) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId) {
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getTurmaId().equals(turmaId)) {
                return Optional.of(matricula);
            }
        }
        return Optional.empty();
    }

    @Override
    public int contarPorTurma(String turmaId) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                quantidade++;
            }
        }
        return quantidade;
    }

    @Override
    public int contarPorTurmaESituacao(String turmaId, SituacaoMatriculaTurma situacao) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId) && matricula.getSituacao() == situacao) {
                quantidade++;
            }
        }
        return quantidade;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\MatrizCurricularDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.mappers.MatrizCurricularMapper;
import com.ssqm.portal.model.entities.MatrizCurricular;

public class MatrizCurricularDAOFileImpl extends GenericDAOFileImpl<MatrizCurricular> implements MatrizCurricularDAO {

    public MatrizCurricularDAOFileImpl() {
        super("matrizes_curriculares.csv", MatrizCurricularMapper.CABECALHO, new MatrizCurricularMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(MatrizCurricular entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\PapelInstitucionalDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.mappers.PapelInstitucionalMapper;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.Servidor;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.PerfilAcesso;

public class PapelInstitucionalDAOFileImpl
    extends GenericDAOFileImpl<PapelInstitucional>
    implements PapelInstitucionalDAO {

    public PapelInstitucionalDAOFileImpl() {
        super(
            "papeis_institucionais.csv",
            PapelInstitucionalMapper.CABECALHO,
            new PapelInstitucionalMapper()
        );
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(PapelInstitucional papel) {
        return papel.getId();
    }

    @Override
    public List<PapelInstitucional> listarPorUsuario(String idUsuario) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getIdUsuario().equals(idUsuario)) {
                resultado.add(papel);
            }
        }
        return resultado;
    }

    @Override
    public List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getPerfilAcesso() == perfil) {
                resultado.add(papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Discente> listarApenasDiscentes() {
        List<Discente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Discente) {
                resultado.add((Discente) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Docente> listarApenasDocentes() {
        List<Docente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Docente) {
                resultado.add((Docente) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<TAE> listarApenasTAEs() {
        List<TAE> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof TAE) {
                resultado.add((TAE) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Servidor> listarServidores() {
        List<Servidor> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Servidor) {
                resultado.add((Servidor) papel);
            }
        }
        return resultado;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\PresencaDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.mappers.RegistroAulaMapper;
import com.ssqm.portal.model.entities.RegistroAula;

public class PresencaDAOFileImpl extends GenericDAOFileImpl<RegistroAula> implements PresencaDAO {
    public PresencaDAOFileImpl() {
        super("presencas.csv", RegistroAulaMapper.CABECALHO, new RegistroAulaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(RegistroAula registro) { return registro.getId(); }

    @Override
    public List<RegistroAula> listarPorTurma(String turmaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public List<RegistroAula> listarPorMatricula(String matriculaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getPresencas().containsKey(matriculaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data) {
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId) && registro.getData().equals(data)) return Optional.of(registro);
        }
        return Optional.empty();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\RegraEquivalenciaDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.RegraEquivalenciaDAO;
import com.ssqm.portal.dao.mappers.RegraEquivalenciaMapper;
import com.ssqm.portal.model.entities.RegraEquivalencia;

public class RegraEquivalenciaDAOFileImpl extends GenericDAOFileImpl<RegraEquivalencia> implements RegraEquivalenciaDAO {

    public RegraEquivalenciaDAOFileImpl() {
        super("regras-equivalencia.csv", RegraEquivalenciaMapper.CABECALHO, new RegraEquivalenciaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(RegraEquivalencia entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\RegrasInstitucionaisDAOFileImpl.java
```java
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
            throw new IllegalStateException("Erro ao ler o arquivo " + arquivo.getFileName(), e);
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
            throw new IllegalStateException("Erro ao gravar o arquivo " + arquivo.getFileName(), e);
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\SetorDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.dao.mappers.SetorMapper;
import com.ssqm.portal.model.entities.Setor;

public class SetorDAOFileImpl extends GenericDAOFileImpl<Setor> implements SetorDAO {

    public SetorDAOFileImpl() {
        super("setores.csv", SetorMapper.CABECALHO, new SetorMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Setor entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\TurmaDAOFileImpl.java
```java
package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.dao.mappers.TurmaMapper;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaDAOFileImpl extends GenericDAOFileImpl<Turma> implements TurmaDAO {

    public TurmaDAOFileImpl() {
        super("turmas.csv", TurmaMapper.CABECALHO, new TurmaMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Turma turma) {
        return turma.getId();
    }

    @Override
    public Optional<Turma> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return Optional.of(turma);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Turma> listarPorDisciplina(String disciplinaId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDisciplinaId().equals(disciplinaId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorDocente(String docenteId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDocentesId().contains(docenteId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorPeriodo(PeriodoLetivo periodo) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getPeriodo().equals(periodo)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\file\UsuarioDAOFileImpl.java
```java

package com.ssqm.portal.dao.impl.file;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.dao.mappers.UsuarioMapper;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;

public class UsuarioDAOFileImpl extends GenericDAOFileImpl<Usuario> implements UsuarioDAO {

    public UsuarioDAOFileImpl() {
        super("usuarios.csv",UsuarioMapper.CABECALHO,new UsuarioMapper());
        carregarDoArquivo();
    }

    @Override
    protected String obterIdentificador(Usuario usuario) {
        return normalizarCpf(usuario.getCpf().numero());
    }

    @Override
    public Optional<Usuario> buscarPorCpf(String cpf) {
        return buscarPorId(normalizarCpf(cpf));
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return Optional.empty();
        }

        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.getEmail().endereco().equalsIgnoreCase(email.trim())) {
                return Optional.of(usuario);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Usuario> listarAtivos() {
        List<Usuario> ativos = new ArrayList<>();

        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.isAtivo()) {
                ativos.add(usuario);
            }
        }

        return ativos;
    }

    @Override
    public void alterarTrocaSenhaPendente(String cpf,boolean pendente) {
        Optional<Usuario> resultado = buscarPorCpf(cpf);

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado: " + cpf);
        }

        Usuario usuario = resultado.get();
        usuario.setTrocaSenhaPendente(pendente);
        atualizar(usuario);
    }

    private String normalizarCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            return "";
        }

        return new CPF(cpf).numero();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\AproveitamentoEstudosDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.AproveitamentoEstudosDAO;
import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public class AproveitamentoEstudosDAOMemoryImpl extends GenericDAOMemoryImpl<AproveitamentoEstudos> implements AproveitamentoEstudosDAO {
    @Override
    protected String obterIdentificador(AproveitamentoEstudos entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\CampusDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.model.entities.Campus;

public class CampusDAOMemoryImpl extends GenericDAOMemoryImpl<Campus> implements CampusDAO {
    @Override
    protected String obterIdentificador(Campus entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\CursoDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.model.entities.Curso;

public class CursoDAOMemoryImpl extends GenericDAOMemoryImpl<Curso> implements CursoDAO {
    @Override
    protected String obterIdentificador(Curso entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\DepartamentoDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.model.entities.Departamento;

public class DepartamentoDAOMemoryImpl extends GenericDAOMemoryImpl<Departamento> implements DepartamentoDAO {
    @Override
    protected String obterIdentificador(Departamento entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\DiarioAvaliacoesDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;

public class DiarioAvaliacoesDAOMemoryImpl implements DiarioAvaliacoesDAO {
    private final Map<String, DiarioAvaliacoes> cache = new HashMap<>();

    @Override
    public synchronized void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (cache.containsKey(turmaId)) throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
        cache.put(turmaId, diario);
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
    }

    @Override
    public synchronized void deletar(String turmaId) {
        cache.remove(turmaId);
    }

    private void validar(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || turmaId.trim().isEmpty() || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\DisciplinaDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.model.entities.Disciplina;

public class DisciplinaDAOMemoryImpl extends GenericDAOMemoryImpl<Disciplina> implements DisciplinaDAO {

    @Override
    protected String obterIdentificador(Disciplina disciplina) {
        return disciplina.getCodigo();
    }

    @Override
    public Optional<Disciplina> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        return buscarPorId(codigo.trim().toUpperCase(Locale.ROOT));
    }

    @Override
    public List<Disciplina> listarAtivas() {
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.isAtivo()) {
                resultado.add(disciplina);
            }
        }
        return resultado;
    }

    @Override
    public List<Disciplina> listarPorDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        List<Disciplina> resultado = new ArrayList<>();
        for (Disciplina disciplina : cacheEmMemoria.values()) {
            if (disciplina.getDepartamentoId().equals(departamentoId.trim())) {
                resultado.add(disciplina);
            }
        }
        return resultado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\GenericDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.GenericDAO;

public abstract class GenericDAOMemoryImpl<T> implements GenericDAO<T, String> {

    protected final Map<String, T> cacheEmMemoria = new LinkedHashMap<>();

    protected abstract String obterIdentificador(T entidade);

    @Override
    public void salvar(T entidade) {
        validar(entidade);

        String id = validarIdentificador(obterIdentificador(entidade));

        if (cacheEmMemoria.containsKey(id)) {
            throw new IllegalArgumentException("Registro já cadastrado: " + id);
        }

        cacheEmMemoria.put(id, entidade);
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
    }

    @Override
    public void deletar(String id) {
        if (id != null && !id.trim().isEmpty()) {
            cacheEmMemoria.remove(id.trim());
        }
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

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\MandatoGestaoDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.model.entities.MandatoGestao;

public class MandatoGestaoDAOMemoryImpl extends GenericDAOMemoryImpl<MandatoGestao> implements MandatoGestaoDAO {
    @Override
    protected String obterIdentificador(MandatoGestao entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\MatriculaDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;

public class MatriculaDAOMemoryImpl extends GenericDAOMemoryImpl<MatriculaTurma> implements MatriculaDAO {

    @Override
    protected String obterIdentificador(MatriculaTurma matricula) {
        return matricula.getId();
    }

    @Override
    public List<MatriculaTurma> listarPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorTurma(String turmaId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getSituacao() == situacao) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarEmCursoPorDiscente(String discenteId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getSituacao() == SituacaoMatriculaTurma.EM_CURSO) {
                resultado.add(matricula);
            }
        }
        return resultado;
    }

    @Override
    public Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId) {
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getTurmaId().equals(turmaId)) {
                return Optional.of(matricula);
            }
        }
        return Optional.empty();
    }

    @Override
    public int contarPorTurma(String turmaId) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                quantidade++;
            }
        }
        return quantidade;
    }

    @Override
    public int contarPorTurmaESituacao(String turmaId, SituacaoMatriculaTurma situacao) {
        int quantidade = 0;
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId) && matricula.getSituacao() == situacao) {
                quantidade++;
            }
        }
        return quantidade;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\MatrizCurricularDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.model.entities.MatrizCurricular;

public class MatrizCurricularDAOMemoryImpl extends GenericDAOMemoryImpl<MatrizCurricular> implements MatrizCurricularDAO {
    @Override
    protected String obterIdentificador(MatrizCurricular entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\PapelInstitucionalDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.Servidor;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.PerfilAcesso;

public class PapelInstitucionalDAOMemoryImpl
        extends GenericDAOMemoryImpl<PapelInstitucional>
        implements PapelInstitucionalDAO {

    @Override
    protected String obterIdentificador(PapelInstitucional papel) {
        return papel.getId();
    }

    @Override
    public List<PapelInstitucional> listarPorUsuario(String idUsuario) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getIdUsuario().equals(idUsuario)) {
                resultado.add(papel);
            }
        }
        return resultado;
    }

    @Override
    public List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getPerfilAcesso() == perfil) {
                resultado.add(papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Discente> listarApenasDiscentes() {
        List<Discente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Discente) {
                resultado.add((Discente) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Docente> listarApenasDocentes() {
        List<Docente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Docente) {
                resultado.add((Docente) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<TAE> listarApenasTAEs() {
        List<TAE> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof TAE) {
                resultado.add((TAE) papel);
            }
        }
        return resultado;
    }

    @Override
    public List<Servidor> listarServidores() {
        List<Servidor> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Servidor) {
                resultado.add((Servidor) papel);
            }
        }
        return resultado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\PresencaDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.model.entities.RegistroAula;

public class PresencaDAOMemoryImpl extends GenericDAOMemoryImpl<RegistroAula> implements PresencaDAO {
    @Override
    protected String obterIdentificador(RegistroAula registro) { return registro.getId(); }

    @Override
    public List<RegistroAula> listarPorTurma(String turmaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public List<RegistroAula> listarPorMatricula(String matriculaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getPresencas().containsKey(matriculaId)) resultado.add(registro);
        }
        return resultado;
    }

    @Override
    public Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data) {
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId) && registro.getData().equals(data)) return Optional.of(registro);
        }
        return Optional.empty();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\RegraEquivalenciaDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.RegraEquivalenciaDAO;
import com.ssqm.portal.model.entities.RegraEquivalencia;

public class RegraEquivalenciaDAOMemoryImpl extends GenericDAOMemoryImpl<RegraEquivalencia> implements RegraEquivalenciaDAO {
    @Override
    protected String obterIdentificador(RegraEquivalencia entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\RegrasInstitucionaisDAOMemoryImpl.java
```java

package com.ssqm.portal.dao.impl.memory;

import java.util.Optional;

import com.ssqm.portal.dao.interfaces.RegrasInstitucionaisDAO;
import com.ssqm.portal.model.entities.RegrasInstitucionais;

public class RegrasInstitucionaisDAOMemoryImpl implements RegrasInstitucionaisDAO {

    private RegrasInstitucionais regrasAtuais;

    @Override
    public Optional<RegrasInstitucionais> buscar() {
        return Optional.ofNullable(regrasAtuais);
    }

    @Override
    public void salvarOuAtualizar(RegrasInstitucionais regras) {
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        regrasAtuais = regras;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\SetorDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.model.entities.Setor;

public class SetorDAOMemoryImpl extends GenericDAOMemoryImpl<Setor> implements SetorDAO {
    @Override
    protected String obterIdentificador(Setor entidade) {
        return entidade.getId();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\TurmaDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaDAOMemoryImpl extends GenericDAOMemoryImpl<Turma> implements TurmaDAO {

    @Override
    protected String obterIdentificador(Turma turma) {
        return turma.getId();
    }

    @Override
    public Optional<Turma> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return Optional.of(turma);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Turma> listarPorDisciplina(String disciplinaId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDisciplinaId().equals(disciplinaId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorDocente(String docenteId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDocentesId().contains(docenteId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorPeriodo(PeriodoLetivo periodo) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getPeriodo().equals(periodo)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\impl\memory\UsuarioDAOMemoryImpl.java
```java
package com.ssqm.portal.dao.impl.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;

public class UsuarioDAOMemoryImpl extends GenericDAOMemoryImpl<Usuario> implements UsuarioDAO {

    @Override
    protected String obterIdentificador(Usuario usuario) {
        return normalizarCpf(usuario.getCpf().numero());
    }

    @Override
    public Optional<Usuario> buscarPorCpf(String cpf) {
        return buscarPorId(normalizarCpf(cpf));
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }

        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.getEmail().endereco().equalsIgnoreCase(email.trim())) {
                return Optional.of(usuario);
            }
        }

        return Optional.empty();
    }

    @Override
    public void alterarTrocaSenhaPendente(String cpf, boolean pendente) {
        Optional<Usuario> resultado = buscarPorCpf(cpf);
        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Usuario nao encontrado para o CPF informado.");
        }
        resultado.get().setTrocaSenhaPendente(pendente);
    }

    @Override
    public List<Usuario> listarAtivos() {
        List<Usuario> ativos = new ArrayList<>();
        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.isAtivo()) {
                ativos.add(usuario);
            }
        }
        return ativos;
    }

    private String normalizarCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) return "";
        return new CPF(cpf).numero();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\AproveitamentoEstudosDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public interface AproveitamentoEstudosDAO extends GenericDAO<AproveitamentoEstudos, String> {
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\CampusDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Campus;

public interface CampusDAO extends GenericDAO<Campus, String> {

}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\CursoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Curso;

public interface CursoDAO extends GenericDAO<Curso, String> {

}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\DepartamentoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Departamento;

public interface DepartamentoDAO extends GenericDAO<Departamento, String> {

}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\DiarioAvaliacoesDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.DiarioAvaliacoes;

public interface DiarioAvaliacoesDAO {

    void salvar(String turmaId, DiarioAvaliacoes diario);

    Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId);

    List<DiarioAvaliacoes> listarTodos();

    void atualizar(String turmaId, DiarioAvaliacoes diario);

    void deletar(String turmaId);
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\DisciplinaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Disciplina;

import java.util.List;
import java.util.Optional;

public interface DisciplinaDAO extends GenericDAO<Disciplina, String> {
    Optional<Disciplina> buscarPorCodigo(String codigo);
    
    List<Disciplina> listarAtivas();
    List<Disciplina> listarPorDepartamento(String departamentoId);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\GenericDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

public interface GenericDAO<T, ID> {

    void salvar(T entidade);

    Optional<T> buscarPorId(ID id);

    List<T> listarTodos();

    void atualizar(T entidade);

    void deletar(ID id);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\MandatoGestaoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MandatoGestao;

public interface MandatoGestaoDAO extends GenericDAO<MandatoGestao, String> {
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\MatriculaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;

public interface MatriculaDAO extends GenericDAO<MatriculaTurma, String> {

    List<MatriculaTurma> listarPorDiscente(String discenteId);

    List<MatriculaTurma> listarPorTurma(String turmaId);

    List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao);

    List<MatriculaTurma> listarEmCursoPorDiscente(String discenteId);

    Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId);

    int contarPorTurma(String turmaId);

    int contarPorTurmaESituacao(String turmaId, SituacaoMatriculaTurma situacao);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\MatrizCurricularDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MatrizCurricular;

public interface MatrizCurricularDAO extends GenericDAO<MatrizCurricular, String> {

}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\PapelInstitucionalDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;

import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.Servidor;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.PerfilAcesso;

public interface PapelInstitucionalDAO extends GenericDAO<PapelInstitucional, String> {

    List<PapelInstitucional> listarPorUsuario(String idUsuario);

    List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil);

    List<Discente> listarApenasDiscentes();

    List<Docente> listarApenasDocentes();

    List<TAE> listarApenasTAEs();

    List<Servidor> listarServidores();
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\PresencaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.RegistroAula;

public interface PresencaDAO extends GenericDAO<RegistroAula, String> {

    List<RegistroAula> listarPorTurma(String turmaId);

    List<RegistroAula> listarPorMatricula(String matriculaTurmaId);

    Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data);
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\RegraEquivalenciaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.RegraEquivalencia;

public interface RegraEquivalenciaDAO extends GenericDAO<RegraEquivalencia, String> {
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\RegrasInstitucionaisDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.Optional;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public interface RegrasInstitucionaisDAO {
    Optional<RegrasInstitucionais> buscar();
    void salvarOuAtualizar(RegrasInstitucionais regras);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\SetorDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Setor;

public interface SetorDAO extends GenericDAO<Setor, String> {
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\TurmaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public interface TurmaDAO extends GenericDAO<Turma, String> {

    Optional<Turma> buscarPorCodigo(String codigo);

    List<Turma> listarPorDisciplina(String disciplinaId);

    List<Turma> listarPorDocente(String docenteId);

    List<Turma> listarPorPeriodo(PeriodoLetivo periodo);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\interfaces\UsuarioDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.entities.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario, String> {

    Optional<Usuario> buscarPorCpf(String cpf);
    Optional<Usuario> buscarPorEmail(String email);
    List<Usuario> listarAtivos();
    void alterarTrocaSenhaPendente(String cpf, boolean pendente);
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\AproveitamentoEstudosMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.AproveitamentoEstudos;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.StatusAproveitamento;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.util.CsvUtils;

public class AproveitamentoEstudosMapper implements CsvMapper<AproveitamentoEstudos> {

    public static final String[] CABECALHO = {
        "ID", "ATIVO", "DISCENTE_ID", "MATRIZ_ID", "DISCIPLINA_ALVO_ID",
        "ORIGEM_TIPO", "ORIGEM_DADOS", "STATUS", "CARGA_HORARIA",
        "NOTA_TIPO", "NOTA_VALOR", "PERIODO_DEFERIMENTO", "PARECER"
    };

    @Override
    public String[] paraColunas(AproveitamentoEstudos aproveitamento) {
        String tipoOrigem;
        String dadosOrigem;
        OrigemAproveitamento origem = aproveitamento.getOrigem();

        if (origem instanceof OrigemInterna) {
            tipoOrigem = "INTERNA";
            Set<String> ids = ((OrigemInterna) origem).disciplinasSubstitutivasIds();
            dadosOrigem = CsvUtils.juntarCamposInternos(ids.toArray(new String[0]));
        } else if (origem instanceof OrigemExterna) {
            tipoOrigem = "EXTERNA";
            OrigemExterna externa = (OrigemExterna) origem;
            dadosOrigem = CsvUtils.juntarCamposInternos(
                new String[] {externa.nomeDisciplina(), externa.instituicaoExterna()}
            );
        } else {
            throw new IllegalArgumentException("Origem de aproveitamento não suportada.");
        }

        String tipoNota = "";
        String valorNota = "";
        if (aproveitamento.getNotaEquivalente().isPresent()) {
            Nota nota = aproveitamento.getNotaEquivalente().get();
            if (nota instanceof NotaNumerica) {
                tipoNota = "NUMERICA";
                valorNota = ((NotaNumerica) nota).valor().toPlainString();
            } else if (nota instanceof NotaConceito) {
                tipoNota = "CONCEITO";
                valorNota = ((NotaConceito) nota).conceito().name();
            }
        }

        String periodo = "";
        if (aproveitamento.getPeriodoDeferimento().isPresent()) {
            PeriodoLetivo p = aproveitamento.getPeriodoDeferimento().get();
            periodo = p.getAno() + "-" + p.getSemestre().getCodigo();
        }

        return new String[] {
            aproveitamento.getId(),
            Boolean.toString(aproveitamento.isAtivo()),
            aproveitamento.getDiscenteId(),
            aproveitamento.getMatrizId(),
            aproveitamento.getDisciplinaAlvoId(),
            tipoOrigem,
            dadosOrigem,
            aproveitamento.getStatus().name(),
            aproveitamento.getCargaHorariaAproveitada().toString(),
            tipoNota,
            valorNota,
            periodo,
            aproveitamento.getParecer()
        };
    }

    @Override
    public AproveitamentoEstudos deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de aproveitamento inválido.");
        }

        OrigemAproveitamento origem;
        String[] dadosOrigem = CsvUtils.separarCamposInternos(colunas[6]);
        if ("INTERNA".equals(colunas[5])) {
            Set<String> ids = new LinkedHashSet<>();
            for (String id : dadosOrigem) {
                if (!id.isEmpty()) {
                    ids.add(id);
                }
            }
            origem = new OrigemInterna(ids);
        } else if ("EXTERNA".equals(colunas[5])) {
            if (dadosOrigem.length != 2) {
                throw new IllegalArgumentException("Dados da origem externa inválidos.");
            }
            origem = new OrigemExterna(dadosOrigem[0], dadosOrigem[1]);
        } else {
            throw new IllegalArgumentException("Tipo de origem de aproveitamento inválido.");
        }

        Nota nota = null;
        if (!colunas[9].isEmpty() || !colunas[10].isEmpty()) {
            if (colunas[9].isEmpty() || colunas[10].isEmpty()) {
                throw new IllegalArgumentException("Os dados da nota devem ser informados juntos.");
            }
            if ("NUMERICA".equals(colunas[9])) {
                nota = new NotaNumerica(new BigDecimal(colunas[10]));
            } else if ("CONCEITO".equals(colunas[9])) {
                nota = new NotaConceito(Conceito.valueOf(colunas[10]));
            } else {
                throw new IllegalArgumentException("Tipo de nota inválido.");
            }
        }

        PeriodoLetivo periodo = null;
        if (!colunas[11].isEmpty()) {
            periodo = PeriodoLetivo.parsePeriodo(colunas[11]);
        }

        return AproveitamentoEstudos.recriar(
            colunas[0],
            Boolean.parseBoolean(colunas[1]),
            colunas[2],
            colunas[3],
            colunas[4],
            origem,
            StatusAproveitamento.valueOf(colunas[7]),
            Duration.parse(colunas[8]),
            nota,
            periodo,
            colunas[12]
        );
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\CampusMapper.java
```java
package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.Campus;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.model.valueobjects.Endereco;

public class CampusMapper implements CsvMapper<Campus> {

    public static final String[] CABECALHO = {
        "ID",            
        "CODIGO",        
        "NOME",          
        "TIPO",          
        "CAMPUS_PAI_ID", 
        "CEP",           
        "LOGRADOURO",   
        "NUMERO",        
        "COMPLEMENTO",   
        "CIDADE",        
        "BAIRRO",        
        "UF",            
        "ATIVO"          
    };

    @Override
    public String[] paraColunas(Campus campus) {
        Endereco endereco = campus.getEndereco();
        return new String[] {
            campus.getId(),
            campus.getCodigo(),
            campus.getNome(),
            campus.getTipo().name(),
            campus.getCampusPaiId().orElse(""),
            endereco.cep(),
            endereco.logradouro(),
            endereco.numero(),
            textoOuVazio(endereco.complementoValor()),
            endereco.cidade(),
            endereco.bairro(),
            endereco.uf().name(),
            String.valueOf(campus.isAtivo())
        };
    }

    @Override
    public Campus deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de campus inválido.");
        }

        if (!colunas[0].equals(colunas[1].trim().toUpperCase())) {
            throw new IllegalArgumentException("O ID do campus deve ser igual ao código.");
        }

        Endereco endereco = new Endereco(
            colunas[5],
            colunas[6],
            colunas[7],
            vazioOuNulo(colunas[8]),
            colunas[9],
            colunas[10],
            UF.valueOf(colunas[11])
        );

        return Campus.recriar(
            colunas[0],
            colunas[1],
            colunas[2],
            TipoCampus.valueOf(colunas[3]),
            vazioOuNulo(colunas[4]),
            endereco,
            Boolean.parseBoolean(colunas[12])
        );
    }

    private String textoOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String vazioOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\CsvMapper.java
```java
package com.ssqm.portal.dao.mappers;

public interface CsvMapper<T> {
    String[] paraColunas(T entidade);
    T deColunas(String[] colunas);

    default boolean aceitaCabecalho(String[] cabecalhoLido, String[] cabecalhoAtual) {
        return java.util.Arrays.equals(cabecalhoLido, cabecalhoAtual);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\CursoMapper.java
```java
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
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\DepartamentoMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.util.CsvUtils;

public class DepartamentoMapper implements CsvMapper<Departamento> {

    public static final String[] CABECALHO = {
        "ID",
        "CODIGO",
        "NOME",
        "CAMPUS_ID",
        "AREAS",
        "ATIVO"
    };

    @Override
    public String[] paraColunas(Departamento departamento) {
        String[] areas = new String[departamento.getAreas().size()];
        int indice = 0;

        for (AreaConhecimento area : departamento.getAreas()) {
            areas[indice] = CsvUtils.juntarCamposInternos(
                new String[] { area.getCodigoCapes(), area.getNome() }
            );
            indice++;
        }

        return new String[] {
            departamento.getId(),
            departamento.getCodigo(),
            departamento.getNome(),
            departamento.getCampusId(),
            CsvUtils.juntarCamposInternos(areas),
            String.valueOf(departamento.isAtivo())
        };
    }

    @Override
    public Departamento deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de departamento inválido.");
        }

        String idEsperado = colunas[3].trim().toUpperCase()
            + "_Departamento_"
            + colunas[1].trim().toUpperCase();

        if (!colunas[0].equals(idEsperado)) {
            throw new IllegalArgumentException("ID de departamento incompatível com campus e código.");
        }

        Set<AreaConhecimento> areas = new HashSet<>();
        for (String registro : CsvUtils.separarCamposInternos(colunas[4])) {
            if (registro.isEmpty()) {
                continue;
            }
            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 2) {
                throw new IllegalArgumentException("Área de conhecimento inválida.");
            }
            areas.add(new AreaConhecimento(dados[0], dados[1]));
        }

        return Departamento.recriar(
            colunas[0],
            colunas[1],
            colunas[2],
            areas,
            colunas[3],
            Boolean.parseBoolean(colunas[5])
        );
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\DiarioAvaliacoesMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Avaliacao;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.util.CsvUtils;

public class DiarioAvaliacoesMapper implements CsvMapper<DiarioAvaliacoes> {

    public static final String[] CABECALHO = {
        "TURMA_ID",
        "SISTEMA_AVALIACAO",
        "AVALIACOES"
    };

    @Override
    public String[] paraColunas(DiarioAvaliacoes diario) {
        if (diario == null) {
            throw new IllegalArgumentException("O diário não pode ser nulo.");
        }

        return paraColunas(diario.getId(), diario);
    }

    public String[] paraColunas(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }

        List<String> lista = new ArrayList<>();

        for (Avaliacao avaliacao : diario.getAvaliacoes()) {
            String[] dadosAvaliacao = {
                avaliacao.getId(),
                avaliacao.getNome(),
                avaliacao.getPeso().toPlainString(),
                avaliacao.getTipo().name(),
                String.valueOf(avaliacao.getUnidade())
            };

            lista.add(CsvUtils.juntarCamposInternos(dadosAvaliacao));
        }

        return new String[] {
            turmaId,diario.getSistemaAvaliacao().name(),CsvUtils.juntarCamposInternos(lista.toArray(new String[0]))
        };
    }

    @Override
    public DiarioAvaliacoes deColunas(String[] colunas) {
        if (colunas == null || colunas.length != 3) {
            throw new IllegalArgumentException("Registro de diário de avaliações inválido.");
        }

        List<Avaliacao> avaliacoes = new ArrayList<>();
        String[] registrosAvaliacao = CsvUtils.separarCamposInternos(colunas[2]);

        for (String registro : registrosAvaliacao) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);

            if (dados.length != 5) {
                throw new IllegalArgumentException("Avaliação inválida no diário da turma " + colunas[0]);
            }

            Avaliacao avaliacao = Avaliacao.recriar(
                dados[0],
                dados[1],
                new BigDecimal(dados[2]),
                TipoAvaliacao.valueOf(dados[3]),
                Integer.parseInt(dados[4])
            );

            avaliacoes.add(avaliacao);
        }

        return DiarioAvaliacoes.recriar(colunas[0],avaliacoes,TipoSistemaAvaliacao.valueOf(colunas[1]));
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\DisciplinaMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;
import com.ssqm.portal.util.CsvUtils;

public class DisciplinaMapper implements CsvMapper<Disciplina> {

    public static final String[] CABECALHO = {
        "CODIGO",
        "NOME",
        "DEPARTAMENTO_ID",
        "AREA_CODIGO_CAPES",
        "AREA_NOME",
        "CREDITOS",
        "CARGA_HORARIA",
        "EMENTA_RESUMO",
        "ATIVO",
        "ASSUNTOS",
        "SISTEMA_AVALIACAO"
    };

    @Override
    public String[] paraColunas(Disciplina disciplina) {
        List<String> assuntos = new ArrayList<>();

        for (Assunto assunto : disciplina.getAssuntos()) {
            assuntos.add(
                CsvUtils.juntarCamposInternos(
                    new String[] {
                        Integer.toString(assunto.ordem()),
                        assunto.titulo(),
                        assunto.detalhamento(),
                        assunto.cargaHorariaEstimada().toString()
                    }
                )
            );
        }

        return new String[] {
            disciplina.getCodigo(),
            disciplina.getNome(),
            disciplina.getDepartamentoId(),
            disciplina.getArea().codigoCapes(),
            disciplina.getArea().nome(),
            Integer.toString(disciplina.getCreditos()),
            disciplina.getCargaHoraria().toString(),
            disciplina.getEmentaResumo(),
            Boolean.toString(disciplina.isAtivo()),
            CsvUtils.juntarCamposInternos(assuntos.toArray(new String[0])),
            disciplina.getSistemaAvaliacao().name()
        };
    }

    @Override
    public Disciplina deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException(
                "Registro de disciplina com quantidade de colunas inválida."
            );
        }

        List<Assunto> assuntos = new ArrayList<>();

        for (String registro : CsvUtils.separarCamposInternos(colunas[9])) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 4) {
                throw new IllegalArgumentException(
                    "Registro de assunto inválido na disciplina " + colunas[0] + "."
                );
            }

            assuntos.add(
                new Assunto(
                    Integer.parseInt(dados[0]),
                    dados[1],
                    dados[2],
                    Duration.parse(dados[3])
                )
            );
        }

        return Disciplina.recriar(
            colunas[0],
            booleano(colunas[8]),
            colunas[1],
            colunas[2],
            new AreaConhecimento(colunas[3], colunas[4]),
            Integer.parseInt(colunas[5]),
            Duration.parse(colunas[6]),
            colunas[7],
            assuntos,
            TipoSistemaAvaliacao.valueOf(colunas[10])
        );
    }

    private boolean booleano(String valor) {
        if ("true".equalsIgnoreCase(valor)) {
            return true;
        }
        if ("false".equalsIgnoreCase(valor)) {
            return false;
        }
        throw new IllegalArgumentException("Valor booleano inválido: " + valor);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\MandatoGestaoMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;

import com.ssqm.portal.model.entities.MandatoGestao;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public class MandatoGestaoMapper implements CsvMapper<MandatoGestao> {

    public static final String[] CABECALHO = {
        "ID", "SERVIDOR_ID", "ESCOPO", "UNIDADE_ID", "FUNCAO",
        "PORTARIA_NOMEACAO", "DATA_INICIO", "DATA_FIM", "DATA_ENCERRAMENTO"
    };

    @Override
    public String[] paraColunas(MandatoGestao mandato) {
        return new String[] {
            mandato.getId(),
            mandato.getServidorId(),
            mandato.getUnidade().escopo().name(),
            mandato.getUnidade().unidadeId(),
            mandato.getFuncao().name(),
            mandato.getPortariaNomeacao(),
            mandato.getDataInicio().toString(),
            mandato.getDataFim().toString(),
            mandato.getDataEncerramento().map(LocalDate::toString).orElse("")
        };
    }

    @Override
    public MandatoGestao deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de mandato inválido.");
        }
        LocalDate encerramento = colunas[8].isEmpty() ? null : LocalDate.parse(colunas[8]);
        return MandatoGestao.recriar(
            colunas[0],
            colunas[1],
            new UnidadeReferencia(EscopoGestao.valueOf(colunas[2]), colunas[3]),
            FuncaoGestao.valueOf(colunas[4]),
            colunas[5],
            LocalDate.parse(colunas[6]),
            LocalDate.parse(colunas[7]),
            encerramento
        );
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\MatriculaMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.enums.DesfechoMatricula;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;
import com.ssqm.portal.util.CsvUtils;

public class MatriculaMapper implements CsvMapper<MatriculaTurma> {

    public static final String[] CABECALHO = {
        "ID",
        "SITUACAO",
        "DISCENTE_ID",
        "TURMA_ID",
        "SUBTURMA_ID",
        "SISTEMA_AVALIACAO",
        "NOTAS",
        "RESULTADO_DESFECHO",
        "RESULTADO_CRITERIO",
        "RESULTADO_NOTA_TIPO",
        "RESULTADO_NOTA_VALOR",
        "RESULTADO_FREQUENCIA"
    };

    @Override
    public String[] paraColunas(MatriculaTurma matricula) {
        String[] notas = new String[matricula.getNotas().size() * 3];
        int indice = 0;

        for (Map.Entry<String, Nota> entrada : matricula.getNotas().entrySet()) {
            notas[indice] = entrada.getKey();
            notas[indice + 1] = tipoNota(entrada.getValue());
            notas[indice + 2] = valorNota(entrada.getValue());
            indice = indice + 3;
        }

        ResultadoConclusaoMatricula resultado = matricula.getResultado().orElse(null);
        Nota notaFinal = null;
        if (resultado != null) {
            notaFinal = resultado.notaFinal();
        }

        String desfecho = "";
        String criterio = "";
        String tipo = "";
        String valor = "";
        String frequencia = "";

        if (resultado != null) {
            desfecho = resultado.desfecho().name();
            criterio = resultado.criterio().name();
            tipo = tipoNota(notaFinal);
            valor = valorNota(notaFinal);
            frequencia = resultado.frequenciaFinal().valor().toPlainString();
        }

        return new String[] {
            matricula.getId(),
            matricula.getSituacao().name(),
            matricula.getDiscenteId(),
            matricula.getTurmaId(),
            matricula.getSubTurmaId().orElse(""),
            matricula.getTipoSistemaAvaliacao().name(),
            CsvUtils.juntarCamposInternos(notas),
            desfecho,
            criterio,
            tipo,
            valor,
            frequencia
        };
    }

    @Override
    public MatriculaTurma deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de matrícula inválido.");
        }

        String[] dadosNotas = CsvUtils.separarCamposInternos(colunas[6]);
        if (dadosNotas.length % 3 != 0) {
            throw new IllegalArgumentException("Lista de notas inválida.");
        }

        Map<String, Nota> notas = new LinkedHashMap<>();
        for (int i = 0; i < dadosNotas.length; i = i + 3) {
            notas.put(dadosNotas[i], lerNota(dadosNotas[i + 1], dadosNotas[i + 2]));
        }

        ResultadoConclusaoMatricula resultado = null;
        boolean temResultado = false;
        for (int i = 7; i < 12; i++) {
            if (!colunas[i].isEmpty()) {
                temResultado = true;
            }
        }

        if (temResultado) {
            for (int i = 7; i < 12; i++) {
                if (colunas[i].isEmpty()) {
                    throw new IllegalArgumentException(
                        "Os campos do resultado da matrícula devem ser preenchidos em conjunto."
                    );
                }
            }
            resultado = ResultadoConclusaoMatricula.recriar(
                DesfechoMatricula.valueOf(colunas[7]),
                CriterioConclusaoMatricula.valueOf(colunas[8]),
                lerNota(colunas[9], colunas[10]),
                new Percentual(new BigDecimal(colunas[11]))
            );
        }

        String subturmaId = colunas[4].isEmpty() ? null : colunas[4];

        return MatriculaTurma.recriar(
            colunas[0],
            SituacaoMatriculaTurma.valueOf(colunas[1]),
            notas,
            resultado,
            colunas[2],
            colunas[3],
            subturmaId,
            TipoSistemaAvaliacao.valueOf(colunas[5])
        );
    }

    private String tipoNota(Nota nota) {
        if (nota instanceof NotaNumerica) {
            return "NUMERICA";
        }
        if (nota instanceof NotaConceito) {
            return "CONCEITO";
        }
        throw new IllegalArgumentException("Tipo de nota não suportado.");
    }

    private String valorNota(Nota nota) {
        if (nota instanceof NotaNumerica) {
            return ((NotaNumerica) nota).valor().toPlainString();
        }
        if (nota instanceof NotaConceito) {
            return ((NotaConceito) nota).conceito().name();
        }
        throw new IllegalArgumentException("Nota não suportada.");
    }

    private Nota lerNota(String tipo, String valor) {
        if ("NUMERICA".equals(tipo)) {
            return new NotaNumerica(new BigDecimal(valor));
        }
        if ("CONCEITO".equals(tipo)) {
            return new NotaConceito(Conceito.valueOf(valor));
        }
        throw new IllegalArgumentException("Tipo de nota inválido: " + tipo);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\MatrizCurricularMapper.java
```java
package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;
import com.ssqm.portal.util.CsvUtils;
import java.time.Duration;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatrizCurricularMapper implements CsvMapper<MatrizCurricular> {

    public static final String[] CABECALHO = {
        "ID",
        "ATIVO",
        "CURSO_ID",
        "VIGENCIA",
        "EXIGE_TCC",
        "REGIME",
        "PERIODICIDADE",
        "CH",
        "PRAZO_TIPO",
        "PRAZO_VALOR",
        "DURACAO_PADRAO",
        "COMPONENTES",
        "PRE_REQUISITOS",
        "CO_REQUISITOS"
    };

    @Override
    public String[] paraColunas(MatrizCurricular matriz) {
        List<String> componentes = new ArrayList<>();
        List<String> preRequisitos = new ArrayList<>();
        List<String> coRequisitos = new ArrayList<>();

        for (CompCurricular componente : matriz.getGrafo().getVertices()) {
            componentes.add(
                CsvUtils.juntarCamposInternos(
                    new String[] {
                        componente.getDisciplinaId(),
                        componente.getNatureza().name(),
                        String.valueOf(componente.getPeriodoOtimo())
                    }
                )
            );
        }

        for (CompCurricular componente : matriz.getGrafo().getVertices()) {
            for (CompCurricular requisito : matriz.getGrafo().getPreRequisitos(componente)) {
                preRequisitos.add(
                    componente.getDisciplinaId() + "~" + requisito.getDisciplinaId()
                );
            }

            for (CompCurricular requisito : matriz.getGrafo().getCoRequisitos(componente)) {
                if (componente.getDisciplinaId().compareTo(requisito.getDisciplinaId()) < 0) {
                    coRequisitos.add(
                        componente.getDisciplinaId() + "~" + requisito.getDisciplinaId()
                    );
                }
            }
        }

        CargaHoraria carga = matriz.getExigenciaCH();
        PrazoIntegralizacao prazo = matriz.getPrazoMaximo();

        String tipoPrazo = prazo instanceof PrazoAnos ? "ANOS" : "PERIODOS";
        String valorPrazo = prazo instanceof PrazoAnos
            ? ((PrazoAnos) prazo).limiteAnos().toString()
            : String.valueOf(((PrazoPeriodos) prazo).limitePeriodos());
        String periodo = matriz.getVigenciaInicial().getAno()
            + "-"
            + matriz.getVigenciaInicial().getSemestre().getCodigo();

        String[] cargas = {
            carga.chObrigatoria().toString(),
            carga.chOptativa().toString(),
            carga.chEletiva().toString(),
            carga.chAtividadesComplementares().toString(),
            carga.chPraticaProfissional().toString(),
            carga.chEstagioSupervisionado().toString(),
            carga.chExtensao().toString()
        };

        return new String[] {
            matriz.getId(),
            String.valueOf(matriz.isAtivo()),
            matriz.getCursoId(),
            periodo,
            String.valueOf(matriz.isExigeTCC()),
            matriz.getRegime().name(),
            matriz.getPeriodicidade().name(),
            CsvUtils.juntarCamposInternos(cargas),
            tipoPrazo,
            valorPrazo,
            matriz.getDuracaoPadrao().toString(),
            CsvUtils.juntarCamposInternos(componentes.toArray(new String[0])),
            CsvUtils.juntarCamposInternos(preRequisitos.toArray(new String[0])),
            CsvUtils.juntarCamposInternos(coRequisitos.toArray(new String[0]))
        };
    }

    @Override
    public MatrizCurricular deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de matriz curricular inválido.");
        }

        String[] valoresCarga = CsvUtils.separarCamposInternos(colunas[7]);
        if (valoresCarga.length != 7) {
            throw new IllegalArgumentException("Carga horária da matriz inválida.");
        }

        CargaHoraria carga = new CargaHoraria(
            Duration.parse(valoresCarga[0]),
            Duration.parse(valoresCarga[1]),
            Duration.parse(valoresCarga[2]),
            Duration.parse(valoresCarga[3]),
            Duration.parse(valoresCarga[4]),
            Duration.parse(valoresCarga[5]),
            Duration.parse(valoresCarga[6])
        );

        PrazoIntegralizacao prazo;
        if ("ANOS".equals(colunas[8])) {
            prazo = new PrazoAnos(Period.parse(colunas[9]));
        } else if ("PERIODOS".equals(colunas[8])) {
            prazo = new PrazoPeriodos(Integer.parseInt(colunas[9]));
        } else {
            throw new IllegalArgumentException("Tipo de prazo da matriz inválido.");
        }

        GrafoDisciplinas grafo = new GrafoDisciplinas();
        Map<String, CompCurricular> mapa = new HashMap<>();

        for (String item : CsvUtils.separarCamposInternos(colunas[11])) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);
            if (dados.length != 3) {
                throw new IllegalArgumentException("Componente curricular inválido.");
            }

            CompCurricular componente = new CompCurricular(
                colunas[0],
                dados[0],
                NaturezaDisciplina.valueOf(dados[1]),
                Integer.parseInt(dados[2])
            );
            grafo.addComponente(componente);
            mapa.put(dados[0], componente);
        }

        adicionarArestas(colunas[12], mapa, grafo, true);
        adicionarArestas(colunas[13], mapa, grafo, false);

        return MatrizCurricular.recriar(
            colunas[0],
            colunas[2],
            PeriodoLetivo.parsePeriodo(colunas[3]),
            grafo,
            Boolean.parseBoolean(colunas[4]),
            RegimeEnsino.valueOf(colunas[5]),
            Periodicidade.valueOf(colunas[6]),
            carga,
            prazo,
            Period.parse(colunas[10]),
            Boolean.parseBoolean(colunas[1])
        );
    }

    private void adicionarArestas(
        String texto,
        Map<String, CompCurricular> mapa,
        GrafoDisciplinas grafo,
        boolean preRequisito
    ) {
        for (String item : CsvUtils.separarCamposInternos(texto)) {
            if (item.isEmpty()) {
                continue;
            }

            String[] ids = item.split("~", 2);
            if (ids.length != 2 || mapa.get(ids[0]) == null || mapa.get(ids[1]) == null) {
                throw new IllegalArgumentException(
                    "Relação curricular referencia componente inexistente."
                );
            }

            if (preRequisito) {
                grafo.addPreRequisito(mapa.get(ids[0]), mapa.get(ids[1]));
            } else {
                grafo.addCoRequisito(mapa.get(ids[0]), mapa.get(ids[1]));
            }
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\PapelInstitucionalMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.HabilitacaoArea;
import com.ssqm.portal.model.entities.HabilitacaoDisciplina;
import com.ssqm.portal.model.entities.HabilitacaoDocente;
import com.ssqm.portal.model.entities.PapelInstitucional;
import com.ssqm.portal.model.entities.TAE;
import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.FormaIngresso;
import com.ssqm.portal.model.enums.ModalidadeIngresso;
import com.ssqm.portal.model.enums.NivelEscolaridade;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.enums.SituacaoENADE;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.TipoAproveitamentoCH;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.valueobjects.AproveitamentoCH;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Ingresso;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.RegistroConclusao;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.util.CsvUtils;

public class PapelInstitucionalMapper implements CsvMapper<PapelInstitucional> {

    public static final String[] CABECALHO = {
        "TIPO",
        "ID",
        "USUARIO_ID",
        "PERFIL",
        "DATA_INICIO",
        "SITUACAO_FUNCIONAL",
        "SIAPE",
        "DOCENTE_VINCULO",
        "DOCENTE_TITULACAO",
        "DEPARTAMENTO_ID",
        "HABILITACOES",
        "TAE_CARGO",
        "TAE_SETOR_ID",
        "TAE_CURSO_ID",
        "DISCENTE_PERIODO_SAIDA",
        "DISCENTE_ATIVIDADES",
        "DISCENTE_SITUACAO",
        "DISCENTE_CONCLUSAO",
        "INGRESSO_FORMA",
        "INGRESSO_MODALIDADE",
        "INGRESSO_PERIODO",
        "INGRESSO_INSTITUICAO",
        "INGRESSO_ESCOLARIDADE",
        "MATRIZ_CURRICULAR_ID"
    };

    @Override
    public String[] paraColunas(PapelInstitucional papel) {
        String[] colunas = new String[CABECALHO.length];
        for (int i = 0; i < colunas.length; i++) {
            colunas[i] = "";
        }

        colunas[1] = papel.getId();
        colunas[2] = papel.getIdUsuario();
        colunas[3] = papel.getPerfilAcesso().name();
        colunas[4] = papel.getDataInicioVinculo().toString();

        if (papel instanceof TAE) {
            preencherTAE(colunas, (TAE) papel);
        } else if (papel instanceof Docente) {
            preencherDocente(colunas, (Docente) papel);
        } else if (papel instanceof Discente) {
            preencherDiscente(colunas, (Discente) papel);
        } else {
            throw new IllegalArgumentException("Tipo de papel institucional não suportado.");
        }

        return colunas;
    }

    private void preencherTAE(String[] colunas, TAE tae) {
        colunas[0] = "TAE";
        colunas[5] = tae.getSituacaoFuncional().name();
        colunas[6] = tae.getMatriculaSiape().valor();
        colunas[11] = tae.getCargo().name();
        colunas[12] = tae.getSetorId();
        colunas[13] = tae.getCursoVinculadoId().orElse("");
    }

    private void preencherDocente(String[] colunas, Docente docente) {
        colunas[0] = "DOCENTE";
        colunas[5] = docente.getSituacaoFuncional().name();
        colunas[6] = docente.getMatriculaSiape().valor();
        colunas[7] = docente.getVinculo().name();
        colunas[8] = docente.getTitulacao().name();
        colunas[9] = valorOuVazio(docente.getDepartamentoId());
        colunas[10] = codificarHabilitacoes(docente.getIdUsuario(), docente.getHabilitacoes());
    }

    private void preencherDiscente(String[] colunas, Discente discente) {
        colunas[0] = "DISCENTE";
        if (discente.getPeriodoSaida().isPresent()) {
            colunas[14] = formatarPeriodo(discente.getPeriodoSaida().get());
        }
        colunas[15] = codificarAtividades(discente.getAtividadesExtras());
        colunas[16] = discente.getSituacao().name();
        colunas[17] = codificarConclusao(discente.getConclusao().orElse(null));

        Ingresso ingresso = discente.getIngresso();
        colunas[18] = ingresso.forma().name();
        colunas[19] = ingresso.modalidadeIngresso().name();
        colunas[20] = formatarPeriodo(ingresso.periodoIngresso());
        colunas[21] = valorOuVazio(ingresso.instituicaoOrigem());
        colunas[22] = ingresso.escolaridadeAnterior().name();
        colunas[23] = discente.getMatrizCurricularId();
    }

    @Override
    public PapelInstitucional deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de papel institucional inválido.");
        }

        String id = colunas[1];
        String usuarioId = colunas[2];
        PerfilAcesso perfil = PerfilAcesso.valueOf(colunas[3]);
        LocalDateTime inicio = LocalDateTime.parse(colunas[4]);

        if ("TAE".equals(colunas[0])) {
            if (!id.equals(colunas[6])) {
                throw new IllegalArgumentException(
                    "O ID persistido de TAE deve corresponder ao SIAPE."
                );
            }
            return TAE.recriar(
                usuarioId,
                inicio,
                new Siape(colunas[6]),
                SituacaoFuncional.valueOf(colunas[5]),
                Cargo.valueOf(colunas[11]),
                colunas[12],
                valorOuNulo(colunas[13]),
                perfil
            );
        }

        if ("DOCENTE".equals(colunas[0])) {
            if (!id.equals(colunas[6])) {
                throw new IllegalArgumentException(
                    "O ID persistido de docente deve corresponder ao SIAPE."
                );
            }
            return Docente.recriar(
                usuarioId,
                inicio,
                new Siape(colunas[6]),
                SituacaoFuncional.valueOf(colunas[5]),
                VinculoDocente.valueOf(colunas[7]),
                Titulacao.valueOf(colunas[8]),
                valorOuNulo(colunas[9]),
                decodificarHabilitacoes(usuarioId, colunas[10]),
                perfil
            );
        }

        if ("DISCENTE".equals(colunas[0])) {
            return recriarDiscente(colunas, id, usuarioId, perfil, inicio);
        }

        throw new IllegalArgumentException("Tipo de papel institucional desconhecido: " + colunas[0]);
    }

    private Discente recriarDiscente(
        String[] colunas,
        String id,
        String usuarioId,
        PerfilAcesso perfil,
        LocalDateTime inicio
    ) {
        PeriodoLetivo periodoSaida = null;
        if (!colunas[14].isEmpty()) {
            periodoSaida = PeriodoLetivo.parsePeriodo(colunas[14]);
        }

        Ingresso ingresso = new Ingresso(
            FormaIngresso.valueOf(colunas[18]),
            ModalidadeIngresso.valueOf(colunas[19]),
            PeriodoLetivo.parsePeriodo(colunas[20]),
            valorOuNulo(colunas[21]),
            NivelEscolaridade.valueOf(colunas[22])
        );

        return Discente.recriar(
            id,
            usuarioId,
            perfil,
            inicio,
            periodoSaida,
            decodificarAtividades(colunas[15]),
            SituacaoDiscente.valueOf(colunas[16]),
            decodificarConclusao(colunas[17]),
            ingresso,
            colunas[23]
        );
    }

    private String codificarAtividades(List<AproveitamentoCH> atividades) {
        List<String> registros = new ArrayList<>();
        for (AproveitamentoCH atividade : atividades) {
            String[] dados = {
                atividade.tipo().name(),
                atividade.descricao(),
                atividade.chValidada().toString(),
                atividade.dataHomologacao().toString()
            };
            registros.add(CsvUtils.juntarCamposInternos(dados));
        }
        return CsvUtils.juntarCamposInternos(registros.toArray(new String[0]));
    }

    private List<AproveitamentoCH> decodificarAtividades(String texto) {
        List<AproveitamentoCH> atividades = new ArrayList<>();
        String[] registros = CsvUtils.separarCamposInternos(texto);

        for (String registro : registros) {
            if (registro.isEmpty()) {
                continue;
            }
            String[] dados = CsvUtils.separarCamposInternos(registro);
            atividades.add(
                new AproveitamentoCH(
                    TipoAproveitamentoCH.valueOf(dados[0]),
                    dados[1],
                    Duration.parse(dados[2]),
                    LocalDate.parse(dados[3])
                )
            );
        }
        return atividades;
    }

    private String codificarConclusao(RegistroConclusao conclusao) {
        if (conclusao == null) {
            return "";
        }
        String[] dados = {
            conclusao.dataConclusao().toString(),
            data(conclusao.colacaoGrau()),
            data(conclusao.expedicaoDiploma()),
            data(conclusao.dataENADE()),
            conclusao.situacaoENADE().name(),
            valorOuVazio(conclusao.tituloTCCInformado())
        };
        return CsvUtils.juntarCamposInternos(dados);
    }

    private RegistroConclusao decodificarConclusao(String texto) {
        if (texto.isEmpty()) {
            return null;
        }
        String[] dados = CsvUtils.separarCamposInternos(texto);
        return new RegistroConclusao(
            LocalDate.parse(dados[0]),
            dataNula(dados[1]),
            dataNula(dados[2]),
            dataNula(dados[3]),
            SituacaoENADE.valueOf(dados[4]),
            valorOuNulo(dados[5])
        );
    }

    private String codificarHabilitacoes(String docenteId, List<HabilitacaoDocente> habilitacoes) {
        List<String> registros = new ArrayList<>();

        for (HabilitacaoDocente habilitacao : habilitacoes) {
            String tipo;
            String alvo;

            if (habilitacao instanceof HabilitacaoArea) {
                HabilitacaoArea area = (HabilitacaoArea) habilitacao;
                tipo = "AREA";
                alvo = CsvUtils.juntarCamposInternos(
                    new String[] { area.getArea().codigoCapes(), area.getArea().nome() }
                );
            } else {
                HabilitacaoDisciplina disciplina = (HabilitacaoDisciplina) habilitacao;
                tipo = "DISCIPLINA";
                alvo = disciplina.getDisciplinaId();
            }

            String[] dados = {
                tipo,
                habilitacao.getId(),
                habilitacao.getDataAprovacao().toString(),
                habilitacao.getNumeroPortaria(),
                Integer.toString(habilitacao.getNivelPreferencia()),
                Boolean.toString(habilitacao.isAtivo()),
                data(habilitacao.getDataAtivacao()),
                data(habilitacao.getDataInativacao()),
                alvo
            };
            registros.add(CsvUtils.juntarCamposInternos(dados));
        }

        return CsvUtils.juntarCamposInternos(registros.toArray(new String[0]));
    }

    private List<HabilitacaoDocente> decodificarHabilitacoes(String docenteId, String texto) {
        List<HabilitacaoDocente> habilitacoes = new ArrayList<>();
        String[] registros = CsvUtils.separarCamposInternos(texto);

        for (String registro : registros) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            String id = dados[1];
            LocalDate aprovacao = LocalDate.parse(dados[2]);
            String portaria = dados[3];
            int preferencia = Integer.parseInt(dados[4]);
            boolean ativo = lerBooleano(dados[5]);
            LocalDate ativacao = dataNula(dados[6]);
            LocalDate inativacao = dataNula(dados[7]);

            if ("AREA".equals(dados[0])) {
                String[] area = CsvUtils.separarCamposInternos(dados[8]);
                habilitacoes.add(
                    HabilitacaoArea.recriar(
                        id,
                        aprovacao,
                        portaria,
                        preferencia,
                        ativo,
                        ativacao,
                        inativacao,
                        docenteId,
                        new AreaConhecimento(area[0], area[1])
                    )
                );
            } else {
                habilitacoes.add(
                    HabilitacaoDisciplina.recriar(
                        id,
                        aprovacao,
                        portaria,
                        preferencia,
                        ativo,
                        ativacao,
                        inativacao,
                        docenteId,
                        dados[8]
                    )
                );
            }
        }
        return habilitacoes;
    }

    private boolean lerBooleano(String valor) {
        if ("true".equalsIgnoreCase(valor)) {
            return true;
        }
        if ("false".equalsIgnoreCase(valor)) {
            return false;
        }
        throw new IllegalArgumentException("Valor booleano inválido no CSV: " + valor);
    }

    private String formatarPeriodo(PeriodoLetivo periodo) {
        return periodo.getAno() + "-" + periodo.getSemestre().getCodigo();
    }

    private String data(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.toString();
    }

    private LocalDate dataNula(String texto) {
        if (texto == null || texto.isEmpty()) {
            return null;
        }
        return LocalDate.parse(texto);
    }

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String valorOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\RegistroAulaMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.enums.TipoPresenca;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;
import com.ssqm.portal.util.CsvUtils;

public class RegistroAulaMapper implements CsvMapper<RegistroAula> {

    public static final String[] CABECALHO = {
        "ID",
        "TURMA_ID",
        "DATA",
        "BLOCO_CODIGO",
        "BLOCO_INICIO",
        "BLOCO_FIM",
        "BLOCO_QTE_AULAS",
        "CONTEUDO",
        "PRESENCAS"
    };

    @Override
    public String[] paraColunas(RegistroAula registro) {
        String[] presencas = new String[registro.getPresencas().size()];
        int indice = 0;

        for (Map.Entry<String, RegistroPresenca> entrada : registro.getPresencas().entrySet()) {
            RegistroPresenca presenca = entrada.getValue();
            presencas[indice] = CsvUtils.juntarCamposInternos(
                new String[] {
                    entrada.getKey(),
                    String.valueOf(presenca.getQuantidadeFaltas()),
                    presenca.getTipo().name(),
                    textoOuVazio(presenca.getJustificativa())
                }
            );
            indice++;
        }

        BlocoHorario bloco = registro.getBlocoHorario();

        return new String[] {
            registro.getId(),
            registro.getTurmaId(),
            registro.getData().toString(),
            bloco.getCodigo(),
            bloco.getInicio().toString(),
            bloco.getFim().toString(),
            String.valueOf(bloco.getQteAulas()),
            registro.getConteudo(),
            CsvUtils.juntarCamposInternos(presencas)
        };
    }

    @Override
    public RegistroAula deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de aula inválido.");
        }

        Map<String, RegistroPresenca> presencas = new HashMap<>();

        for (String item : CsvUtils.separarCamposInternos(colunas[8])) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);
            if (dados.length != 4) {
                throw new IllegalArgumentException("Registro de presença inválido.");
            }

            String justificativa = dados[3].isEmpty() ? null : dados[3];
            presencas.put(
                dados[0],
                RegistroPresenca.recriar(
                    Integer.parseInt(dados[1]),
                    justificativa,
                    TipoPresenca.valueOf(dados[2])
                )
            );
        }

        BlocoHorario bloco = new BlocoHorario(
            colunas[3],
            LocalTime.parse(colunas[4]),
            LocalTime.parse(colunas[5]),
            Integer.parseInt(colunas[6])
        );

        return RegistroAula.recriar(
            colunas[0],
            presencas,
            colunas[1],
            LocalDate.parse(colunas[2]),
            bloco,
            colunas[7]
        );
    }

    private String textoOuVazio(String valor) {
        return valor == null ? "" : valor;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\RegraEquivalenciaMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.util.LinkedHashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.RegraEquivalencia;
import com.ssqm.portal.util.CsvUtils;

public class RegraEquivalenciaMapper implements CsvMapper<RegraEquivalencia> {

    public static final String[] CABECALHO = {
        "ID", "ATIVO", "DISCIPLINA_ALVO_ID", "EQUIVALENTES", "BIDIRECIONAL"
    };

    @Override
    public String[] paraColunas(RegraEquivalencia regra) {
        String[] equivalentes = regra.getConjuntoEquivalenteIds().toArray(new String[0]);
        return new String[] {
            regra.getId(),
            Boolean.toString(regra.isAtivo()),
            regra.getDisciplinaAlvoId(),
            CsvUtils.juntarCamposInternos(equivalentes),
            Boolean.toString(regra.isBidirecional())
        };
    }

    @Override
    public RegraEquivalencia deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de regra de equivalência inválido.");
        }
        String[] valores = CsvUtils.separarCamposInternos(colunas[3]);
        Set<String> equivalentes = new LinkedHashSet<>();
        for (String valor : valores) {
            if (!valor.isEmpty()) {
                equivalentes.add(valor);
            }
        }
        return RegraEquivalencia.recriar(
            colunas[0],
            Boolean.parseBoolean(colunas[1]),
            colunas[2],
            equivalentes,
            Boolean.parseBoolean(colunas[4])
        );
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\RegrasInstitucionaisMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.FaixaConceito;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.util.CsvUtils;
import com.ssqm.portal.util.TimeUtils;

public class RegrasInstitucionaisMapper implements CsvMapper<RegrasInstitucionais> {

    public static final String[] CABECALHO = {
        "ID",
        "FREQUENCIA_MINIMA",
        "NOTA_MAX_ESCALA",
        "MEDIA_APROVACAO_DIRETA",
        "CONCEITO_APROVACAO_DIRETA",
        "MEDIA_APROVACAO_FINAL",
        "CONCEITO_APROVACAO_FINAL",
        "MEDIA_MINIMA_FINAL",
        "CONCEITO_MINIMO_FINAL",
        "MINUTOS_HORA_AULA",
        "QUANTIDADE_UNIDADES",
        "BLOCOS_HORARIO",
        "PERMITE_PROVA_FINAL_CONCEITO",
        "CONVERSAO_CONCEITO_NUM"
    };

    @Override
    public String[] paraColunas(RegrasInstitucionais regras) {
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        return new String[] {
            regras.getId(),
            regras.getFrequenciaMinima().valor().toPlainString(),
            regras.getNotaMaxEscala().toPlainString(),
            regras.getMediaAprovacaoDireta().toPlainString(),
            regras.getConceitoAprovacaoDireta().name(),
            regras.getMediaAprovacaoFinal().toPlainString(),
            regras.getConceitoAprovacaoFinal().name(),
            regras.getMediaMinimaFinal().toPlainString(),
            regras.getConceitoMinimoFinal().name(),
            Integer.toString(regras.getMinutosHoraAula()),
            Integer.toString(regras.getQuantidadeUnidades()),
            serializarBlocos(regras.getBlocosHorario()),
            Boolean.toString(regras.isPermiteProvaFinalConceito()),
            serializarConversao(regras.getConversaoNota())
        };
    }

    @Override
    public RegrasInstitucionais deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de regras institucionais inválido.");
        }

        return RegrasInstitucionais.recriar(
            colunas[0],
            new Percentual(new BigDecimal(colunas[1])),
            new BigDecimal(colunas[2]),
            new BigDecimal(colunas[3]),
            Conceito.valueOf(colunas[4]),
            new BigDecimal(colunas[5]),
            Conceito.valueOf(colunas[6]),
            new BigDecimal(colunas[7]),
            Conceito.valueOf(colunas[8]),
            Integer.parseInt(colunas[9]),
            Integer.parseInt(colunas[10]),
            desserializarBlocos(colunas[11]),
            Boolean.parseBoolean(colunas[12]),
            desserializarConversao(colunas[13])
        );
    }

    private String serializarBlocos(Set<BlocoHorario> blocos) {
        List<String> itens = new ArrayList<>();

        for (BlocoHorario bloco : blocos) {
            String[] dadosBloco = {
                bloco.getCodigo(),
                TimeUtils.formatarHoraIso(bloco.getInicio()),
                TimeUtils.formatarHoraIso(bloco.getFim()),
                Integer.toString(bloco.getQteAulas())
            };

            itens.add(CsvUtils.juntarCamposInternos(dadosBloco));
        }

        return CsvUtils.juntarCamposInternos(itens.toArray(new String[0]));
    }

    private Set<BlocoHorario> desserializarBlocos(String valor) {
        Set<BlocoHorario> blocos = new LinkedHashSet<>();
        String[] itens = CsvUtils.separarCamposInternos(valor);

        for (String item : itens) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);

            if (dados.length != 4) {
                throw new IllegalArgumentException("Bloco horário inválido no CSV.");
            }

            BlocoHorario bloco = new BlocoHorario(
                dados[0],
                TimeUtils.parseHoraIso(dados[1]),
                TimeUtils.parseHoraIso(dados[2]),
                Integer.parseInt(dados[3])
            );

            blocos.add(bloco);
        }

        return blocos;
    }

    private String serializarConversao(ConversaoConceitoNum conversao) {
        List<String> itens = new ArrayList<>();

        String[] dadoMaximo = {
            "MAX",conversao.getNotaMax().toPlainString()
        };

        itens.add(CsvUtils.juntarCamposInternos(dadoMaximo));

        for (FaixaConceito faixa : conversao.getFaixas()) {
            String[] dadosFaixa = {
                faixa.conceito().name(),faixa.notaMinima().toPlainString(),faixa.valorEquivalente().toPlainString()
            };

            itens.add(CsvUtils.juntarCamposInternos(dadosFaixa));
        }

        return CsvUtils.juntarCamposInternos(itens.toArray(new String[0]));
    }

    private ConversaoConceitoNum desserializarConversao(String valor) {
        List<FaixaConceito> faixas = new ArrayList<>();
        BigDecimal notaMax = null;
        String[] itens = CsvUtils.separarCamposInternos(valor);

        for (String item : itens) {
            if (item.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(item);

            if (dados.length == 2 && dados[0].equals("MAX")) {
                notaMax = new BigDecimal(dados[1]);
            } else if (dados.length == 3) {
                FaixaConceito faixa = new FaixaConceito(
                    Conceito.valueOf(dados[0]),
                    new BigDecimal(dados[1]),
                    new BigDecimal(dados[2])
                );

                faixas.add(faixa);
            } else {
                throw new IllegalArgumentException("Faixa de conversão de conceito inválida no CSV.");
            }
        }

        if (notaMax == null) {
            throw new IllegalArgumentException("A escala máxima da conversão não foi informada no CSV.");
        }

        return new ConversaoConceitoNum(faixas, notaMax);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\SetorMapper.java
```java
package com.ssqm.portal.dao.mappers;

import com.ssqm.portal.model.entities.Setor;
import com.ssqm.portal.model.enums.TipoSetor;

public class SetorMapper implements CsvMapper<Setor> {

    public static final String[] CABECALHO = {"ID", "CAMPUS_ID", "TIPO_SETOR"};

    @Override
    public String[] paraColunas(Setor setor) {
        return new String[] {
            setor.getId(),
            setor.getCampusId(),
            setor.getTipoSetor().name()
        };
    }

    @Override
    public Setor deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de setor inválido.");
        }
        return Setor.recriar(
            colunas[0],
            colunas[1],
            TipoSetor.valueOf(colunas[2])
        );
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\TurmaMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.DiaSemana;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.util.CsvUtils;

public class TurmaMapper implements CsvMapper<Turma> {

    public static final String[] CABECALHO = {
        "ID",
        "TIPO",
        "TURMA_PAI_ID",
        "CODIGO",
        "DISCIPLINA_ID",
        "PERIODO",
        "DOCENTES",
        "VAGAS_DISPONIVEIS",
        "VAGAS_TOTAIS",
        "HORARIOS",
        "STATUS",
        "REGRA_RECUPERACAO"
    };

    @Override
    public String[] paraColunas(Turma turma) {
        String[] docentes = turma.getDocentesId().toArray(new String[0]);
        String docentesTexto = CsvUtils.juntarCamposInternos(docentes);

        String[] horarios = new String[turma.getHorarios().size()];
        int indice = 0;

        for (HorarioAula horario : turma.getHorarios()) {
            BlocoHorario bloco = horario.getBlocoHorario();
            String[] dados = {
                horario.getDiaSemana().name(),
                bloco.codigo(),
                bloco.inicio().toString(),
                bloco.fim().toString(),
                Integer.toString(bloco.qteAulas())
            };
            horarios[indice] = CsvUtils.juntarCamposInternos(dados);
            indice++;
        }

        String regra = "";
        if (turma.getRegraRecuperacao().isPresent()) {
            regra = turma.getRegraRecuperacao().get().name();
        }

        return new String[] {
            turma.getId(),
            turma.getTipoTurma().name(),
            turma.getTurmaPaiId().orElse(""),
            turma.getCodigo(),
            turma.getDisciplinaId(),
            formatarPeriodo(turma.getPeriodo()),
            docentesTexto,
            Integer.toString(turma.getVagasDisponiveis()),
            Integer.toString(turma.getVagasTotais()),
            CsvUtils.juntarCamposInternos(horarios),
            turma.getStatus().name(),
            regra
        };
    }

    @Override
    public Turma deColunas(String[] colunas) {
        if (colunas == null || colunas.length != CABECALHO.length) {
            throw new IllegalArgumentException("Registro de turma inválido.");
        }

        Set<String> docentes = new HashSet<>();
        String[] listaDocentes = CsvUtils.separarCamposInternos(colunas[6]);
        for (String docente : listaDocentes) {
            if (!docente.isEmpty()) {
                docentes.add(docente);
            }
        }

        Set<HorarioAula> horarios = new HashSet<>();
        String[] listaHorarios = CsvUtils.separarCamposInternos(colunas[9]);
        for (String registro : listaHorarios) {
            if (registro.isEmpty()) {
                continue;
            }

            String[] dados = CsvUtils.separarCamposInternos(registro);
            if (dados.length != 5) {
                throw new IllegalArgumentException("Horário da turma inválido.");
            }

            BlocoHorario bloco = new BlocoHorario(
                dados[1],
                LocalTime.parse(dados[2]),
                LocalTime.parse(dados[3]),
                Integer.parseInt(dados[4])
            );
            horarios.add(new HorarioAula(bloco, DiaSemana.valueOf(dados[0])));
        }

        RegraRecuperacao regra = null;
        if (!colunas[11].isEmpty()) {
            regra = RegraRecuperacao.valueOf(colunas[11]);
        }

        String turmaPaiId = colunas[2].isEmpty() ? null : colunas[2];

        return Turma.recriar(
            colunas[0],
            turmaPaiId,
            StatusTurma.valueOf(colunas[10]),
            Integer.parseInt(colunas[7]),
            docentes,
            horarios,
            regra,
            TipoTurma.valueOf(colunas[1]),
            colunas[3],
            colunas[4],
            PeriodoLetivo.parsePeriodo(colunas[5]),
            Integer.parseInt(colunas[8])
        );
    }

    private String formatarPeriodo(PeriodoLetivo periodo) {
        return periodo.getAno() + "-" + periodo.getSemestre().getCodigo();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\dao\mappers\UsuarioMapper.java
```java
package com.ssqm.portal.dao.mappers;

import java.time.LocalDate;
import java.util.Arrays;

import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.enums.EstadoCivil;
import com.ssqm.portal.model.enums.Sexo;
import com.ssqm.portal.model.enums.TipoDocMilitar;
import com.ssqm.portal.model.enums.UF;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.DocMilitar;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Identidade;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.model.valueobjects.TituloEleitor;
import com.ssqm.portal.util.CsvUtils;

public class UsuarioMapper implements CsvMapper<Usuario> {

    public static final String[] CABECALHO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME_COMPLETO", "NOME_SOCIAL", "DATA_NASCIMENTO",
        "SENHA_HASH", "EMAIL", "ATIVO", "TELEFONE", "TELEFONE_NACIONAL", "CEP",
        "LOGRADOURO", "NUMERO_ENDERECO", "COMPLEMENTO", "CIDADE", "BAIRRO", "UF_ENDERECO",
        "IDENTIDADE_VALOR", "IDENTIDADE_ORGAO", "IDENTIDADE_UF", "SEXO", "NOME_PAI",
        "NOME_MAE", "ESTADO_CIVIL", "NACIONALIDADE", "NATURALIDADE", "TITULO_ELEITOR",
        "TITULO_DATA_EXPEDICAO", "DOC_MILITAR_NUMERO", "DOC_MILITAR_TIPO",
        "DOC_MILITAR_ORGAO", "DOC_MILITAR_DATA_EXPEDICAO"
    };

    private static final String[] CABECALHO_ANTIGO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME_COMPLETO", "EMAIL", "SENHA_HASH",
        "REGISTRO_ESPECIFICO"
    };

    @Override
    public boolean aceitaCabecalho(String[] lido, String[] atual) {
        return Arrays.equals(lido, atual) || Arrays.equals(lido, CABECALHO_ANTIGO);
    }

    @Override
    public String[] paraColunas(Usuario usuario) {
        DadosCivis dados = usuario.getDadosCivis();
        Identidade identidade = dados.identidade();
        Endereco endereco = usuario.getEndereco();
        Telefone telefone = usuario.getTelefone();
        TituloEleitor titulo = dados.tituloEleitor().orElse(null);
        DocMilitar militar = dados.docMilitar().orElse(null);

        String numeroTitulo = "";
        String dataTitulo = "";
        if (titulo != null) {
            numeroTitulo = titulo.numero();
            dataTitulo = titulo.dataExpedicao().toString();
        }

        String numeroMilitar = "";
        String tipoMilitar = "";
        String orgaoMilitar = "";
        String dataMilitar = "";
        if (militar != null) {
            numeroMilitar = militar.numeroRA();
            tipoMilitar = militar.tipo().name();
            orgaoMilitar = valorOuVazio(militar.orgaoExpedidor());
            dataMilitar = militar.dataExpedicao().toString();
        }

        return new String[] {
            "USUARIO", usuario.getCpf().numero(), usuario.getNomeCompleto(),
            usuario.getNomeSocial().orElse(""), usuario.getDataNascimento().toString(),
            usuario.getSenhaHash(), usuario.getEmail().endereco(),
            Boolean.toString(usuario.isAtivo()), telefone.numero(),
            Boolean.toString(telefone.nacional()), endereco.cep(), endereco.logradouro(),
            endereco.numero(), endereco.complemento().orElse(""), endereco.cidade(),
            endereco.bairro(), endereco.uf().name(), identidade.valor(),
            identidade.orgaoExpedidor(), identidade.ufEmissao().name(), dados.sexo().name(),
            dados.nomePai().orElse(""), dados.nomeMae().orElse(""), dados.estadoCivil().name(),
            dados.nacionalidade(), dados.naturalidade(), numeroTitulo, dataTitulo,
            numeroMilitar, tipoMilitar, orgaoMilitar, dataMilitar
        };
    }

    @Override
    public Usuario deColunas(String[] colunas) {
        if (colunas != null && colunas.length == 6 && "USUARIO".equals(colunas[0])) {
            return lerFormatoAntigo(colunas);
        }

        if (colunas == null || colunas.length != CABECALHO.length
                || !"USUARIO".equals(colunas[0])) {
            throw new IllegalArgumentException("Registro de usuário inválido.");
        }

        Endereco endereco = new Endereco(
            colunas[10], colunas[11], colunas[12], valorOuNulo(colunas[13]),
            colunas[14], colunas[15], UF.valueOf(colunas[16])
        );
        Telefone telefone = new Telefone(colunas[8], lerBooleano(colunas[9]));
        Identidade identidade = new Identidade(
            colunas[17], colunas[18], UF.valueOf(colunas[19])
        );

        TituloEleitor titulo = null;
        if (!colunas[26].isEmpty()) {
            titulo = new TituloEleitor(colunas[26], LocalDate.parse(colunas[27]));
        }

        DocMilitar militar = null;
        if (!colunas[28].isEmpty()) {
            militar = new DocMilitar(
                colunas[28], TipoDocMilitar.valueOf(colunas[29]),
                valorOuNulo(colunas[30]), LocalDate.parse(colunas[31])
            );
        }

        DadosCivis dados = new DadosCivis(
            identidade, Sexo.valueOf(colunas[20]), valorOuNulo(colunas[21]),
            valorOuNulo(colunas[22]), EstadoCivil.valueOf(colunas[23]),
            colunas[24], colunas[25], titulo, militar
        );

        return Usuario.recriar(
            lerBooleano(colunas[7]), colunas[2], valorOuNulo(colunas[3]),
            LocalDate.parse(colunas[4]), colunas[5], new Email(colunas[6]),
            new CPF(colunas[1]), telefone, endereco, dados
        );
    }

    private Usuario lerFormatoAntigo(String[] colunas) {
        String[] dadosAntigos = CsvUtils.separarCamposInternos(colunas[5]);
        if (dadosAntigos.length != 27) {
            throw new IllegalArgumentException("Registro antigo de usuário inválido.");
        }

        Endereco endereco = new Endereco(
            dadosAntigos[5], dadosAntigos[6], dadosAntigos[7], valorOuNulo(dadosAntigos[8]),
            dadosAntigos[9], dadosAntigos[10], UF.valueOf(dadosAntigos[11])
        );
        Telefone telefone = new Telefone(dadosAntigos[3], lerBooleano(dadosAntigos[4]));
        Identidade identidade = new Identidade(
            dadosAntigos[12], dadosAntigos[13], UF.valueOf(dadosAntigos[14])
        );

        TituloEleitor titulo = null;
        if (!dadosAntigos[21].isEmpty()) {
            titulo = new TituloEleitor(dadosAntigos[21], LocalDate.parse(dadosAntigos[22]));
        }

        DocMilitar militar = null;
        if (!dadosAntigos[23].isEmpty()) {
            militar = new DocMilitar(
                dadosAntigos[23], TipoDocMilitar.valueOf(dadosAntigos[24]),
                valorOuNulo(dadosAntigos[25]), LocalDate.parse(dadosAntigos[26])
            );
        }

        DadosCivis dados = new DadosCivis(
            identidade, Sexo.valueOf(dadosAntigos[15]), valorOuNulo(dadosAntigos[16]),
            valorOuNulo(dadosAntigos[17]), EstadoCivil.valueOf(dadosAntigos[18]),
            dadosAntigos[19], dadosAntigos[20], titulo, militar
        );

        return Usuario.recriar(
            lerBooleano(dadosAntigos[2]), colunas[2], valorOuNulo(dadosAntigos[0]),
            LocalDate.parse(dadosAntigos[1]), colunas[4], new Email(colunas[3]),
            new CPF(colunas[1]), telefone, endereco, dados
        );
    }

    private boolean lerBooleano(String valor) {
        if ("true".equalsIgnoreCase(valor)) {
            return true;
        }
        if ("false".equalsIgnoreCase(valor)) {
            return false;
        }
        throw new IllegalArgumentException("Valor booleano inválido no CSV: " + valor);
    }

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    private String valorOuNulo(String valor) {
        return valor == null || valor.isEmpty() ? null : valor;
    }
}

```
