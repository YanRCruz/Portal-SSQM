
### src/main/java/com/ssqm/portal/dao/DAOs.java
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

### src/main/java/com/ssqm/portal/dao/GerenciadorDados.java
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

### src/main/java/com/ssqm/portal/dao/impl/ArquivoCsv.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/AproveitamentoEstudosDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/CampusDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/CursoDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/DepartamentoDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/DiarioAvaliacoesDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/DisciplinaDAOFileImpl.java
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
                resultado.add(copiarEntidade(disciplina));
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
                resultado.add(copiarEntidade(disciplina));
            }
        }
        return resultado;
    }
}

```

### src/main/java/com/ssqm/portal/dao/impl/file/GenericDAOFileImpl.java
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

                if (!mapper.aceitaQuantidadeColunas(colunas, cabecalho.length)) {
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

    private void persistirParaArquivo(Map<String, T> dados) {
        List<String[]> registros = new ArrayList<>();

        for (T entidade : dados.values()) {
            registros.add(mapper.paraColunas(entidade));
        }

        try {
            ArquivoCsv.gravar(arquivo, cabecalho, registros);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gravar o arquivo " + arquivo.getFileName(), e);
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
            throw new IllegalArgumentException("Registro já cadastrado: " + id);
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
            throw new IllegalArgumentException("Registro não encontrado: " + id);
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

```

### src/main/java/com/ssqm/portal/dao/impl/file/MandatoGestaoDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/MatriculaDAOFileImpl.java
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
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorTurma(String turmaId) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getTurmaId().equals(turmaId)) {
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public List<MatriculaTurma> listarPorSituacao(SituacaoMatriculaTurma situacao) {
        List<MatriculaTurma> resultado = new ArrayList<>();
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getSituacao() == situacao) {
                resultado.add(copiarEntidade(matricula));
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
                resultado.add(copiarEntidade(matricula));
            }
        }
        return resultado;
    }

    @Override
    public Optional<MatriculaTurma> buscarPorDiscenteETurma(String discenteId, String turmaId) {
        for (MatriculaTurma matricula : cacheEmMemoria.values()) {
            if (matricula.getDiscenteId().equals(discenteId)
                    && matricula.getTurmaId().equals(turmaId)) {
                return Optional.of(copiarEntidade(matricula));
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

### src/main/java/com/ssqm/portal/dao/impl/file/MatrizCurricularDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/PapelInstitucionalDAOFileImpl.java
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
                resultado.add(copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<PapelInstitucional> listarPorPerfil(PerfilAcesso perfil) {
        List<PapelInstitucional> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel.getPerfilAcesso() == perfil) {
                resultado.add(copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Discente> listarApenasDiscentes() {
        List<Discente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Discente) {
                resultado.add((Discente) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Docente> listarApenasDocentes() {
        List<Docente> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Docente) {
                resultado.add((Docente) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<TAE> listarApenasTAEs() {
        List<TAE> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof TAE) {
                resultado.add((TAE) copiarEntidade(papel));
            }
        }
        return resultado;
    }

    @Override
    public List<Servidor> listarServidores() {
        List<Servidor> resultado = new ArrayList<>();
        for (PapelInstitucional papel : cacheEmMemoria.values()) {
            if (papel instanceof Servidor) {
                resultado.add((Servidor) copiarEntidade(papel));
            }
        }
        return resultado;
    }
}
```

### src/main/java/com/ssqm/portal/dao/impl/file/PresencaDAOFileImpl.java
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
            if (registro.getTurmaId().equals(turmaId)) resultado.add(copiarEntidade(registro));
        }
        return resultado;
    }

    @Override
    public List<RegistroAula> listarPorMatricula(String matriculaId) {
        List<RegistroAula> resultado = new ArrayList<>();
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getPresencas().containsKey(matriculaId)) resultado.add(copiarEntidade(registro));
        }
        return resultado;
    }

    @Override
    public Optional<RegistroAula> buscarPorTurmaEData(String turmaId, LocalDate data) {
        for (RegistroAula registro : cacheEmMemoria.values()) {
            if (registro.getTurmaId().equals(turmaId) && registro.getData().equals(data)) return Optional.of(copiarEntidade(registro));
        }
        return Optional.empty();
    }
}

```

### src/main/java/com/ssqm/portal/dao/impl/file/RegraEquivalenciaDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/RegrasInstitucionaisDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/SetorDAOFileImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/file/TurmaDAOFileImpl.java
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
        validarVinculosDasSubturmas();
    }

    private void validarVinculosDasSubturmas() {
        for (Turma turma : cacheEmMemoria.values()) {
            if (!turma.isTurmaPratica()) {
                continue;
            }

            String turmaPaiId = turma.getTurmaPaiId().orElse(null);
            Turma turmaPai = cacheEmMemoria.get(turmaPaiId);

            if (turmaPai == null) {
                throw new IllegalArgumentException(
                        "A turma prática " + turma.getCodigo() + " não possui uma turma-pai cadastrada.");
            }

            if (turmaPai.isTurmaPratica()) {
                throw new IllegalArgumentException(
                        "A turma-pai da turma prática " + turma.getCodigo() + " também é prática.");
            }

            if (!turmaPai.getDisciplinaId().equals(turma.getDisciplinaId())
                    || !turmaPai.getPeriodo().equals(turma.getPeriodo())) {
                throw new IllegalArgumentException(
                        "A turma prática " + turma.getCodigo()
                        + " não corresponde à disciplina e ao período da turma-pai.");
            }
        }
    }

    @Override
    public void salvar(Turma turma) {
        validarVinculo(turma);
        super.salvar(turma);
    }

    @Override
    public void atualizar(Turma turma) {
        validarVinculo(turma);
        super.atualizar(turma);
    }

    @Override
    public void deletar(String id) {
        if (id != null) {
            for (Turma turma : cacheEmMemoria.values()) {
                if (turma.getTurmaPaiId().isPresent()
                        && turma.getTurmaPaiId().get().equals(id.trim())) {
                    throw new IllegalStateException(
                            "Não é possível excluir uma turma que ainda possui subturmas práticas.");
                }
            }
        }
        super.deletar(id);
    }

    private void validarVinculo(Turma turma) {
        if (turma == null) {
            throw new IllegalArgumentException("A turma deve ser informada.");
        }
        if (!turma.isTurmaPratica()) {
            return;
        }

        String turmaPaiId = turma.getTurmaPaiId().orElse(null);
        Turma turmaPai = cacheEmMemoria.get(turmaPaiId);
        if (turmaPai == null || turmaPai.isTurmaPratica()) {
            throw new IllegalArgumentException("A turma prática deve possuir uma turma-pai teórica cadastrada.");
        }
        if (!turmaPai.getDisciplinaId().equals(turma.getDisciplinaId())
                || !turmaPai.getPeriodo().equals(turma.getPeriodo())) {
            throw new IllegalArgumentException(
                    "A turma prática deve pertencer à mesma disciplina e período da turma-pai.");
        }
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
                return Optional.of(copiarEntidade(turma));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Turma> listarPorDisciplina(String disciplinaId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDisciplinaId().equals(disciplinaId)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorDocente(String docenteId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getDocentesId().contains(docenteId)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }

    @Override
    public List<Turma> listarPorPeriodo(PeriodoLetivo periodo) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : cacheEmMemoria.values()) {
            if (turma.getPeriodo().equals(periodo)) {
                resultado.add(copiarEntidade(turma));
            }
        }
        return resultado;
    }
}

```

### src/main/java/com/ssqm/portal/dao/impl/file/UsuarioDAOFileImpl.java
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
                return Optional.of(copiarEntidade(usuario));
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Usuario> listarAtivos() {
        List<Usuario> ativos = new ArrayList<>();

        for (Usuario usuario : cacheEmMemoria.values()) {
            if (usuario.isAtivo()) {
                ativos.add(copiarEntidade(usuario));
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

### src/main/java/com/ssqm/portal/dao/impl/memory/AproveitamentoEstudosDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/CampusDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/CursoDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/DepartamentoDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/DiarioAvaliacoesDAOMemoryImpl.java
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
    public void salvar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (cache.containsKey(turmaId)) throw new IllegalArgumentException("Já existe diário para a turma: " + turmaId);
        cache.put(turmaId, diario);
    }

    @Override
    public Optional<DiarioAvaliacoes> buscarPorTurma(String turmaId) {
        return Optional.ofNullable(cache.get(turmaId));
    }

    @Override
    public List<DiarioAvaliacoes> listarTodos() {
        return new ArrayList<>(cache.values());
    }

    @Override
    public void atualizar(String turmaId, DiarioAvaliacoes diario) {
        validar(turmaId, diario);
        if (!cache.containsKey(turmaId)) throw new IllegalArgumentException("Diário não encontrado: " + turmaId);
        cache.put(turmaId, diario);
    }

    @Override
    public void deletar(String turmaId) {
        cache.remove(turmaId);
    }

    private void validar(String turmaId, DiarioAvaliacoes diario) {
        if (turmaId == null || turmaId.trim().isEmpty() || diario == null) {
            throw new IllegalArgumentException("Turma e diário são obrigatórios.");
        }
    }
}

```

### src/main/java/com/ssqm/portal/dao/impl/memory/DisciplinaDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/GenericDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/MandatoGestaoDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/MatriculaDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/MatrizCurricularDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/PapelInstitucionalDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/PresencaDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/RegraEquivalenciaDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/RegrasInstitucionaisDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/SetorDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/TurmaDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/impl/memory/UsuarioDAOMemoryImpl.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/AproveitamentoEstudosDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public interface AproveitamentoEstudosDAO extends GenericDAO<AproveitamentoEstudos, String> {
}

```

### src/main/java/com/ssqm/portal/dao/interfaces/CampusDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Campus;

public interface CampusDAO extends GenericDAO<Campus, String> {

}
```

### src/main/java/com/ssqm/portal/dao/interfaces/CursoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Curso;

public interface CursoDAO extends GenericDAO<Curso, String> {

}
```

### src/main/java/com/ssqm/portal/dao/interfaces/DepartamentoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Departamento;

public interface DepartamentoDAO extends GenericDAO<Departamento, String> {

}
```

### src/main/java/com/ssqm/portal/dao/interfaces/DiarioAvaliacoesDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/DisciplinaDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/GenericDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/MandatoGestaoDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MandatoGestao;

public interface MandatoGestaoDAO extends GenericDAO<MandatoGestao, String> {
}

```

### src/main/java/com/ssqm/portal/dao/interfaces/MatriculaDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/MatrizCurricularDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MatrizCurricular;

public interface MatrizCurricularDAO extends GenericDAO<MatrizCurricular, String> {

}
```

### src/main/java/com/ssqm/portal/dao/interfaces/PapelInstitucionalDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/PresencaDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/RegraEquivalenciaDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.RegraEquivalencia;

public interface RegraEquivalenciaDAO extends GenericDAO<RegraEquivalencia, String> {
}

```

### src/main/java/com/ssqm/portal/dao/interfaces/RegrasInstitucionaisDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import java.util.Optional;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public interface RegrasInstitucionaisDAO {
    Optional<RegrasInstitucionais> buscar();
    void salvarOuAtualizar(RegrasInstitucionais regras);
}

```

### src/main/java/com/ssqm/portal/dao/interfaces/SetorDAO.java
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Setor;

public interface SetorDAO extends GenericDAO<Setor, String> {
}

```

### src/main/java/com/ssqm/portal/dao/interfaces/TurmaDAO.java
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

### src/main/java/com/ssqm/portal/dao/interfaces/UsuarioDAO.java
```java
package com.celina.ssqm.dao;

import com.celina.ssqm.exception.DatabaseException;
import com.celina.ssqm.model.Usuario;
import com.celina.ssqm.util.PasswordUtils;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UsuarioDAO {

    public Optional<Usuario> buscarPorEmail(String email) {
        String sql = "SELECT id, nome, email, senha_hash, perfil, ativo FROM usuarios WHERE email = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email.trim().toLowerCase());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNome(rs.getString("nome"));
                    u.setEmail(rs.getString("email"));
                    u.setSenha(rs.getString("senha_hash")); // Já vem com hash do banco
                    u.setPerfil(com.celina.ssqm.model.Perfil.valueOf(rs.getString("perfil")));
                    u.setAtivo(rs.getBoolean("ativo"));
                    return Optional.of(u);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Erro ao buscar usuário por e-mail.", e);
        }
        return Optional.empty();
    }

    public boolean atualizarSenhaPorEmail(String email, String novaSenhaTextoPuro) {
        String sql = "UPDATE usuarios SET senha_hash = ? WHERE email = ? AND ativo = TRUE";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String hash = PasswordUtils.gerarHash(novaSenhaTextoPuro);
            stmt.setString(1, hash);
            stmt.setString(2, email.trim().toLowerCase());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Erro ao atualizar a senha do usuário.", e);
        }
    }
}
```

### src/main/java/com/ssqm/portal/dao/ModoPersistencia.java
```java
package com.ssqm.portal.dao;

public enum ModoPersistencia {

    MEMORIA,
    ARQUIVO_CSV

}
```

### src/main/java/com/ssqm/portal/model/dto/AlteracaoSenhaDTO.java
```java
package com.ssqm.portal.model.dto;

import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.util.SecurityUtil;

import java.util.Arrays;

public record AlteracaoSenhaDTO(CPF usuarioCpf, char[] senhaAtual, char[] novaSenha) {
    public AlteracaoSenhaDTO {
        verificarNulidade(usuarioCpf, "O CPF do usuário");
        verificarNulidade(senhaAtual, "A senha atual");
        verificarNulidade(novaSenha, "A nova senha");

        if (senhaAtual.length == 0) {
            throw new IllegalArgumentException("A senha atual não pode ser vazia");
        }

        if (novaSenha.length == 0) {
            throw new IllegalArgumentException("A nova senha não pode ser vazia");
        }

        if (Arrays.equals(senhaAtual, novaSenha)) {
            throw new IllegalArgumentException("A nova senha e a senha antiga não podem ser iguais.");
        }
    }

    public void limparSenhas() {
        SecurityUtil.limparSenha(senhaAtual, novaSenha);
    }

    private void verificarNulidade(Object o, String nome) {
        if (o == null) {
            throw new IllegalArgumentException(nome + " não pode ser null.");
        }
    }

    @Override
    public String toString() {
        return "AlteracaoSenhaDTO[usuarioCpf: " + usuarioCpf.mascarado() + "]";
    }
}

```

### src/main/java/com/ssqm/portal/model/dto/ContextoAcessoDTO.java
```java
package com.ssqm.portal.model.dto;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.TipoPapel;

public record ContextoAcessoDTO(String papelId, TipoPapel tipoPapel, PerfilAcesso permissao, String unidadeId,
    String nomeUnidade, String rotuloExibicao) {


    public ContextoAcessoDTO {
        validarString(papelId, "id do papel institucional");
        validarString(unidadeId, "id da unidade institucional");
        validarString(nomeUnidade, "nome da unidade");
        validarString(rotuloExibicao, "rótulo de exibição");

        if (tipoPapel == null) {
            throw new IllegalArgumentException("O tipo de papel não pode ser null");
        }

        if (permissao == null) {
            throw new IllegalArgumentException("O perfil de acesso não pode ser null");
        }

        papelId = papelId.trim();
        unidadeId = unidadeId.trim();
        nomeUnidade = nomeUnidade.trim();
        rotuloExibicao = rotuloExibicao.trim();
    }

    @Override
    public String toString() {
        return rotuloExibicao;
    }

    private static void validarString(String valor, String nome) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor de " + nome + " não pode ser null.");
        }

        if (valor.isBlank()) {
            throw new IllegalArgumentException("O valor de " + nome + " não pode ser vazio.");
        }
    }
}

```

### src/main/java/com/ssqm/portal/model/dto/CredenciaisLoginDTO.java
```java
package com.ssqm.portal.model.dto;

import com.ssqm.portal.util.SecurityUtil;

public record CredenciaisLoginDTO(String identificador, char[] senha) { /*O char[] é uma recomendação oficial da Oracle */ 

    public CredenciaisLoginDTO {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("O identificador é obrigatório.");
        }

        if (senha == null || senha.length == 0) {
            throw new IllegalArgumentException("A senha é obrigatória.");
        }

        identificador = identificador.trim();
    }

    public void limparSenha() {
        SecurityUtil.limparSenha(senha);
    }

    @Override
    public String toString() {
        return "CredenciaisLoginDTO[senha: ****]";
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/Cargo.java
```java
package com.ssqm.portal.model.enums;

public enum Cargo {
    PSICOLOGO(ClassificacaoEscolaridadeTAE.E),
    ASSISTENTE_SOCIAL(ClassificacaoEscolaridadeTAE.E),
    AUXILIAR_BIBLIOTECA(ClassificacaoEscolaridadeTAE.C),
    ASSISTENTE_ALUNOS(ClassificacaoEscolaridadeTAE.C),
    ASSISTENTE_ADMIN(ClassificacaoEscolaridadeTAE.D),
    TECNICO_TI(ClassificacaoEscolaridadeTAE.D),
    TECNICO_LABORATORIO(ClassificacaoEscolaridadeTAE.D),
    ANALISTA_TI(ClassificacaoEscolaridadeTAE.E),
    BIBLIOTECARIO(ClassificacaoEscolaridadeTAE.E),
    SECRETARIO_EXECUTIVO(ClassificacaoEscolaridadeTAE.E),
    PEDAGOGO(ClassificacaoEscolaridadeTAE.E);

    private final ClassificacaoEscolaridadeTAE classficacao;

    Cargo(ClassificacaoEscolaridadeTAE classficacao) {
        this.classficacao = classficacao;
    }

    public ClassificacaoEscolaridadeTAE getClassficacao() {
        return classficacao;
    }
}
```

### src/main/java/com/ssqm/portal/model/enums/ClassificacaoEscolaridadeTAE.java
```java
package com.ssqm.portal.model.enums;

public enum ClassificacaoEscolaridadeTAE {
    A("Ensino Fundamental Incompleto"),
    B("Ensino Fundamental"),
    C("Ensino Fundamental Completo/ Médio"),
    D("Ensino Médio Completo/ Técnico"),
    E("Ensino Superior Completo");

    private final String escolaridadeExigida;

    ClassificacaoEscolaridadeTAE(String escolaridadeExigida) {
        this.escolaridadeExigida = escolaridadeExigida;
    }

    public String getEscolaridadeExigida() {
        return escolaridadeExigida;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/Conceito.java
```java
package com.ssqm.portal.model.enums;

public enum Conceito {
    A("Conceito A", 5),
    B("Conceito B", 4),
    C("Conceito C", 3),
    D("Conceito D", 2),
    E("Conceito E", 1);

    private final String descricao;
    private final int nivel;

    Conceito(String descricao, int nivel) {
        this.descricao = descricao;
        this.nivel = nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isSuperiorA(Conceito outro) {
        if (outro == null) {
            throw new IllegalArgumentException("O conceito de comparação não pode ser nulo.");
        }
        return nivel > outro.nivel;
    }

    public boolean isSuperiorOuIgualA(Conceito outro) {
        if (outro == null) {
            throw new IllegalArgumentException("O conceito de comparação não pode ser nulo.");
        }
        return nivel >= outro.nivel;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/CriterioConclusaoMatricula.java
```java
package com.ssqm.portal.model.enums;

public enum CriterioConclusaoMatricula {
    MEDIA,
    PROVA_FINAL,
    CONCEITO,
    FALTA,
    DESEMPENHO_E_FALTA
}

```

### src/main/java/com/ssqm/portal/model/enums/DesfechoMatricula.java
```java
package com.ssqm.portal.model.enums;

public enum DesfechoMatricula {
    APROVADO,
    REPROVADO
}

```

### src/main/java/com/ssqm/portal/model/enums/DiaSemana.java
```java
package com.ssqm.portal.model.enums;

import java.time.DayOfWeek;

public enum DiaSemana {
    SEG("Segunda-feira", DayOfWeek.MONDAY),
    TER("Terça-feira", DayOfWeek.TUESDAY),
    QUA("Quarta-feira", DayOfWeek.WEDNESDAY),
    QUI("Quinta-feira", DayOfWeek.THURSDAY),
    SEX("Sexta-feira", DayOfWeek.FRIDAY),
    SAB("Sábado", DayOfWeek.SATURDAY);

    private final String descricao;
    private final DayOfWeek day;

    DiaSemana(String descricao, DayOfWeek day) {
        this.descricao = descricao;
        this.day = day;
    }

    public String getDescricao() {
        return descricao;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public static DiaSemana converterDoIngles(DayOfWeek day) {
        if (day == null) {
            throw new IllegalArgumentException("O dia da semana não pode ser nulo.");
        }

        for (DiaSemana dia : values()) {
            if (dia.day == day) {
                return dia;
            }
        }

        throw new IllegalArgumentException("O dia " + day + " não é utilizado nos horários acadêmicos.");
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/EscopoGestao.java
```java
package com.ssqm.portal.model.enums;

import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public enum EscopoGestao {
    REITORIA("Reitoria"),
    CAMPUS("Campus"),
    SETOR("Setor"),
    DEPARTAMENTO("Departamento"),
    CURSO("Curso");

    private final String descricao;

    EscopoGestao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public boolean isCompativelCom(UnidadeReferencia unidadeRef) {
        return unidadeRef != null && this == unidadeRef.escopo();
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/EstadoCivil.java
```java
package com.ssqm.portal.model.enums;

public enum EstadoCivil {
    SOLTEIRO("Solteiro"),
    CASADO("Casado"),
    DIVORCIADO("Divorciado"),
    VIUVO("Viúvo"),
    UNIAO_ESTAVEL("União estável");

    private final String descricao;

    EstadoCivil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/FormaIngresso.java
```java
package com.ssqm.portal.model.enums;

public enum FormaIngresso {
    SISU("SISU"),
    VESTIBULAR("Vestibular"),
    TRANSFERENCIA_EXTERNA("Transferência externa"),
    TRANSFERENCIA_INTERNA("Transferência interna"),
    PORTADOR_DIPLOMA("Portador de diploma"),
    REOPCAO("Reopção"),
    SORTEIO("Sorteio"),
    PROCESSO_SELETIVO("Processo seletivo");

    private final String descricao;

    FormaIngresso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/FuncaoGestao.java
```java
package com.ssqm.portal.model.enums;

public enum FuncaoGestao {
    REITOR("Reitor", true, EscopoGestao.REITORIA, true),
    PRO_REITOR("Pro-Reitor", true, EscopoGestao.REITORIA, false),
    DIRETOR_GERAL("Diretor-Geral", false, EscopoGestao.CAMPUS, true),
    DIRETOR_ENSINO("Diretor de Ensino", true, EscopoGestao.CAMPUS, true),
    CHEFE_SETOR("Chefe de Setor", false, EscopoGestao.SETOR, true),
    CHEFE_DEPARTAMENTO("Chefe de Departamento", true, EscopoGestao.DEPARTAMENTO, true),
    COORDENADOR_CURSO("Coordenador de Curso", true, EscopoGestao.CURSO, true),
    VICE_COORDENADOR_CURSO("Vice-Coordenador de Curso", true, EscopoGestao.CURSO, true);

    private final String descricao;
    private final boolean somenteDocente;
    private final EscopoGestao escopo;
    private final boolean cargoUnico;

    FuncaoGestao(String descricao, boolean somenteDocente, EscopoGestao escopo, boolean cargoUnico) {
        this.descricao = descricao;
        this.somenteDocente = somenteDocente;
        this.escopo = escopo;
        this.cargoUnico = cargoUnico;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public boolean isSomenteDocente() {
        return this.somenteDocente;
    }

    public EscopoGestao getEscopo() {
        return this.escopo;
    }

    public boolean isCargoUnico() {
        return this.cargoUnico;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/ModalidadeCurso.java
```java
package com.ssqm.portal.model.enums;

public enum ModalidadeCurso {
    PRESENCIAL("Presencial"),
    EAD("Educação a distância"),
    SEMI_PRESENCIAL("Semi-presencial");

    private final String descricao;

    ModalidadeCurso(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}

```

### src/main/java/com/ssqm/portal/model/enums/ModalidadeIngresso.java
```java
package com.ssqm.portal.model.enums;

public enum ModalidadeIngresso {
    AMPLA_CONCORRENCIA("Ampla concorrência"),
    ESCOLA_PUBLICA_RENDA("Escola pública - renda"),
    ESCOLA_PUBLICA_PPI("Escola pública - PPI"),
    PCD("Pessoa com deficiência"),
    QUILOMBOLA_INDIGENA("Quilombola/indígena");

    private final String descricao;

    ModalidadeIngresso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/NaturezaDisciplina.java
```java
package com.ssqm.portal.model.enums;

public enum NaturezaDisciplina {
    OBRIGATORIA("Componente de cumprimento obrigatório."),
    OPTATIVA("Componente escolhido entre opções previstas no currículo."),
    ELETIVA("Componente escolhido livremente, conforme as regras do curso.");

    private final String descricao;
    
    NaturezaDisciplina(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}

```

### src/main/java/com/ssqm/portal/model/enums/NivelEnsino.java
```java
package com.ssqm.portal.model.enums;

public enum NivelEnsino {
    TECNICO_INTEGRADO("Técnico integrado", NivelEscolaridade.FUNDAMENTAL_COMPLETO),
    TECNICO_SUBSEQUENTE("Técnico subsequente", NivelEscolaridade.MEDIO_COMPLETO),
    SUPERIOR("Superior", NivelEscolaridade.MEDIO_COMPLETO),
    POS_GRADUACAO("Pós-graduação", NivelEscolaridade.SUPERIOR_COMPLETO);

    private final String descricao;
    private final NivelEscolaridade escolaridadeExigida;

    NivelEnsino(String descricao, NivelEscolaridade escolaridadeExigida) {
        this.descricao = descricao;
        this.escolaridadeExigida = escolaridadeExigida;
    }

    public String getDescricao() {
        return descricao;
    }
    public NivelEscolaridade getEscolaridadeExigida() {
        return escolaridadeExigida;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/NivelEscolaridade.java
```java
package com.ssqm.portal.model.enums;

public enum NivelEscolaridade {
    FUNDAMENTAL_INCOMPLETO("Ensino fundamental incompleto"),
    FUNDAMENTAL_COMPLETO("Ensino fundamental completo"),
    MEDIO_INCOMPLETO("Ensino médio incompleto"),
    MEDIO_COMPLETO("Ensino médio completo"),
    SUPERIOR_INCOMPLETO("Ensino superior incompleto"),
    SUPERIOR_COMPLETO("Ensino superior completo"),
    POS_GRADUACAO("Pós-graduação");

    private final String descricao;

    NivelEscolaridade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/PerfilAcesso.java
```java
package com.ssqm.portal.model.enums;

public enum PerfilAcesso {
    COMUM, COORDENADOR_CURSO, ADMIN_ACADEMICO, ADMIN_RH, GESTOR_INSTITUCIONAL, SUPER_USUARIO;
}

```

### src/main/java/com/ssqm/portal/model/enums/Periodicidade.java
```java
package com.ssqm.portal.model.enums;

public enum Periodicidade {
    ANUAL("anual"),
    SEMESTRAL("semestral"),
    MODULAR("modular");

    private final String descricao;
    
    Periodicidade(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}

```

### src/main/java/com/ssqm/portal/model/enums/RegimeEnsino.java
```java
package com.ssqm.portal.model.enums;

public enum RegimeEnsino {
    SERIADO, CREDITO
}

```

### src/main/java/com/ssqm/portal/model/enums/RegraRecuperacao.java
```java
package com.ssqm.portal.model.enums;

import java.math.BigDecimal;

public enum RegraRecuperacao {
    SUBSTITUIR_SE_MAIOR,
    SUBSTITUIR_SEMPRE,
    MEDIA_ARITMETICA,
    NENHUMA;

    public BigDecimal aplicar(BigDecimal notaRegular, BigDecimal notaRecuperacao) {
        if (notaRegular == null || notaRecuperacao == null) {
            throw new IllegalArgumentException("As notas não podem ser nulas.");
        }

        switch (this) {
            case SUBSTITUIR_SE_MAIOR:
                return notaRegular.compareTo(notaRecuperacao) >= 0 ? notaRegular : notaRecuperacao;
            case SUBSTITUIR_SEMPRE:
                return notaRecuperacao;
            case MEDIA_ARITMETICA:
                return notaRegular.add(notaRecuperacao).divide(BigDecimal.valueOf(2));
            case NENHUMA:
                return notaRegular;
            default:
                throw new IllegalStateException("Regra de recuperação não reconhecida.");
        }
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/SemestreLetivo.java
```java
package com.ssqm.portal.model.enums;

public enum SemestreLetivo {
    SEM_1(".1", false, 10),
    FERIAS_INVERNO(".1F", true, 20),
    SEM_2(".2", false, 30),
    FERIAS_VERAO(".2F", true, 40);

    private final String codigo;
    private final boolean ferias;
    private final int ordemCronologica;

    SemestreLetivo(String codigo, boolean ferias, int ordemCronologica) {
        this.codigo = codigo;
        this.ferias = ferias;
        this.ordemCronologica = ordemCronologica;
    }

    public String getCodigo() { return codigo; }
    public boolean isFerias() { return ferias; }
    public int getOrdemCronologica() { return ordemCronologica; }

    public static SemestreLetivo parse(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do semestre não pode ser vazio.");
        }
        String valor = codigo.trim().toUpperCase();
        if (!valor.startsWith(".")) {
            valor = "." + valor;
        }
        for (SemestreLetivo semestre : values()) {
            if (semestre.codigo.equals(valor)) {
                return semestre;
            }
        }
        throw new IllegalArgumentException("Código de semestre inválido: " + codigo);
    }

    public SemestreLetivo proximoRegular() {
        switch (this) {
            case SEM_1:
            case FERIAS_INVERNO:
                return SEM_2;
            case SEM_2:
            case FERIAS_VERAO:
                return SEM_1;
            default:
                throw new IllegalStateException("Semestre letivo inválido.");
        }
    }

    public SemestreLetivo proximo() {
        return values()[(ordinal() + 1) % values().length];
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/Sexo.java
```java
package com.ssqm.portal.model.enums;

public enum Sexo {
    FEMININO('F', "Feminino"),
    MASCULINO('M', "Masculino");

    private final char siglaMEC;
    private final String descricao;

    Sexo(char siglaMEC, String descricao) {
        this.siglaMEC = siglaMEC;
        this.descricao = descricao;
    }

    public char getSiglaMEC() {
        return siglaMEC;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/SituacaoDiscente.java
```java
package com.ssqm.portal.model.enums;

public enum SituacaoDiscente {
    MATRICULADO(true, true), TRANCADO(false, true),
    JUBILADO(false, false), CONCLUIDO(false, false),
    DESLIGADO(false, false);

    public final boolean podeMatricular;
    public final boolean vinculoAtivo;

    SituacaoDiscente(boolean podeMatricular, boolean vinculoAtivo) {
        this.podeMatricular = podeMatricular;
        this.vinculoAtivo = vinculoAtivo;
    }

    public boolean isPodeMatricular() {
        return podeMatricular;
    }

    public boolean isVinculoAtivo() {
        return vinculoAtivo;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/SituacaoENADE.java
```java
package com.ssqm.portal.model.enums;

public enum SituacaoENADE {
    REGULAR("Regular", true),
    DISPENSADO("Dispensado", true),
    IRREGULAR("Irregular", false);

    private final String descricao;
    private final boolean aptoConcluir;

    SituacaoENADE(String descricao, boolean aptoConcluir) {
        this.descricao = descricao;
        this.aptoConcluir = aptoConcluir;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAptoConcluir() {
        return aptoConcluir;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/SituacaoFuncional.java
```java
package com.ssqm.portal.model.enums;

public enum SituacaoFuncional {
    ATIVO(true, true),
    FERIAS(false, true),
    LICENCA(false, true),
    AFASTADO(false, true),
    DESLIGADO(false, false);

    private final boolean emExercicio;
    private final boolean vinculoAtivo;

    SituacaoFuncional(boolean emExercicio, boolean vinculoAtivo) {
        this.emExercicio = emExercicio;
        this.vinculoAtivo = vinculoAtivo;
    }

    public boolean isEmExercicio() { return emExercicio; }
    public boolean isVinculoAtivo() { return vinculoAtivo; }
}

```

### src/main/java/com/ssqm/portal/model/enums/SituacaoMatriculaTurma.java
```java
package com.ssqm.portal.model.enums;

public enum SituacaoMatriculaTurma {
    RESERVADA("RES", "Reservada", true, false),
    EM_CURSO("CUR", "Em curso", true, true),
    TRANCADA("TRA", "Trancada", false, false),
    CANCELADA("CAN", "Cancelada", false, false),
    DISPENSADA("DIS", "Dispensada", false, false),
    CONCLUIDA("CON", "Concluída", false, false);

    private final String sigla;
    private final String descricao;
    private final boolean ocupaVaga;
    private final boolean permiteLancamento;

    SituacaoMatriculaTurma(String sigla, String descricao, boolean ocupaVaga, boolean permiteLancamento) {
        this.sigla = sigla;
        this.descricao = descricao;
        this.ocupaVaga = ocupaVaga;
        this.permiteLancamento = permiteLancamento;
    }

    public String getSigla() {
        return sigla;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isOcupaVaga() {
        return ocupaVaga;
    }

    public boolean isPermiteLancamento() {
        return permiteLancamento;
    }

    public boolean isFinalizada() {
        return this != RESERVADA && this != EM_CURSO;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/StatusAproveitamento.java
```java
package com.ssqm.portal.model.enums;

public enum StatusAproveitamento {
    SOLICITADO,
    DEFERIDO,
    INDEFERIDO
}

```

### src/main/java/com/ssqm/portal/model/enums/StatusTurma.java
```java
package com.ssqm.portal.model.enums;

public enum StatusTurma {
    ABERTA("Aberta"),
    ANDAMENTO("Em andamento"),
    CONCLUIDA("Concluída"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusTurma(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoAproveitamentoCH.java
```java
package com.ssqm.portal.model.enums;

public enum TipoAproveitamentoCH {
    ATIVIDADE_COMPLEMENTAR("Atividade complementar"),
    PRATICA_PROFISSIONAL("Prática profissional"),
    ESTAGIO_SUPERVISIONADO("Estágio supervisionado"),
    EXTENSAO("Extensão");

    private final String descricao;

    TipoAproveitamentoCH(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoAvaliacao.java
```java
package com.ssqm.portal.model.enums;

public enum TipoAvaliacao {
    REGULAR,
    RECUPERACAO,
    PROVA_FINAL
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoCampus.java
```java
package com.ssqm.portal.model.enums;

public enum TipoCampus {
    REITORIA,
    TRADICIONAL,
    AVANCADO
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoDoc.java
```java
package com.ssqm.portal.model.enums;

public enum TipoDoc {
    BOLETIM("Boletim Escolar"),
    HISTORICO_ESCOLAR("Histórico Escolar"),
    COMPROVANTE_MATRICULA("Comprovante de Matrícula"),
    DECLARACAO_VINCULO("Declaração de Vínculo Institucional"),
    DIARIO_TURMA("Diário de Classe e Notas");

    private final String titulo;

    TipoDoc(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoDocMilitar.java
```java
package com.ssqm.portal.model.enums;

public enum TipoDocMilitar {
    CAM(false),
    CDI(true),
    RESERVISTA(true),
    ISENCAO(true);

    private final boolean quitacaoDefinitiva;

    TipoDocMilitar(boolean quitacaoDefinitiva) {
        this.quitacaoDefinitiva = quitacaoDefinitiva;
    }

    public boolean isQuitacaoDefinitiva() {
        return quitacaoDefinitiva;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoPapel.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPapel {
    DISCENTE, DOCENTE, TAE
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoPresenca.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPresenca {
    PRESENCA,
    FALTA,
    FALTA_JUSTIFICADA
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoSetor.java
```java
package com.ssqm.portal.model.enums;

public enum TipoSetor {
    SECRETARIA_GERAL("Secretaria Geral"),
    RECURSOS_HUMANOS("Recursos Humanos"),
    SECRETARIA_DE_CURSO("Secretaria de Curso"),
    BIBLIOTECA("Biblioteca"),
    ASSISTENCIA_ESTUDANTIL("Assistência Estudantil"),
    LABORATORIOS("Laboratórios"),
    INFORMATICA("Tecnologia da Informação");

    private final String nomeOficial;

    TipoSetor(String nomeOficial) {
        this.nomeOficial = nomeOficial;
    }

    public String getNomeOficial() {
        return this.nomeOficial;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoSistemaAvaliacao.java
```java
package com.ssqm.portal.model.enums;

import com.ssqm.portal.model.domainservices.AvaliadorResultadoFinal;
import com.ssqm.portal.model.domainservices.CalculadoraMedia;
import com.ssqm.portal.model.interfaces.Nota;

public enum TipoSistemaAvaliacao {
    NUMERICO(null, null),
    CONCEITO(null, null);

    private final CalculadoraMedia calculadoraCorrelata;
    private final AvaliadorResultadoFinal avaliadorCorrelato;

    TipoSistemaAvaliacao(CalculadoraMedia calculadoraCorrelata, AvaliadorResultadoFinal avaliadorCorrelato) {
        this.calculadoraCorrelata = calculadoraCorrelata;
        this.avaliadorCorrelato = avaliadorCorrelato;
    }

    public CalculadoraMedia getCalculadoraCorrelata() {
        return calculadoraCorrelata;
    }

    public AvaliadorResultadoFinal getAvaliadorCorrelato() {
        return avaliadorCorrelato;
    }

    public boolean compativelCom(Nota nota) {
        return nota != null && nota.getSistema() == this;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/TipoSolicitacaoProtocolo.java
```java
package com.ssqm.portal.model.enums;

public enum TipoSolicitacaoProtocolo {

}

```

### src/main/java/com/ssqm/portal/model/enums/TipoTurma.java
```java
package com.ssqm.portal.model.enums;

public enum TipoTurma {
    TEORICA,
    PRATICA
}

```

### src/main/java/com/ssqm/portal/model/enums/Titulacao.java
```java
package com.ssqm.portal.model.enums;

public enum Titulacao {
    GRADUADO("Graduado", 1, false),
    ESPECIALISTA("Especialista", 2, false),
    MESTRE("Mestre", 3, true),
    DOUTOR("Doutor", 4, true),
    POS_DOUTOR("Pós-doutor", 5, true);

    private final String descricao;
    private final int nivelHierarquia;
    private final boolean aptoStrictoSensu;

    Titulacao(String descricao, int nivelHierarquia, boolean aptoStrictoSensu) {
        this.descricao = descricao;
        this.nivelHierarquia = nivelHierarquia;
        this.aptoStrictoSensu = aptoStrictoSensu;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNivelHierarquia() {
        return nivelHierarquia;
    }

    public boolean isAptoStrictoSensu() {
        return aptoStrictoSensu;
    }

    public boolean isSuperiorOuIgual(Titulacao outra) {
        if (outra == null) return false;
        return nivelHierarquia >= outra.nivelHierarquia;
    }
}


```

### src/main/java/com/ssqm/portal/model/enums/Turno.java
```java
package com.ssqm.portal.model.enums;

public enum Turno {
    MATUTINO("Matutino"),
    VESPERTINO("Vespertino"),
    NOTURNO("Noturno"),
    INTEGRAL("Integral");

    private final String descricao;

    Turno(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}

```

### src/main/java/com/ssqm/portal/model/enums/UF.java
```java
package com.ssqm.portal.model.enums;

public enum UF {
    AC(true), AL(true), AP(true), AM(true), BA(true), CE(true), DF(true),
    ES(true), GO(true), MA(true), MT(true), MS(true), MG(true), PA(true),
    PB(true), PR(true), PE(true), PI(true), RJ(true), RN(true), RS(true),
    RO(true), RR(true), SC(true), SP(true), SE(true), TO(true), EX(false);

    public final boolean nacional;

    UF(boolean nacional) {
        this.nacional = nacional;
    }
}

```

### src/main/java/com/ssqm/portal/model/enums/VinculoDocente.java
```java
package com.ssqm.portal.model.enums;

public enum VinculoDocente {
    EFETIVO(true),
    SUBSTITUTO(false),
    VISITANTE(false);

    private final boolean aptoCoordenacao;

    VinculoDocente(boolean aptoCoordenacao) {
        this.aptoCoordenacao = aptoCoordenacao;
    }

    public boolean isAptoCoordenacao() {
        return aptoCoordenacao;
    }
}

```
