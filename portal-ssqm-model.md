
## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\AvaliadorResultadoConceito.java
```java
package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class AvaliadorResultadoConceito implements AvaliadorResultadoFinal {

    @Override
    public ResultadoConclusaoMatricula avaliar(
            Nota notaDefinitiva,
            Percentual frequencia,
            boolean realizouProvaFinal,
            RegrasInstitucionais regras) {

        if (!(notaDefinitiva instanceof NotaConceito)) {
            throw new IllegalArgumentException("A nota deve ser um conceito.");
        }

        if (frequencia == null || regras == null) {
            throw new IllegalArgumentException("Os dados da avaliação não podem ser nulos.");
        }

        NotaConceito notaConceito = (NotaConceito) notaDefinitiva;
        BigDecimal notaNumerica = regras.getConversaoNota().paraNumerico(notaConceito.conceito());

        boolean frequenciaMinima = frequencia.isMaiorOuIgualA(regras.getFrequenciaMinima());
        BigDecimal minimaNumerica = realizouProvaFinal ? regras.getMediaMinimaFinal() : regras.getMediaAprovacaoDireta();

        boolean notaMinimaNumerica = notaNumerica.compareTo(minimaNumerica) >= 0;
        boolean notaMinimaConceito = realizouProvaFinal
                ? notaConceito.conceito().isSuperiorOuIgualA(regras.getConceitoMinimoFinal())
                : notaConceito.conceito().isSuperiorOuIgualA(regras.getConceitoAprovacaoDireta());

        boolean desempenhoMinimo = notaMinimaNumerica && notaMinimaConceito;
        CriterioConclusaoMatricula criterio = realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA;

        if (frequenciaMinima && desempenhoMinimo) {
            return ResultadoConclusaoMatricula.aprovar(criterio, notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima && !desempenhoMinimo) {
            return ResultadoConclusaoMatricula.reprovarPorDesempenhoEFalta(notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorFalta(notaDefinitiva, frequencia);
        }

        return ResultadoConclusaoMatricula.reprovarPorDesempenho(criterio, notaDefinitiva, frequencia);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\AvaliadorResultadoFinal.java
```java
package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public interface AvaliadorResultadoFinal {
    ResultadoConclusaoMatricula avaliar(
            Nota notaDefinitiva,
            Percentual frequencia,
            boolean realizouProvaFinal,
            RegrasInstitucionais regras);
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\AvaliadorResultadoNumerico.java
```java
package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;

import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class AvaliadorResultadoNumerico implements AvaliadorResultadoFinal {

    @Override
    public ResultadoConclusaoMatricula avaliar(Nota notaDefinitiva, Percentual frequencia, boolean realizouProvaFinal, RegrasInstitucionais regras) {
        if (!(notaDefinitiva instanceof NotaNumerica)) {
            throw new IllegalArgumentException("A nota deve ser numérica.");
        }

        if (frequencia == null || regras == null) {
            throw new IllegalArgumentException("Os dados da avaliação não podem ser nulos.");
        }

        BigDecimal nota = ((NotaNumerica) notaDefinitiva).valor();
        boolean frequenciaMinima = frequencia.isMaiorOuIgualA(regras.getFrequenciaMinima());
        BigDecimal minima = realizouProvaFinal ? regras.getMediaMinimaFinal() : regras.getMediaAprovacaoDireta();
        boolean notaMinima = nota.compareTo(minima) >= 0;

        CriterioConclusaoMatricula criterio = realizouProvaFinal ? CriterioConclusaoMatricula.PROVA_FINAL : CriterioConclusaoMatricula.MEDIA;

        if (frequenciaMinima && notaMinima) {
            return ResultadoConclusaoMatricula.aprovar(criterio, notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima && !notaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorDesempenhoEFalta(notaDefinitiva, frequencia);
        }

        if (!frequenciaMinima) {
            return ResultadoConclusaoMatricula.reprovarPorFalta(notaDefinitiva, frequencia);
        }

        return ResultadoConclusaoMatricula.reprovarPorDesempenho(criterio, notaDefinitiva, frequencia);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\CalculadoraMedia.java
```java
package com.ssqm.portal.model.domainservices;

import java.util.List;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;

public interface CalculadoraMedia {
    Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra);
    Nota calcularMediaUnidade(List<NotaAvaliada> notas, int unidade, RegraRecuperacao regra);
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\CalculadoraMediaCon.java
```java
package com.ssqm.portal.model.domainservices;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import com.ssqm.portal.model.valueobjects.NotaConceito;

public class CalculadoraMediaCon implements CalculadoraMedia {

    private final ConversaoConceitoNum conversao;

    public CalculadoraMediaCon(ConversaoConceitoNum conversao) {
        if (conversao == null) {
            throw new IllegalArgumentException("A conversão não pode ser nula.");
        }
        this.conversao = conversao;
    }

    @Override
    public Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        validar(notas, regra);
        return calcular(notas, regra, -1);
    }

    @Override
    public Nota calcularMediaUnidade(List<NotaAvaliada> notas, int unidade, RegraRecuperacao regra) {
        validar(notas, regra);
        if (unidade < 0) {
            throw new IllegalArgumentException("A unidade não pode ser negativa.");
        }
        return calcular(notas, regra, unidade);
    }

    private Nota calcular(List<NotaAvaliada> notas, RegraRecuperacao regra, int unidade) {
        BigDecimal soma = BigDecimal.ZERO;
        BigDecimal somaPesos = BigDecimal.ZERO;
        BigDecimal recuperacao = null;

        for (NotaAvaliada nota : notas) {
            if (!nota.isLancada() || (unidade >= 0 && !nota.pertenceAUnidade(unidade))) {
                continue;
            }

            if (nota.tipo() == TipoAvaliacao.REGULAR) {
                if (!(nota.nota() instanceof NotaConceito)) {
                    throw new IllegalArgumentException("Todas as notas devem ser conceitos.");
                }
                BigDecimal valor = conversao.paraNumerico(((NotaConceito) nota.nota()).conceito());
                soma = soma.add(valor.multiply(nota.peso()));
                somaPesos = somaPesos.add(nota.peso());
            } else if (nota.tipo() == TipoAvaliacao.RECUPERACAO && nota.nota() instanceof NotaConceito) {
                recuperacao = conversao.paraNumerico(((NotaConceito) nota.nota()).conceito());
            }
        }

        BigDecimal media = somaPesos.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : soma.divide(somaPesos, 2, RoundingMode.HALF_UP);

        if (recuperacao != null) {
            media = regra.aplicar(media, recuperacao);
        }

        return new NotaConceito(conversao.paraConceito(media));
    }

    private void validar(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        if (notas == null || regra == null) {
            throw new IllegalArgumentException("Os dados da média não podem ser nulos.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\CalculadoraMediaNum.java
```java
package com.ssqm.portal.model.domainservices;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CalculadoraMediaNum implements CalculadoraMedia {

    @Override
    public Nota calcularMediaFinal(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        validarEntrada(notas, regra);
        List<NotaAvaliada> regulares = new ArrayList<NotaAvaliada>();

        for (NotaAvaliada nota : notas) {
            if (nota.isLancada() && nota.tipo() == TipoAvaliacao.REGULAR) {
                regulares.add(nota);
            }
        }

        if (regulares.isEmpty()) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        return calcularMedia(regulares);
    }

    @Override
    public Nota calcularMediaUnidade(List<NotaAvaliada> notas,int unidade,RegraRecuperacao regra){
        validarEntrada(notas, regra);

        if (unidade < 0) {
            throw new IllegalArgumentException("A unidade não pode ser negativa.");
        }

        List<NotaAvaliada> regulares = new ArrayList<NotaAvaliada>();
        NotaAvaliada recuperacao = null;

        for (NotaAvaliada nota : notas) {
            if (!nota.pertenceAUnidade(unidade)) {
                continue;
            }

            if (!nota.isLancada()) {
                continue;
            }

            if (nota.tipo().name().equals("REGULAR")) {
                regulares.add(nota);
            } else if (nota.tipo().name().equals("RECUPERACAO")) {
                recuperacao = nota;
            }
        }

        if (regulares.isEmpty()) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        BigDecimal mediaRegular = valorNumerico(calcularMedia(regulares));

        if (recuperacao != null && recuperacao.nota() instanceof NotaNumerica) {
            BigDecimal notaRecuperacao = ((NotaNumerica) recuperacao.nota()).valor();

            mediaRegular = regra.aplicar(mediaRegular, notaRecuperacao);
        }

        return new NotaNumerica(mediaRegular);
    }

    private Nota calcularMedia(List<NotaAvaliada> notas) {
        BigDecimal somaPesos = BigDecimal.ZERO;
        BigDecimal soma = BigDecimal.ZERO;

        for (NotaAvaliada nota : notas) {
            if (!(nota.nota() instanceof NotaNumerica)) {
                throw new IllegalArgumentException("Todas as notas devem ser numéricas.");
            }

            BigDecimal valor = ((NotaNumerica) nota.nota()).valor();
            BigDecimal peso = nota.peso();

            soma = soma.add(valor.multiply(peso));
            somaPesos = somaPesos.add(peso);
        }

        if (somaPesos.compareTo(BigDecimal.ZERO) == 0) {
            return new NotaNumerica(BigDecimal.ZERO);
        }

        BigDecimal media = soma.divide(somaPesos, 2, RoundingMode.HALF_UP);
        return new NotaNumerica(media);
    }

    private BigDecimal valorNumerico(Nota nota) {
        return ((NotaNumerica) nota).valor();
    }

    private void validarEntrada(List<NotaAvaliada> notas, RegraRecuperacao regra) {
        if (notas == null) {
            throw new IllegalArgumentException("A lista de notas não pode ser nula.");
        }
        if (regra == null) {
            throw new IllegalArgumentException("A regra de recuperação não pode ser nula.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\domainservices\ConversorHoraAula.java
```java
package com.ssqm.portal.model.domainservices;

import java.time.Duration;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public class ConversorHoraAula {

    public int paraHoraAula(Duration duracao, RegrasInstitucionais regras) {
        if (duracao == null || regras == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return (int) (duracao.toMinutes() / regras.getMinutosHoraAula());
    }

    public Duration paraHoraPadrao(int quantidadeAulas, RegrasInstitucionais regras) {
        if (quantidadeAulas < 0 || regras == null) {
            throw new IllegalArgumentException("Os dados não podem ser inválidos.");
        }
        return Duration.ofMinutes((long) quantidadeAulas * regras.getMinutosHoraAula());
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\dto\AlteracaoSenhaDTO.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\dto\ContextoAcessoDTO.java
```java
package com.ssqm.portal.model.dto;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.TipoPapel;

public record ContextoAcessoDTO(String papelId, TipoPapel tipoPapel, PerfilAcesso permissao,
                                String unidadeId, String nomeUnidade, String rotuloExibicao) {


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

## Arquivo: src\main\java\com\ssqm\portal\model\dto\CredenciaisLoginDTO.java
```java
package com.ssqm.portal.model.dto;

import com.ssqm.portal.util.SecurityUtil;

public record CredenciaisLoginDTO(String identificador, char[] senha) { // O char[] é uma recomendação oficial da Oracle.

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

## Arquivo: src\main\java\com\ssqm\portal\model\entities\AproveitamentoEstudos.java
```java
package com.ssqm.portal.model.entities;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

import com.ssqm.portal.model.enums.StatusAproveitamento;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public final class AproveitamentoEstudos extends EntidadeRaiz implements Inativavel {

    private final String discenteId;
    private final String matrizId;
    private final String disciplinaAlvoId;
    private final OrigemAproveitamento origem;
    private final Duration cargaHorariaAproveitada;
    private StatusAproveitamento status;
    private Nota notaEquivalente;
    private PeriodoLetivo periodoDeferimento;
    private String parecer;
    private boolean ativo;

    public AproveitamentoEstudos(
            String id,
            String discenteId,
            String matrizId,
            String disciplinaAlvoId,
            OrigemAproveitamento origem,
            Duration carga,
            String parecer) {
        this(
                id,
                true,
                discenteId,
                matrizId,
                disciplinaAlvoId,
                origem,
                StatusAproveitamento.SOLICITADO,
                carga,
                null,
                null,
                parecer);
    }

    private AproveitamentoEstudos(
            String id,
            boolean ativo,
            String d,
            String m,
            String alvo,
            OrigemAproveitamento o,
            StatusAproveitamento s,
            Duration c,
            Nota n,
            PeriodoLetivo p,
            String parecer) {
        super(id);
        if (d == null || d.isBlank() || m == null || m.isBlank() || alvo == null || alvo.isBlank()) {
            throw new IllegalArgumentException("Identificadores obrigatórios.");
        }
        this.origem = Objects.requireNonNull(o);
        this.status = Objects.requireNonNull(s);
        this.cargaHorariaAproveitada = Objects.requireNonNull(c);
        if (c.isNegative() || c.isZero()) {
            throw new IllegalArgumentException("Carga horária inválida.");
        }
        this.discenteId = d;
        this.matrizId = m;
        this.disciplinaAlvoId = alvo;
        this.notaEquivalente = n;
        this.periodoDeferimento = p;
        this.parecer = parecer == null ? "" : parecer;
        this.ativo = ativo;
    }

    public static AproveitamentoEstudos recriar(
            String id,
            boolean ativo,
            String d,
            String m,
            String alvo,
            OrigemAproveitamento o,
            StatusAproveitamento s,
            Duration c,
            Nota n,
            PeriodoLetivo p,
            String parecer) {
        return new AproveitamentoEstudos(id, ativo, d, m, alvo, o, s, c, n, p, parecer);
    }

    public void deferir(PeriodoLetivo periodo, Nota nota, String parecer) {
        validarSolicitado();
        this.periodoDeferimento = Objects.requireNonNull(periodo);
        this.notaEquivalente = Objects.requireNonNull(nota);
        if (parecer == null || parecer.isBlank()) {
            throw new IllegalArgumentException("Parecer obrigatório.");
        }
        this.parecer = parecer.trim();
        this.status = StatusAproveitamento.DEFERIDO;
    }

    public void indeferir(String parecer) {
        validarSolicitado();
        if (parecer == null || parecer.isBlank()) {
            throw new IllegalArgumentException("Parecer obrigatório.");
        }
        this.parecer = parecer.trim();
        this.status = StatusAproveitamento.INDEFERIDO;
    }

    private void validarSolicitado() {
        if (status != StatusAproveitamento.SOLICITADO) {
            throw new IllegalStateException("Solicitação já analisada.");
        }
    }

    public Optional<Nota> getNotaEquivalente() {
        return Optional.ofNullable(notaEquivalente);
    }

    public Optional<PeriodoLetivo> getPeriodoDeferimento() {
        return Optional.ofNullable(periodoDeferimento);
    }

    public String getDiscenteId() {
        return discenteId;
    }

    public String getMatrizId() {
        return matrizId;
    }

    public String getDisciplinaAlvoId() {
        return disciplinaAlvoId;
    }

    public OrigemAproveitamento getOrigem() {
        return origem;
    }

    public StatusAproveitamento getStatus() {
        return status;
    }

    public Duration getCargaHorariaAproveitada() {
        return cargaHorariaAproveitada;
    }

    public String getParecer() {
        return parecer;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Avaliacao.java
```java
package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.UUID;

import com.ssqm.portal.model.enums.TipoAvaliacao;

public class Avaliacao extends Entidade {

    private String nome;
    private BigDecimal peso;
    private final TipoAvaliacao tipo;
    private final int unidade;

    public Avaliacao(String nome, TipoAvaliacao tipo, int unidade) {
        this(UUID.randomUUID().toString(), nome, BigDecimal.ONE, tipo, unidade, false);
    }

    Avaliacao(String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade) {
        this(UUID.randomUUID().toString(), nome, peso, tipo, unidade, false);
    }

    private Avaliacao(
            String id,
            String nome,
            BigDecimal peso,
            TipoAvaliacao tipo,
            int unidade,
            boolean restauracao) {
        super(id);
        validarNome(nome);
        validarPeso(peso);
        validarTipo(tipo);
        validarUnidade(tipo, unidade);
        this.nome = nome.trim();
        this.peso = peso;
        this.tipo = tipo;
        this.unidade = unidade;
    }

    public static Avaliacao recriar(
            String id, String nome, BigDecimal peso, TipoAvaliacao tipo, int unidade) {
        return new Avaliacao(id, nome, peso, tipo, unidade, true);
    }

    void alterarNome(String novoNome) {
        validarNome(novoNome);
        nome = novoNome.trim();
    }

    void alterarPeso(BigDecimal novoPeso) {
        validarPeso(novoPeso);
        peso = novoPeso;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public TipoAvaliacao getTipo() {
        return tipo;
    }

    public int getUnidade() {
        return unidade;
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
    }

    private static void validarPeso(BigDecimal peso) {
        if (peso == null || peso.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
    }

    private static void validarTipo(TipoAvaliacao tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo não pode ser nulo.");
        }
    }

    private static void validarUnidade(TipoAvaliacao tipo, int unidade) {
        if (tipo == TipoAvaliacao.PROVA_FINAL && unidade != 0) {
            throw new IllegalArgumentException("A prova final deve pertencer à unidade 0.");
        }
        if (tipo != TipoAvaliacao.PROVA_FINAL && unidade < 1) {
            throw new IllegalArgumentException("A avaliação deve pertencer a uma unidade maior ou igual a 1.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Campus.java
```java
package com.ssqm.portal.model.entities;

import java.util.Optional;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.valueobjects.Endereco;

public final class Campus extends UnidadeInstitucional {

    private final String campusPaiId;
    private final TipoCampus tipo;
    private Endereco endereco;

    public Campus(String codigo, String nome, TipoCampus tipo, String campusPaiId, Endereco endereco) {
        super(normalizarCodigo(codigo), nome, codigo, true);
        validarTipo(tipo);
        validarEndereco(endereco);
        String pai = normalizarPai(campusPaiId);
        validarRelacaoPai(tipo, pai);
        this.tipo = tipo;
        this.campusPaiId = pai;
        this.endereco = endereco;
    }

    private Campus(
            String id,
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco,
            boolean ativo,
            boolean restauracao) {
        super(id, nome, codigo, ativo);
        if (tipo == null || endereco == null || (campusPaiId != null && campusPaiId.isBlank())) {
            throw new IllegalArgumentException("Os dados do campus não podem ser nulos.");
        }
        this.tipo = tipo;
        this.campusPaiId = campusPaiId;
        this.endereco = endereco;
    }

    public static Campus recriar(
            String id,
            String codigo,
            String nome,
            TipoCampus tipo,
            String campusPaiId,
            Endereco endereco,
            boolean ativo) {
        if (id == null || codigo == null || nome == null || tipo == null || endereco == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do campus não podem ser nulos.");
        }
        return new Campus(id, codigo, nome, tipo, campusPaiId, endereco, ativo, true);
    }

    public Optional<String> getCampusPaiId() {
        return Optional.ofNullable(campusPaiId);
    }

    public boolean isReitoria() {
        return tipo == TipoCampus.REITORIA;
    }

    public void atualizarEndereco(Endereco novoEndereco) {
        if (novoEndereco == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
        endereco = novoEndereco;
    }

    public TipoCampus getTipo() {
        return tipo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CAMPUS;
    }

    public String getCampusId() {
        return getId();
    }

    private static void validarTipo(TipoCampus tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do campus não pode ser nulo.");
        }
    }

    private static void validarEndereco(Endereco endereco) {
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
    }

    private static String normalizarPai(String pai) {
        return pai == null || pai.trim().isEmpty() ? null : pai.trim();
    }

    private static void validarRelacaoPai(TipoCampus tipo, String pai) {
        if (tipo == TipoCampus.AVANCADO && pai == null) {
            throw new IllegalArgumentException("Campus avançado deve informar o campusPaiId.");
        }
        if (tipo != TipoCampus.AVANCADO && pai != null) {
            throw new IllegalArgumentException("Somente campus avançado pode ter campusPaiId.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\CompCurricular.java
```java
package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;

public final class CompCurricular extends Entidade {
    private final String matrizId;
    private final String disciplinaId;
    private final NaturezaDisciplina natureza;
    private final int periodoOtimo;

    public CompCurricular(String matrizId, String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        super(montarId(matrizId, disciplinaId));

        if (natureza == null) {
            throw new IllegalArgumentException("A natureza do componente curricular não pode ser null.");
        }
        if (periodoOtimo <= 0) {
            throw new IllegalArgumentException("O período ótimo deve ser positivo.");
        }
        this.matrizId = matrizId.trim();
        this.disciplinaId = disciplinaId.trim();
        this.natureza = natureza;
        this.periodoOtimo = periodoOtimo;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public NaturezaDisciplina getNatureza() {
        return natureza;
    }

    public int getPeriodoOtimo() {
        return periodoOtimo;
    }

    public String getMatrizId() {
        return matrizId;
    }

    private static String montarId(String matrizId, String disciplinaId) {
        if (disciplinaId == null || disciplinaId.isBlank()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }
        if (matrizId == null || matrizId.isBlank()) {
            throw new IllegalArgumentException("A matriz não pode ser vazia.");
        }

        return matrizId.trim() + "_" + disciplinaId.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Curso.java
```java
package com.ssqm.portal.model.entities;

import java.util.Optional;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public final class Curso extends UnidadeInstitucional {

    private final Turno turno;
    private final NivelEnsino ensino;
    private final PeriodoLetivo periodoInicial;
    private final ModalidadeCurso modalidade;
    private final String campusId;
    private String departamentoId;

    public Curso(
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId) {
        super(montarIdUnidade(campusId, "Curso", codigo), nome, codigo, true);
        if (turno == null || ensino == null || periodoInicial == null || modalidade == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do curso não podem ser nulos.");
        }
        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId não pode ser vazio.");
        }
        this.turno = turno;
        this.ensino = ensino;
        this.periodoInicial = periodoInicial;
        this.modalidade = modalidade;
        this.campusId = normalizarCodigo(campusId);
        this.departamentoId = normalizarDepartamentoId(departamentoId);
    }

    private Curso(
            String id,
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId,
            boolean ativo) {
        super(id, nome, codigo, ativo);
        if (turno == null || ensino == null || periodoInicial == null || modalidade == null || campusId == null) {
            throw new IllegalArgumentException("Os dados do curso não podem ser nulos.");
        }
        this.turno = turno;
        this.ensino = ensino;
        this.periodoInicial = periodoInicial;
        this.modalidade = modalidade;
        this.campusId = campusId.trim();
        this.departamentoId = departamentoId;
    }

    public static Curso recriar(
            String id,
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId,
            boolean ativo) {
        if (id == null
                || codigo == null
                || nome == null
                || turno == null
                || ensino == null
                || periodoInicial == null
                || modalidade == null
                || campusId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Curso(
                id,
                codigo,
                nome,
                turno,
                ensino,
                periodoInicial,
                modalidade,
                campusId,
                departamentoId,
                ativo);
    }

    public boolean isSuperior() {
        return ensino == NivelEnsino.SUPERIOR;
    }

    public Optional<String> getDepartamentoId() {
        return Optional.ofNullable(departamentoId);
    }

    public void vincularDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        this.departamentoId = departamentoId.trim();
    }

    public void desvincularDepartamento() {
        departamentoId = null;
    }

    public Turno getTurno() {
        return turno;
    }

    public NivelEnsino getEnsino() {
        return ensino;
    }

    public PeriodoLetivo getPeriodoInicial() {
        return periodoInicial;
    }

    public ModalidadeCurso getModalidade() {
        return modalidade;
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.CURSO;
    }

    public String getCampusId() {
        return campusId;
    }

    private static String normalizarDepartamentoId(String id) {
        return id == null || id.trim().isEmpty() ? null : id.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Departamento.java
```java
package com.ssqm.portal.model.entities;

import java.util.HashSet;
import java.util.Set;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;

public final class Departamento extends UnidadeInstitucional {

    private final Set<AreaConhecimento> areas;
    private final String campusId;

    public Departamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        super(montarIdUnidade(campusId, "Departamento", codigo), nome, codigo, true);
        if (campusId == null || campusId.trim().isEmpty() || areas == null) {
            throw new IllegalArgumentException("Os dados do departamento não podem ser nulos.");
        }
        this.campusId = normalizarCodigo(campusId);
        this.areas = new HashSet<>(areas);
    }

    private Departamento(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {
        super(id, nome, codigo, ativo);
        if (areas == null || campusId == null) {
            throw new IllegalArgumentException("Os dados do departamento não podem ser nulos.");
        }
        this.areas = new HashSet<>(areas);
        this.campusId = campusId.trim();
    }

    public static Departamento recriar(
            String id,
            String codigo,
            String nome,
            Set<AreaConhecimento> areas,
            String campusId,
            boolean ativo) {
        if (id == null || codigo == null || nome == null || areas == null || campusId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Departamento(id, codigo, nome, areas, campusId, ativo);
    }

    public Set<AreaConhecimento> getAreas() {
        return Set.copyOf(areas);
    }

    public void adicionarArea(AreaConhecimento area) {
        if (area == null) {
            throw new IllegalArgumentException("A área não pode ser nula.");
        }
        areas.add(area);
    }

    public void removerArea(AreaConhecimento area) {
        areas.remove(area);
    }

    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.DEPARTAMENTO;
    }

    public String getCampusId() {
        return campusId;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\DiarioAvaliacoes.java
```java
package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaAvaliada;

public class DiarioAvaliacoes extends EntidadeRaiz {

    private final List<Avaliacao> avaliacoes;
    private final TipoSistemaAvaliacao sistemaAvaliacao;

    public DiarioAvaliacoes(String id, List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao) {
        super(id);
        Objects.requireNonNull(avaliacoes, "As avaliações não podem ser nulas.");
        Objects.requireNonNull(sistemaAvaliacao, "O sistema de avaliação não pode ser nulo.");
        this.avaliacoes = new ArrayList<>(avaliacoes);
        this.sistemaAvaliacao = sistemaAvaliacao;
    }

    public static DiarioAvaliacoes recriar(String id, List<Avaliacao> avaliacoes, TipoSistemaAvaliacao sistemaAvaliacao) {
        return new DiarioAvaliacoes(id, avaliacoes, sistemaAvaliacao);
    }

    public void adicionarAvaliacaoRegular(String nome, BigDecimal peso, int unidade) {
        Avaliacao a = new Avaliacao(nome, TipoAvaliacao.REGULAR, unidade);
        if (peso != null && peso.compareTo(BigDecimal.ONE) != 0) {
            a.alterarPeso(peso);
        } else if (peso == null) {
            throw new IllegalArgumentException("O peso não pode ser nulo.");
        }
        avaliacoes.add(a);
    }

    public void removerAvaliacao(String avaliacaoId) {
        avaliacoes.removeIf(a -> a.getId().equals(avaliacaoId));
    }

    public List<Avaliacao> getAvaliacoesUnidade(int unidade) {
        List<Avaliacao> resultado = new ArrayList<>();
        for (Avaliacao a : avaliacoes) {
            if (a.getUnidade() == unidade) {
                resultado.add(a);
            }
        }
        return List.copyOf(resultado);
    }

    public List<Avaliacao> getAvaliacoes() {
        return List.copyOf(avaliacoes);
    }

    public boolean possuiAvaliacoesRegularesUnidade(int unidade) {
        for (Avaliacao a : avaliacoes) {
            if (a.getTipo() == TipoAvaliacao.REGULAR && a.getUnidade() == unidade) {
                return true;
            }
        }
        return false;
    }

    public void atualizarPesoAvaliacao(String avaliacaoId, BigDecimal novoPeso) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                a.alterarPeso(novoPeso);
                return;
            }
        }
    }

    public void atualizarNomeAvaliacao(String avaliacaoId, String novoNome) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                a.alterarNome(novoNome);
                return;
            }
        }
    }

    public List<NotaAvaliada> gerarNotasAvaliadas(Map<String, Nota> notasPorAvaliacaoId) {
        Objects.requireNonNull(notasPorAvaliacaoId, "O mapa de notas não pode ser nulo.");
        List<NotaAvaliada> resultado = new ArrayList<>();
        for (Avaliacao a : avaliacoes) {
            resultado.add(new NotaAvaliada(
                    notasPorAvaliacaoId.get(a.getId()), a.getPeso(), a.getUnidade(), a.getTipo()));
        }
        return List.copyOf(resultado);
    }

    public boolean possuiAvaliacao(String avaliacaoId) {
        for (Avaliacao a : avaliacoes) {
            if (a.getId().equals(avaliacaoId)) {
                return true;
            }
        }
        return false;
    }

    public void adicionarRecuperacao(String nome, int unidade) {
        avaliacoes.add(new Avaliacao(nome, TipoAvaliacao.RECUPERACAO, unidade));
    }

    public void adicionarAvaliacaoFinal(String nome) {
        avaliacoes.add(new Avaliacao(nome, TipoAvaliacao.PROVA_FINAL, 0));
    }

    public TipoSistemaAvaliacao getSistemaAvaliacao() {
        return sistemaAvaliacao;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Discente.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoDiscente;
import com.ssqm.portal.model.valueobjects.AproveitamentoCH;
import com.ssqm.portal.model.valueobjects.Ingresso;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.RegistroConclusao;

public final class Discente extends PapelInstitucional {

    private PeriodoLetivo periodoSaida;
    private final List<AproveitamentoCH> atividadesExtras;
    private final String matrizCurricularId;
    private SituacaoDiscente situacao;
    private final Ingresso ingresso;
    private RegistroConclusao conclusao;

    public Discente(
            String numMatricula,
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Ingresso ingresso,
            String matrizCurricularId) {
        this(
                numMatricula,
                idUsuario,
                PerfilAcesso.COMUM,
                dataInicioVinculo,
                ingresso,
                matrizCurricularId,
                null,
                new ArrayList<>(),
                SituacaoDiscente.MATRICULADO,
                null,
                false);
    }

    private Discente(
            String id,
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            Ingresso ingresso,
            String matrizCurricularId,
            PeriodoLetivo periodoSaida,
            List<AproveitamentoCH> atividadesExtras,
            SituacaoDiscente situacao,
            RegistroConclusao conclusao,
            boolean restauracao) {
        super(id, idUsuario, perfil, dataInicioVinculo);
        if (ingresso == null
                || matrizCurricularId == null
                || matrizCurricularId.trim().isEmpty()
                || atividadesExtras == null
                || situacao == null) {
            throw new IllegalArgumentException("Os dados do discente não podem ser nulos.");
        }
        this.ingresso = ingresso;
        this.matrizCurricularId = matrizCurricularId.trim();
        this.periodoSaida = periodoSaida;
        this.atividadesExtras = new ArrayList<>(atividadesExtras);
        this.situacao = situacao;
        this.conclusao = conclusao;
    }

    public static Discente recriar(
            String id,
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            PeriodoLetivo periodoSaida,
            List<AproveitamentoCH> atividadesExtras,
            SituacaoDiscente situacao,
            RegistroConclusao conclusao,
            Ingresso ingresso,
            String matrizCurricularId) {
        if (id == null
                || idUsuario == null
                || perfil == null
                || dataInicioVinculo == null
                || atividadesExtras == null
                || situacao == null
                || ingresso == null
                || matrizCurricularId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Discente(
                id,
                idUsuario,
                perfil,
                dataInicioVinculo,
                ingresso,
                matrizCurricularId,
                periodoSaida,
                atividadesExtras,
                situacao,
                conclusao,
                true);
    }

    public String getNumMatricula() {
        return getId();
    }

    public Optional<PeriodoLetivo> getPeriodoSaida() {
        return Optional.ofNullable(periodoSaida);
    }

    public Optional<RegistroConclusao> getConclusao() {
        return Optional.ofNullable(conclusao);
    }

    public List<AproveitamentoCH> getAtividadesExtras() {
        return List.copyOf(atividadesExtras);
    }

    public String getMatrizCurricularId() {
        return matrizCurricularId;
    }

    public SituacaoDiscente getSituacao() {
        return situacao;
    }

    public Ingresso getIngresso() {
        return ingresso;
    }

    public void registrarConclusao(RegistroConclusao dados, PeriodoLetivo periodo) {
        if (dados == null || periodo == null) {
            throw new IllegalArgumentException("Os dados de conclusão não podem ser nulos.");
        }
        conclusao = dados;
        periodoSaida = periodo;
        situacao = SituacaoDiscente.CONCLUIDO;
    }

    public void trancarMatricula() {
        situacao = SituacaoDiscente.TRANCADO;
    }

    public void desligar(PeriodoLetivo periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("O período não pode ser nulo.");
        }
        situacao = SituacaoDiscente.DESLIGADO;
        periodoSaida = periodo;
    }

    public void jubilar(PeriodoLetivo periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("O período não pode ser nulo.");
        }
        situacao = SituacaoDiscente.JUBILADO;
        periodoSaida = periodo;
    }

    public void reativarVinculo() {
        if (situacao != SituacaoDiscente.TRANCADO) {
            throw new IllegalArgumentException("Somente um discente trancado pode ser reativado.");
        }
        situacao = SituacaoDiscente.MATRICULADO;
    }

    public void adicionarAproveitamento(AproveitamentoCH ch) {
        if (ch == null) {
            throw new IllegalArgumentException("O aproveitamento não pode ser nulo.");
        }
        atividadesExtras.add(ch);
    }

    public void removerAproveitamento(AproveitamentoCH ch) {
        atividadesExtras.remove(ch);
    }

    @Override
    public boolean isAtivo() {
        return situacao.isVinculoAtivo();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Disciplina.java
```java
package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class Disciplina extends EntidadeRaiz implements Inativavel, Lecionavel {

    private final String nome;
    private final String departamentoId;
    private final AreaConhecimento area;
    private final int creditos;
    private final Duration cargaHoraria;
    private final String ementaResumo;
    private boolean ativo;
    private final List<Assunto> assuntos;
    private final TipoSistemaAvaliacao sistemaAvaliacao;

    public Disciplina(
            String codigo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            TipoSistemaAvaliacao sistemaAvaliacao
    ) {
        this(codigo, nome, departamentoId, area, creditos, cargaHoraria, ementaResumo, true, List.of(), sistemaAvaliacao);
    }

    private Disciplina(
            String id,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            boolean ativo,
            List<Assunto> assuntos,
            TipoSistemaAvaliacao sistemaAvaliacao
    ) {
        super(normalizarCodigo(id));
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (departamentoId == null || departamentoId.isBlank()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        Objects.requireNonNull(area, "A área de conhecimento não pode ser nula.");
        Objects.requireNonNull(cargaHoraria, "A carga horária não pode ser nula.");
        Objects.requireNonNull(ementaResumo, "A ementa resumida não pode ser nula.");
        Objects.requireNonNull(sistemaAvaliacao, "O sistema de avaliação não pode ser nulo.");
        if (creditos < 0 || cargaHoraria.isNegative() || cargaHoraria.isZero()) {
            throw new IllegalArgumentException("Créditos e carga horária devem ser válidos.");
        }

        this.nome = nome.trim();
        this.departamentoId = departamentoId.trim();
        this.area = area;
        this.creditos = creditos;
        this.cargaHoraria = cargaHoraria;
        this.ementaResumo = ementaResumo.trim();
        this.ativo = ativo;
        this.assuntos = new ArrayList<>(assuntos);
        this.sistemaAvaliacao = sistemaAvaliacao;
    }

    public static Disciplina recriar(
            String id,
            boolean ativo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            List<Assunto> assuntos,
            TipoSistemaAvaliacao sistemaAvaliacao
    ) {
        if (assuntos == null) {
            throw new IllegalArgumentException("A lista de assuntos não pode ser nula.");
        }

        List<Assunto> copia = new ArrayList<>(assuntos);
        copia.sort(Comparator.comparingInt(Assunto::ordem));

        return new Disciplina(
                id,
                nome,
                departamentoId,
                area,
                creditos,
                cargaHoraria,
                ementaResumo,
                ativo,
                copia,
                sistemaAvaliacao
        );
    }

    public void addAssunto(Assunto assunto) {
        Objects.requireNonNull(assunto, "O assunto não pode ser nulo.");
        if (assuntos.stream().anyMatch(a -> a.ordem() == assunto.ordem())) {
            throw new IllegalArgumentException("Já existe assunto com essa ordem.");
        }
        assuntos.add(assunto);
        assuntos.sort(Comparator.comparingInt(Assunto::ordem));
    }

    public void removeAssunto(int ordem) {
        boolean removido = assuntos.removeIf(a -> a.ordem() == ordem);
        if (!removido) {
            throw new IllegalArgumentException("Não existe assunto com a ordem informada.");
        }
    }

    public Duration getCargaHorariaAssuntos() {
        return assuntos.stream().map(Assunto::cargaHorariaEstimada).reduce(Duration.ZERO, Duration::plus);
    }

    private static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        String valor = codigo.trim().toUpperCase();
        if (!valor.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código deve ter de 2 a 10 caracteres alfanuméricos.");
        }
        return valor;
    }

    public String getNome() {
        return nome;
    }

    public String getDepartamentoId() {
        return departamentoId;
    }

    public AreaConhecimento getArea() {
        return area;
    }

    public int getCreditos() {
        return creditos;
    }

    public Duration getCargaHoraria() {
        return cargaHoraria;
    }

    public String getEmentaResumo() {
        return ementaResumo;
    }

    public List<Assunto> getAssuntos() {
        return List.copyOf(assuntos);
    }

    public TipoSistemaAvaliacao getSistemaAvaliacao() {
        return sistemaAvaliacao;
    }

    public String getCodigo() {
        return getId();
    }

    @Override
    public String identificador() {
        return getId();
    }

    @Override
    public AreaConhecimento areaConhecimento() {
        return area;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Docente.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public final class Docente extends Servidor {

    private final List<HabilitacaoDocente> habilitacoes;
    private String departamentoId;
    private final VinculoDocente vinculo;
    private Titulacao titulacao;

    public Docente(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId) {
        this(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                vinculo,
                titulacao,
                departamentoId,
                new ArrayList<>(),
                PerfilAcesso.COMUM,
                false);
    }

    private Docente(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId,
            List<HabilitacaoDocente> habilitacoes,
            PerfilAcesso perfil,
            boolean restauracao) {
        super(idUsuario, perfil, dataInicioVinculo, siape, situacaoFuncional);
        if (vinculo == null || titulacao == null || habilitacoes == null
                || departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados do docente e o departamento não podem ser nulos ou vazios.");
        }
        this.vinculo = vinculo;
        this.titulacao = titulacao;
        this.departamentoId = departamentoId.trim();
        this.habilitacoes = new ArrayList<>(habilitacoes);
    }

    public static Docente recriar(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            VinculoDocente vinculo,
            Titulacao titulacao,
            String departamentoId,
            List<HabilitacaoDocente> habilitacoes,
            PerfilAcesso perfil) {
        if (idUsuario == null
                || dataInicioVinculo == null
                || siape == null
                || situacaoFuncional == null
                || vinculo == null
                || titulacao == null
                || departamentoId == null || departamentoId.trim().isEmpty()
                || habilitacoes == null
                || perfil == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new Docente(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                vinculo,
                titulacao,
                departamentoId,
                habilitacoes,
                perfil,
                true);
    }

    public List<HabilitacaoDocente> getHabilitacoes() {
        return List.copyOf(habilitacoes);
    }

    public String getDepartamentoId() {
        return departamentoId;
    }

    public VinculoDocente getVinculo() {
        return vinculo;
    }

    public Titulacao getTitulacao() {
        return titulacao;
    }

    public void transferirParaDepartamento(String departamentoId) {
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamentoId não pode ser vazio.");
        }
        this.departamentoId = departamentoId.trim();
    }

    public boolean isHabilitadoPara(Lecionavel lecionavel) {
        if (lecionavel == null) {
            return false;
        }
        for (HabilitacaoDocente h : habilitacoes) {
            if (h.isAtivo() && h.aptoALecionar(lecionavel)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAptoEnsinarStrictoSensu() {
        return titulacao.isAptoStrictoSensu();
    }

    public void adicionarHabilitacao(HabilitacaoDocente habilitacao) {
        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação não pode ser nula.");
        }
        habilitacoes.add(habilitacao);
    }

    public void inativarHabilitacao(HabilitacaoDocente habilitacao) {
        if (habilitacao != null) {
            habilitacao.inativar();
        }
    }

    public void promoverTitulacao(Titulacao titulacao) {
        if (titulacao == null) {
            throw new IllegalArgumentException("A titulação não pode ser nula.");
        }
        if (!titulacao.isSuperiorOuIgual(this.titulacao)) {
            throw new IllegalArgumentException("A nova titulação não pode ser inferior à atual.");
        }
        this.titulacao = titulacao;
    }

    @Override
    public UnidadeReferencia getUnidadeRef() {
        return new UnidadeReferencia(EscopoGestao.DEPARTAMENTO, departamentoId);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Entidade.java
```java
package com.ssqm.portal.model.entities;

public abstract class Entidade {
    private final String id;

    protected Entidade(String id) {
        this.id = validarId(id);
    }

    public final String getId() {
        return id;
    }

    @Override
    public final boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (outro == null || getClass() != outro.getClass()) {
            return false;
        }
        Entidade entidade = (Entidade) outro;
        return id.equals(entidade.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    private static String validarId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O id não pode ser vazio.");
        }
        if (id.contains(";") || id.contains(":")) {
            throw new IllegalArgumentException("O id não pode conter ';' ou ':'.");
        }
        return id.trim();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\EntidadeRaiz.java
```java
package com.ssqm.portal.model.entities;

public abstract class EntidadeRaiz extends Entidade {

    protected EntidadeRaiz(String id){
        super(id);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\GrafoDisciplinas.java
```java
package com.ssqm.portal.model.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class GrafoDisciplinas extends Entidade {

    private final Set<CompCurricular> vertices;
    private final Map<CompCurricular, Set<CompCurricular>> arestasPreRequisitos;
    private final Map<CompCurricular, Set<CompCurricular>> arestasCoRequisitos;

    public GrafoDisciplinas() {
        super(java.util.UUID.randomUUID().toString());
        vertices = new HashSet<>();
        arestasPreRequisitos = new HashMap<>();
        arestasCoRequisitos = new HashMap<>();
    }

    public void addComponente(CompCurricular comp) {
        if (comp == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (!vertices.isEmpty()) {
            String matrizReferencia = vertices.iterator().next().getMatrizId();
            if (!matrizReferencia.equals(comp.getMatrizId())) {
                throw new IllegalArgumentException("O componente não pode ser de outra matriz.");
            }
        }

        if (vertices.add(comp)) {
            arestasPreRequisitos.put(comp, new HashSet<>());
            arestasCoRequisitos.put(comp, new HashSet<>());
        }
    }

    public void removeComponente(CompCurricular comp) {
        if (comp == null || !vertices.contains(comp)) {
            throw new IllegalArgumentException("O componente deve pertencer ao grafo.");
        }
        for (Set<CompCurricular> requisitos : arestasPreRequisitos.values()) {
            requisitos.remove(comp);
        }
        for (Set<CompCurricular> requisitos : arestasCoRequisitos.values()) {
            requisitos.remove(comp);
        }
        arestasPreRequisitos.remove(comp);
        arestasCoRequisitos.remove(comp);
        vertices.remove(comp);
    }

    public void addCoRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (pai.equals(requisito)) {
            throw new IllegalArgumentException("Um componente não pode ser co-requisito de si mesmo.");
        }

        if (arestasPreRequisitos.get(pai).contains(requisito) || arestasPreRequisitos.get(requisito).contains(pai)) {
            throw new IllegalArgumentException("Não se pode cadastrar co-requisito uma disciplina que já é pré-requisito");
        }

        arestasCoRequisitos.get(pai).add(requisito);
        arestasCoRequisitos.get(requisito).add(pai);
    }

    public void removeCoRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (!arestasCoRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("O co-requisito informado não está cadastrado.");
        }
        arestasCoRequisitos.get(pai).remove(requisito);
        arestasCoRequisitos.get(requisito).remove(pai);
    }

    public void addPreRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (pai.equals(requisito)) {
            throw new IllegalArgumentException("Um componente não pode ser pré-requisito de si mesmo.");
        }

        // Adicôes anti ciclo indireto
        if (arestasCoRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("Não se pode cadastrar pré-requisito uma disciplina que já é co-requisito");
        }

        if (buscarCaminhoPreRequisito(requisito, pai).isPresent()) {
            throw new IllegalArgumentException("Adicionar esse pré-requisito formaria um ciclo de dependências.");
        }
        // Acaba aqui

        arestasPreRequisitos.get(pai).add(requisito);
    }

    public void removePreRequisito(CompCurricular pai, CompCurricular requisito) {
        validarPertencimento(pai, requisito);
        if (!arestasPreRequisitos.get(pai).contains(requisito)) {
            throw new IllegalArgumentException("O pré-requisito informado não está cadastrado.");
        }
        arestasPreRequisitos.get(pai).remove(requisito);
    }

    public Set<CompCurricular> getVertices() {
        return Collections.unmodifiableSet(vertices);
    }

    public List<CompCurricular> getPreRequisitos(CompCurricular componente) {
        validarComponente(componente);
        return List.copyOf(arestasPreRequisitos.get(componente));
    }

    public List<CompCurricular> getCoRequisitos(CompCurricular componente) {
        validarComponente(componente);
        return List.copyOf(arestasCoRequisitos.get(componente));
    }

    public Optional<List<CompCurricular>> buscarCaminhoPreRequisito(CompCurricular origem, CompCurricular destino) {
        validarPertencimento(origem, destino);
        Set<CompCurricular> visitados = new HashSet<>();
        List<CompCurricular> caminho = new ArrayList<>();

        if (dfs(origem, destino, visitados, caminho)) {
            return Optional.of(Collections.unmodifiableList(caminho));
        }

        return Optional.empty();
    }

    private boolean dfs(CompCurricular atual, CompCurricular destino,
            Set<CompCurricular> visitados, List<CompCurricular> caminho) {
        visitados.add(atual);
        caminho.add(atual);
        if (atual.equals(destino)) {
            return true;
        }
        for (CompCurricular proximo : arestasPreRequisitos.get(atual)) {
            if (!visitados.contains(proximo) && dfs(proximo, destino, visitados, caminho)) {
                return true;
            }
        }
        caminho.removeLast();
        return false;
    }

    public void validarPertencimento(CompCurricular comp1, CompCurricular comp2) {
        if (comp1 == null || comp2 == null
                || !vertices.contains(comp1) || !vertices.contains(comp2)) {
            throw new IllegalArgumentException("Os dois componentes devem pertencer ao mesmo grafo.");
        }
    }

    private void validarComponente(CompCurricular componente) {
        if (componente == null || !vertices.contains(componente)) {
            throw new IllegalArgumentException("O componente deve pertencer ao grafo.");
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\HabilitacaoArea.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Objects;

import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.util.TimeUtils;

public final class HabilitacaoArea extends HabilitacaoDocente {

    private final AreaConhecimento area;

    public HabilitacaoArea(
            String docenteId,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            AreaConhecimento area) {
        super(
                montarId(docenteId, area),
                dataAprovacao,
                numeroPortaria,
                nivelPreferencia,
                true,
                TimeUtils.hoje(),
                null);
        this.area = Objects.requireNonNull(area, "A área não pode ser nula.");
    }

    private HabilitacaoArea(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            AreaConhecimento area) {

        super(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao
        );

        this.area = Objects.requireNonNull(
            area,
            "A área não pode ser nula."
        );
    }

    private static String montarId(String docenteId, AreaConhecimento area) {
        if (docenteId == null || docenteId.trim().isEmpty() || area == null) {
            throw new IllegalArgumentException("Os dados da habilitação não podem ser nulos.");
        }
        return docenteId.trim() + "_HabilitacaoArea_" + area.codigoCapes();
    }

    public static HabilitacaoArea recriar(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String docenteId,
            AreaConhecimento area) {

        if (id == null || dataAprovacao == null || numeroPortaria == null || docenteId == null || area == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }

        return new HabilitacaoArea(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao,
            area
        );
    }

    public AreaConhecimento getArea() {
        return area;
    }

    @Override
    public boolean aptoALecionar(Lecionavel alvo) {
        return isAtivo() && alvo != null && area.equals(alvo.areaConhecimento());
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\HabilitacaoDisciplina.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;

import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.util.TimeUtils;

public final class HabilitacaoDisciplina extends HabilitacaoDocente {

    private final String disciplinaId;

    public HabilitacaoDisciplina(
            String docenteId,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            String disciplinaId) {
        super(
                montarId(docenteId, disciplinaId),
                dataAprovacao,
                numeroPortaria,
                nivelPreferencia,
                true,
                TimeUtils.hoje(),
                null);
        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }
        this.disciplinaId = disciplinaId.trim();
    }
    
    private HabilitacaoDisciplina(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String disciplinaId) {

        super(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao
        );

        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O disciplinaId não pode ser vazio.");
        }

        this.disciplinaId = disciplinaId.trim();
    }

    private static String montarId(String docenteId, String disciplinaId) {
        if (docenteId == null || docenteId.trim().isEmpty() || disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados da habilitação não podem ser nulos.");
        }
        return docenteId.trim() + "_HabilitacaoDisciplina_" + disciplinaId.trim();
    }

    public static HabilitacaoDisciplina recriar(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao,
            String docenteId,
            String disciplinaId) {

        if (id == null || dataAprovacao == null || numeroPortaria == null || docenteId == null || disciplinaId == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }

        return new HabilitacaoDisciplina(
            id,
            dataAprovacao,
            numeroPortaria,
            nivelPreferencia,
            ativo,
            dataAtivacao,
            dataInativacao,
            disciplinaId
        );
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    @Override
    public boolean aptoALecionar(Lecionavel alvo) {
        return isAtivo() && alvo != null && disciplinaId.equals(alvo.identificador());
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\HabilitacaoDocente.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Objects;

import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.util.TimeUtils;

public abstract class HabilitacaoDocente extends Entidade implements Inativavel {

    private final LocalDate dataAprovacao;
    private final String numeroPortaria;
    private int nivelPreferencia;
    private boolean ativo;
    private LocalDate dataAtivacao;
    private LocalDate dataInativacao;

    protected HabilitacaoDocente(
            String id,
            LocalDate dataAprovacao,
            String numeroPortaria,
            int nivelPreferencia,
            boolean ativo,
            LocalDate dataAtivacao,
            LocalDate dataInativacao) {
        super(id);
        this.dataAprovacao = Objects.requireNonNull(dataAprovacao, "A data de aprovação não pode ser nula.");
        this.numeroPortaria = Objects.requireNonNull(numeroPortaria, "O número da portaria não pode ser nulo.");
        if (nivelPreferencia < 0) {
            throw new IllegalArgumentException("O nível de preferência não pode ser negativo.");
        }
        this.nivelPreferencia = nivelPreferencia;
        this.ativo = ativo;
        this.dataAtivacao = dataAtivacao;
        this.dataInativacao = dataInativacao;
    }

    public abstract boolean aptoALecionar(Lecionavel alvo);

    public LocalDate getDataAprovacao() {
        return dataAprovacao;
    }

    public String getNumeroPortaria() {
        return numeroPortaria;
    }

    public int getNivelPreferencia() {
        return nivelPreferencia;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    public LocalDate getDataAtivacao() {
        return dataAtivacao;
    }

    public LocalDate getDataInativacao() {
        return dataInativacao;
    }

    public void atualizarPreferencia(int preferencia) {
        if (preferencia < 0) {
            throw new IllegalArgumentException("A preferência não pode ser negativa.");
        }
        nivelPreferencia = preferencia;
    }

    @Override
    public void ativar() {
        ativo = true;
        dataAtivacao = TimeUtils.hoje();
        dataInativacao = null;
    }

    @Override
    public void inativar() {
        ativo = false;
        dataInativacao = TimeUtils.hoje();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\MandatoGestao.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public class MandatoGestao extends EntidadeRaiz {

    private final String servidorId;
    private final FuncaoGestao funcao;
    private final UnidadeReferencia unidade;
    private final String portariaNomeacao;
    private final LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalDate dataEncerramento;

    public MandatoGestao(
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {
        this(
                UUID.randomUUID().toString(),
                servidorId,
                unidade,
                funcao,
                portariaNomeacao,
                dataInicio,
                dataFim,
                dataEncerramento,
                false);
    }

    private MandatoGestao(
            String id,
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento,
            boolean restauracao) {
        super(id);
        if (servidorId == null
                || unidade == null
                || funcao == null
                || portariaNomeacao == null
                || dataInicio == null
                || dataFim == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do mandato não podem ser nulos.");
        }
        this.servidorId = servidorId.trim();
        this.unidade = unidade;
        this.funcao = funcao;
        this.portariaNomeacao = portariaNomeacao.trim();
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        validarDatas(dataInicio, dataFim, dataEncerramento);
        this.dataEncerramento = dataEncerramento;
    }

    public static MandatoGestao recriar(
            String id,
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {
        if (id == null
                || servidorId == null
                || unidade == null
                || funcao == null
                || portariaNomeacao == null
                || dataInicio == null
                || dataFim == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new MandatoGestao(
                id,
                servidorId,
                unidade,
                funcao,
                portariaNomeacao,
                dataInicio,
                dataFim,
                dataEncerramento,
                true);
    }

    public boolean isVigente(LocalDate dataConsulta) {
        if (dataConsulta == null) {
            throw new IllegalArgumentException("A data de consulta não pode ser nula.");
        }
        return !dataConsulta.isBefore(dataInicio) && !dataConsulta.isAfter(dataFim) && dataEncerramento == null;
    }

    public Optional<LocalDate> getDataEncerramento() {
        return Optional.ofNullable(dataEncerramento);
    }

    public String getServidorId() {
        return servidorId;
    }

    public FuncaoGestao getFuncao() {
        return funcao;
    }

    public UnidadeReferencia getUnidade() {
        return unidade;
    }

    public String getPortariaNomeacao() {
        return portariaNomeacao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void prorrogar(LocalDate novaDataFim) {
        if (novaDataFim == null || novaDataFim.isBefore(dataFim)) {
            throw new IllegalArgumentException("A nova data fim deve ser posterior à atual.");
        }
        dataFim = novaDataFim;
    }

    public void encerrar(LocalDate dataEncerramento) {
        if (dataEncerramento == null || dataEncerramento.isBefore(dataInicio) || dataEncerramento.isAfter(dataFim)) {
            throw new IllegalArgumentException("A data de encerramento deve estar no período do mandato.");
        }
        this.dataEncerramento = dataEncerramento;
    }

    private static void validarDatas(LocalDate inicio, LocalDate fim, LocalDate encerramento) {
        if (fim.isBefore(inicio)) {
            throw new IllegalArgumentException("A data fim não pode ser anterior à inicial.");
        }
        if (encerramento != null && (encerramento.isBefore(inicio) || encerramento.isAfter(fim))) {
            throw new IllegalArgumentException("A data de encerramento deve estar no período do mandato.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\MatriculaTurma.java
```java
package com.ssqm.portal.model.entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class MatriculaTurma extends EntidadeRaiz {

    private SituacaoMatriculaTurma situacao;
    private ResultadoConclusaoMatricula resultado;
    private final String discenteId;
    private final String turmaId;
    private String subTurmaId;
    private final TipoSistemaAvaliacao tipoSistemaAvaliacao;
    private final Map<String, Nota> notas;

    public MatriculaTurma(String discenteId, String turmaId, TipoSistemaAvaliacao tipoSistemaAvaliacao) {
        this(
                UUID.randomUUID().toString(),
                SituacaoMatriculaTurma.RESERVADA,
                null,
                discenteId,
                turmaId,
                null,
                tipoSistemaAvaliacao,
                new HashMap<>(),
                false);
    }

    private MatriculaTurma(
            String id,
            SituacaoMatriculaTurma situacao,
            ResultadoConclusaoMatricula resultado,
            String discenteId,
            String turmaId,
            String subTurmaId,
            TipoSistemaAvaliacao tipoSistemaAvaliacao,
            Map<String, Nota> notas,
            boolean restauracao) {
        super(id);
        if (situacao == null || discenteId == null || turmaId == null || tipoSistemaAvaliacao == null || notas == null) {
            throw new IllegalArgumentException("Os dados da matrícula não podem ser nulos.");
        }
        this.situacao = situacao;
        this.resultado = resultado;
        this.discenteId = discenteId.trim();
        this.turmaId = turmaId.trim();
        this.subTurmaId = subTurmaId == null || subTurmaId.trim().isEmpty() ? null : subTurmaId.trim();
        this.tipoSistemaAvaliacao = tipoSistemaAvaliacao;
        this.notas = new HashMap<>(notas);
    }

    public static MatriculaTurma recriar(
            String id,
            SituacaoMatriculaTurma situacao,
            Map<String, Nota> notas,
            ResultadoConclusaoMatricula resultado,
            String discenteId,
            String turmaId,
            String subTurmaId,
            TipoSistemaAvaliacao tipoSistemaAvaliacao) {
        return new MatriculaTurma(id, situacao, resultado, discenteId, turmaId, subTurmaId, tipoSistemaAvaliacao, notas, true);
    }

    public SituacaoMatriculaTurma getSituacao() {
        return situacao;
    }

    public Map<String, Nota> getNotas() {
        return Map.copyOf(notas);
    }

    public Optional<ResultadoConclusaoMatricula> getResultado() {
        return Optional.ofNullable(resultado);
    }

    public Optional<String> getSubTurmaId() {
        return Optional.ofNullable(subTurmaId);
    }

    public String getDiscenteId() {
        return discenteId;
    }

    public String getTurmaId() {
        return turmaId;
    }

    public TipoSistemaAvaliacao getTipoSistemaAvaliacao() {
        return tipoSistemaAvaliacao;
    }

    public void alterarSubTurma(String novaSubTurmaId) {
        subTurmaId = novaSubTurmaId == null || novaSubTurmaId.trim().isEmpty() ? null : novaSubTurmaId.trim();
    }

    public void adicionarNota(String avaliacaoId, Nota nota) {
        if (avaliacaoId == null || nota == null) {
            throw new IllegalArgumentException("A avaliação e a nota não podem ser nulas.");
        }
        if (!tipoSistemaAvaliacao.compativelCom(nota)) {
            throw new IllegalArgumentException("A nota não é compatível com o sistema de avaliação.");
        }
        notas.put(avaliacaoId, nota);
    }

    public void removerNota(String avaliacaoId) {
        notas.remove(avaliacaoId);
    }

    public void confirmarMatricula() {
        situacao = SituacaoMatriculaTurma.EM_CURSO;
    }

    public void trancar() {
        situacao = SituacaoMatriculaTurma.TRANCADA;
    }

    public void cancelar() {
        situacao = SituacaoMatriculaTurma.CANCELADA;
    }

    public void dispensar() {
        situacao = SituacaoMatriculaTurma.DISPENSADA;
    }

    public void concluirMatricula(ResultadoConclusaoMatricula resultado) {
        if (resultado == null) {
            throw new IllegalArgumentException("O resultado não pode ser nulo.");
        }
        this.resultado = resultado;
        situacao = SituacaoMatriculaTurma.CONCLUIDA;
    }

    public boolean ocupaVaga() {
        return situacao.isOcupaVaga();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\MatrizCurricular.java
```java
package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatrizCurricular extends EntidadeRaiz implements Inativavel{
    private final GrafoDisciplinas grafo;
    private final String cursoId;
    private final PeriodoLetivo vigenciaInicial;
    private final boolean exigeTCC;
    private final RegimeEnsino regime;
    private final Periodicidade periodicidade;
    private final CargaHoraria exigenciaCH;
    private final PrazoIntegralizacao prazoMaximo;
    private final Period duracaoPadrao;
    private boolean ativo;

    public MatrizCurricular(String id, String cursoId, PeriodoLetivo vigenciaInicial,
                            GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime,
                            Periodicidade periodicidade, CargaHoraria exigenciaCH,
                            PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo) {
        super(id);

        if (grafo == null) {
            throw new IllegalArgumentException("O grafo da matriz não pode ser null");
        }

        for (CompCurricular compCurricular: grafo.getVertices()) {
            if (!getId().equals(compCurricular.getMatrizId())) {
                throw new IllegalArgumentException("O componente: " + compCurricular.getDisciplinaId() + " pertence a outra matriz.");
            }
        }

        this.cursoId = cursoId;
        this.vigenciaInicial = vigenciaInicial;
        this.grafo = grafo;
        this.exigeTCC = exigeTCC;
        this.regime = regime;
        this.periodicidade = periodicidade;
        this.exigenciaCH = exigenciaCH;
        this.prazoMaximo = prazoMaximo;
        this.duracaoPadrao = duracaoPadrao;
        this.ativo = ativo;
    }

    public static MatrizCurricular recriar(String id, String cursoId, PeriodoLetivo vigenciaInicial,
                                           GrafoDisciplinas grafo, boolean exigeTCC, RegimeEnsino regime,
                                           Periodicidade periodicidade, CargaHoraria exigenciaCH,
                                           PrazoIntegralizacao prazoMaximo, Period duracaoPadrao, boolean ativo) {

        return new MatrizCurricular(id, cursoId, vigenciaInicial, grafo,
                exigeTCC, regime, periodicidade, exigenciaCH, prazoMaximo, duracaoPadrao, ativo);
    }

    public String getCursoId() {
        return cursoId;
    }

    public CargaHoraria getExigenciaCH() {
        return exigenciaCH;
    }

    public List<CompCurricular> getDisciplinasObrigatorias() {
        List<CompCurricular> disciplinas = new ArrayList<>();
        
        for (CompCurricular componente : grafo.getVertices()) {
            if (componente.getNatureza() == NaturezaDisciplina.OBRIGATORIA) {
                disciplinas.add(componente);
            }
    }
        return List.copyOf(disciplinas);
    }

    public List<CompCurricular> getPreRequisitos(CompCurricular disciplina) {
        return new ArrayList<>(grafo.getPreRequisitos(disciplina));
    }

    public void addComponente(String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        CompCurricular novo = new CompCurricular(getId(), disciplinaId, natureza, periodoOtimo);

        if (grafo.getVertices().contains(novo)) {
            throw new IllegalArgumentException("O grafo já contém essa disciplina!");
        }

        grafo.addComponente(novo);
    }
    
    public void removeComponente(CompCurricular componente){
        grafo.removeComponente(componente);
    }

    public void addCoRequisito(CompCurricular pai, CompCurricular requisito){
    grafo.addCoRequisito(pai, requisito);
    }
    public void removeCoRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.removeCoRequisito(pai, requisito);
    }

    public void addPreRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.addPreRequisito(pai, requisito);
    }
    public void removePreRequisito(CompCurricular pai, CompCurricular requisito){
        grafo.removePreRequisito(pai, requisito);
    }

    public PeriodoLetivo getVigenciaInicial() {
        return vigenciaInicial;
    }

    public GrafoDisciplinas getGrafo() {
        return grafo;
    }

    public boolean isExigeTCC() {
        return exigeTCC;
    }

    public RegimeEnsino getRegime() {
        return regime;
    }

    public Periodicidade getPeriodicidade() {
        return periodicidade;
    }

    public PrazoIntegralizacao getPrazoMaximo() {
        return prazoMaximo;
    }

    public Period getDuracaoPadrao() {
        return duracaoPadrao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Optional<CompCurricular> buscarComponente(String disciplinaId){
        for(CompCurricular comp : grafo.getVertices()){
            if(comp.getDisciplinaId().equals(disciplinaId)) return Optional.of(comp);
        }
        return Optional.empty();
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }

}

```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\PapelInstitucional.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.interfaces.StatusAtividade;
import com.ssqm.portal.util.TimeUtils;

public sealed class PapelInstitucional extends EntidadeRaiz implements StatusAtividade permits Discente, Servidor {

    private final String idUsuario;
    private PerfilAcesso perfil;
    private final LocalDateTime dataInicioVinculo;

    protected PapelInstitucional(String id, String idUsuario, PerfilAcesso perfil, LocalDateTime dataInicioVinculo) {
        super(id);
        this.idUsuario = validarTexto(idUsuario, "idUsuario");
        this.perfil = Objects.requireNonNull(perfil, "O perfil de acesso não pode ser nulo.");
        this.dataInicioVinculo = Objects.requireNonNull(dataInicioVinculo, "A data de início do vínculo não pode ser nula.");
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public LocalDateTime getDataInicioVinculo() {
        return dataInicioVinculo;
    }

    public void alterarPerfilAcesso(PerfilAcesso novoPerfil) {
        perfil = Objects.requireNonNull(novoPerfil, "O perfil não pode ser nulo.");
    }

    public PerfilAcesso getPerfilAcesso() {
        return perfil;
    }

    @Override
    public boolean isAtivo() {
        return !dataInicioVinculo.isAfter(TimeUtils.agora());
    }

    private static String validarTexto(String valor, String nome) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O " + nome + " não pode ser vazio.");
        }
        return valor.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\RegistroAula.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import com.ssqm.portal.model.enums.DiaSemana;
import com.ssqm.portal.model.enums.TipoPresenca;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;

public class RegistroAula extends EntidadeRaiz {

    private final String turmaId;
    private LocalDate data;
    private BlocoHorario blocoHorario;
    private String conteudo;
    private final Map<String, RegistroPresenca> presencas;

    public RegistroAula(String turmaId, LocalDate data, BlocoHorario blocoHorario, String conteudo) {
        super(UUID.randomUUID().toString());
        validarObrigatorios(turmaId, data, blocoHorario, conteudo);
        this.turmaId = turmaId.trim();
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
        this.presencas = new HashMap<>();
    }

    private RegistroAula(
            String id,
            Map<String, RegistroPresenca> presencas,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {
        super(id);
        Objects.requireNonNull(presencas);
        Objects.requireNonNull(turmaId);
        Objects.requireNonNull(data);
        Objects.requireNonNull(blocoHorario);
        Objects.requireNonNull(conteudo);
        this.presencas = new HashMap<>(presencas);
        this.turmaId = turmaId;
        this.data = data;
        this.blocoHorario = blocoHorario;
        this.conteudo = conteudo;
    }

    public static RegistroAula recriar(
            String id,
            Map<String, RegistroPresenca> presencas,
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {
        return new RegistroAula(id, presencas, turmaId, data, blocoHorario, conteudo);
    }

    public int getQtePresencas(String matriculaTurmaId) {
        return Math.max(0, getQuantidadeAulas() - getQteFaltasComputaveis(matriculaTurmaId));
    }

    public int getQteFaltasTotais(String matriculaTurmaId) {
        RegistroPresenca r = presencas.get(matriculaTurmaId);
        return r == null ? 0 : r.getQuantidadeFaltas();
    }

    public int getQteFaltasJustificadas(String matriculaTurmaId) {
        RegistroPresenca r = presencas.get(matriculaTurmaId);
        return r != null && r.getTipo() == TipoPresenca.FALTA_JUSTIFICADA ? r.getQuantidadeFaltas() : 0;
    }

    public int getQteFaltasComputaveis(String matriculaTurmaId) {
        return getQteFaltasTotais(matriculaTurmaId) - getQteFaltasJustificadas(matriculaTurmaId);
    }

    public int getQuantidadeAulas() {
        return blocoHorario.getQteAulas();
    }

    public void alterarBloco(BlocoHorario novoBloco) {
        Objects.requireNonNull(novoBloco);
        if (novoBloco.getQteAulas() < getMaiorQuantidadeDeFaltas()) {
            throw new IllegalArgumentException("O novo bloco não pode ter menos aulas que as faltas já registradas.");
        }
        blocoHorario = novoBloco;
    }

    public void alterarData(LocalDate novaData) {
        data = Objects.requireNonNull(novaData);
    }

    public void alterarConteudo(String novoConteudo) {
        conteudo = Objects.requireNonNull(novoConteudo);
    }

    public void registrarPresenca(String matriculaTurmaId, RegistroPresenca registro) {
        if (matriculaTurmaId == null || registro == null) {
            throw new IllegalArgumentException("Os dados da presença não podem ser nulos.");
        }
        presencas.put(matriculaTurmaId, registro);
    }

    public void adicionarChamada(Map<String, RegistroPresenca> chamada) {
        Objects.requireNonNull(chamada);
        presencas.putAll(chamada);
    }

    public void removerPresenca(String matriculaTurmaId) {
        presencas.remove(matriculaTurmaId);
    }

    public BlocoHorario getBlocoHorario() {
        return blocoHorario;
    }

    public HorarioAula getHorarioAula() {
        return new HorarioAula(blocoHorario, DiaSemana.converterDoIngles(data.getDayOfWeek()));
    }

    public Optional<RegistroPresenca> getRegistroPresenca(String matriculaTurmaId) {
        return Optional.ofNullable(presencas.get(matriculaTurmaId));
    }

    public Map<String, RegistroPresenca> getPresencas() {
        return Map.copyOf(presencas);
    }

    public String getTurmaId() {
        return turmaId;
    }

    public LocalDate getData() {
        return data;
    }

    public String getConteudo() {
        return conteudo;
    }

    private static void validarObrigatorios(
            String turmaId, LocalDate data, BlocoHorario blocoHorario, String conteudo) {
        if (turmaId == null
                || turmaId.trim().isEmpty()
                || data == null
                || blocoHorario == null
                || conteudo == null) {
            throw new IllegalArgumentException("Os dados obrigatórios não podem ser nulos.");
        }
    }

    private int getMaiorQuantidadeDeFaltas() {
        int maior = 0;
        for (RegistroPresenca r : presencas.values()) {
            if (r.getQuantidadeFaltas() > maior) {
                maior = r.getQuantidadeFaltas();
            }
        }
        return maior;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\RegraEquivalencia.java
```java
package com.ssqm.portal.model.entities;

import java.util.Objects;
import java.util.Set;

import com.ssqm.portal.model.interfaces.Inativavel;

public final class RegraEquivalencia extends EntidadeRaiz implements Inativavel {

    private String disciplinaAlvoId;
    private Set<String> conjuntoEquivalenteIds;
    private boolean bidirecional;
    private boolean ativo;

    public RegraEquivalencia(String id, String alvo, Set<String> equivalentes, boolean bidirecional) {
        this(id, alvo, equivalentes, bidirecional, true);
    }

    private RegraEquivalencia(String id, String alvo, Set<String> eq, boolean bi, boolean ativo) {
        super(id);
        validar(alvo, eq, bi);
        this.disciplinaAlvoId = alvo;
        this.conjuntoEquivalenteIds = Set.copyOf(eq);
        this.bidirecional = bi;
        this.ativo = ativo;
    }

    public static RegraEquivalencia recriar(String id, boolean ativo, String alvo, Set<String> eq, boolean bi) {
        return new RegraEquivalencia(id, alvo, eq, bi, ativo);
    }

    public boolean isSatisfeitaPor(Set<String> ids) {
        Objects.requireNonNull(ids);
        if (ids.contains(disciplinaAlvoId)) {
            return true;
        }
        for (String id : conjuntoEquivalenteIds) {
            if (ids.contains(id)) {
                return true;
            }
        }
        return false;
    }

    public void redefinir(String alvo, Set<String> eq, boolean bi) {
        validar(alvo, eq, bi);
        disciplinaAlvoId = alvo;
        conjuntoEquivalenteIds = Set.copyOf(eq);
        bidirecional = bi;
    }

    private void validar(String alvo, Set<String> eq, boolean bi) {
        if (alvo == null || alvo.isBlank() || eq == null || eq.isEmpty() || eq.contains(alvo)) {
            throw new IllegalArgumentException("Regra de equivalência inválida.");
        }
        for (String id : eq) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Identificador inválido.");
            }
        }
    }

    public String getDisciplinaAlvoId() {
        return disciplinaAlvoId;
    }

    public Set<String> getConjuntoEquivalenteIds() {
        return conjuntoEquivalenteIds;
    }

    public boolean isBidirecional() {
        return bidirecional;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\RegrasInstitucionais.java
```java
package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.Set;

import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.ConversaoConceitoNum;
import com.ssqm.portal.model.valueobjects.Percentual;

public final class RegrasInstitucionais extends EntidadeRaiz {

    private final Percentual frequenciaMinima;
    private final BigDecimal notaMaxEscala;
    private final BigDecimal mediaAprovacaoDireta;
    private final Conceito conceitoAprovacaoDireta;
    private final BigDecimal mediaAprovacaoFinal;
    private final Conceito conceitoAprovacaoFinal;
    private final BigDecimal mediaMinimaFinal;
    private final Conceito conceitoMinimoFinal;
    private final int minutosHoraAula;
    private final int quantidadeUnidades;
    private final Set<BlocoHorario> blocosHorario;
    private final boolean permiteProvaFinalConceito;
    private final ConversaoConceitoNum conversaoNota;
    private static RegrasInstitucionais instancia;

    private RegrasInstitucionais(
            String id,
            Percentual frequenciaMinima,
            BigDecimal notaMaxEscala,
            BigDecimal mediaAprovacaoDireta,
            Conceito conceitoAprovacaoDireta,
            BigDecimal mediaAprovacaoFinal,
            Conceito conceitoAprovacaoFinal,
            BigDecimal mediaMinimaFinal,
            Conceito conceitoMinimoFinal,
            int minutosHoraAula,
            int quantidadeUnidades,
            Set<BlocoHorario> blocosHorario,
            boolean permiteProvaFinalConceito,
            ConversaoConceitoNum conversaoNota,
            boolean restauracao) {
        super(id);
        if (frequenciaMinima == null
                || notaMaxEscala == null
                || mediaAprovacaoDireta == null
                || conceitoAprovacaoDireta == null
                || mediaAprovacaoFinal == null
                || conceitoAprovacaoFinal == null
                || mediaMinimaFinal == null
                || conceitoMinimoFinal == null
                || blocosHorario == null
                || conversaoNota == null) {
            throw new IllegalArgumentException("As regras não podem conter dados obrigatórios nulos.");
        }
        this.frequenciaMinima = frequenciaMinima;
        this.notaMaxEscala = notaMaxEscala;
        this.mediaAprovacaoDireta = mediaAprovacaoDireta;
        this.conceitoAprovacaoDireta = conceitoAprovacaoDireta;
        this.mediaAprovacaoFinal = mediaAprovacaoFinal;
        this.conceitoAprovacaoFinal = conceitoAprovacaoFinal;
        this.mediaMinimaFinal = mediaMinimaFinal;
        this.conceitoMinimoFinal = conceitoMinimoFinal;
        this.minutosHoraAula = minutosHoraAula;
        this.quantidadeUnidades = quantidadeUnidades;
        this.blocosHorario = Set.copyOf(blocosHorario);
        this.permiteProvaFinalConceito = permiteProvaFinalConceito;
        this.conversaoNota = conversaoNota;
    }

    public static RegrasInstitucionais recriar(
            String id,
            Percentual frequenciaMinima,
            BigDecimal notaMaxEscala,
            BigDecimal mediaAprovacaoDireta,
            Conceito conceitoAprovacaoDireta,
            BigDecimal mediaAprovacaoFinal,
            Conceito conceitoAprovacaoFinal,
            BigDecimal mediaMinimaFinal,
            Conceito conceitoMinimoFinal,
            int minutosHoraAula,
            int quantidadeUnidades,
            Set<BlocoHorario> blocosHorario,
            boolean permiteProvaFinalConceito,
            ConversaoConceitoNum conversaoNota) {
        if (id == null
                || frequenciaMinima == null
                || notaMaxEscala == null
                || mediaAprovacaoDireta == null
                || conceitoAprovacaoDireta == null
                || mediaAprovacaoFinal == null
                || conceitoAprovacaoFinal == null
                || mediaMinimaFinal == null
                || conceitoMinimoFinal == null
                || blocosHorario == null
                || conversaoNota == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        instancia = new RegrasInstitucionais(
                id,
                frequenciaMinima,
                notaMaxEscala,
                mediaAprovacaoDireta,
                conceitoAprovacaoDireta,
                mediaAprovacaoFinal,
                conceitoAprovacaoFinal,
                mediaMinimaFinal,
                conceitoMinimoFinal,
                minutosHoraAula,
                quantidadeUnidades,
                blocosHorario,
                permiteProvaFinalConceito,
                conversaoNota,
                true);
        return instancia;
    }

    public static RegrasInstitucionais getInstance() {
        if (instancia == null) {
            throw new IllegalStateException("As regras institucionais ainda não foram recriadas.");
        }
        return instancia;
    }

    public BlocoHorario getBloco(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        for (BlocoHorario b : blocosHorario) {
            if (codigo.equals(b.getCodigo())) {
                return b;
            }
        }
        throw new IllegalArgumentException("Bloco horário não encontrado: " + codigo);
    }

    public Percentual getFrequenciaMinima() {
        return frequenciaMinima;
    }

    public BigDecimal getNotaMaxEscala() {
        return notaMaxEscala;
    }

    public BigDecimal getMediaAprovacaoDireta() {
        return mediaAprovacaoDireta;
    }

    public Conceito getConceitoAprovacaoDireta() {
        return conceitoAprovacaoDireta;
    }

    public BigDecimal getMediaAprovacaoFinal() {
        return mediaAprovacaoFinal;
    }

    public Conceito getConceitoAprovacaoFinal() {
        return conceitoAprovacaoFinal;
    }

    public BigDecimal getMediaMinimaFinal() {
        return mediaMinimaFinal;
    }

    public Conceito getConceitoMinimoFinal() {
        return conceitoMinimoFinal;
    }

    public int getMinutosHoraAula() {
        return minutosHoraAula;
    }

    public int getQuantidadeUnidades() {
        return quantidadeUnidades;
    }

    public Set<BlocoHorario> getBlocosHorario() {
        return Set.copyOf(blocosHorario);
    }

    public boolean isPermiteProvaFinalConceito() {
        return permiteProvaFinalConceito;
    }

    public ConversaoConceitoNum getConversaoNota() {
        return conversaoNota;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Servidor.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.interfaces.StatusAtividade;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public abstract sealed class Servidor extends PapelInstitucional implements StatusAtividade permits Docente, TAE {

    private SituacaoFuncional situacao;
    private final Siape siape;

    protected Servidor(
            String idUsuario,
            PerfilAcesso perfil,
            LocalDateTime dataInicioVinculo,
            Siape matriculaSiape,
            SituacaoFuncional situacaoFuncional) {
        super(matriculaSiape.valor(), idUsuario, perfil, dataInicioVinculo);
        this.siape = Objects.requireNonNull(matriculaSiape, "O SIAPE não pode ser nulo.");
        this.situacao = Objects.requireNonNull(situacaoFuncional, "A situação funcional não pode ser nula.");
    }

    public SituacaoFuncional getSituacaoFuncional() {
        return situacao;
    }

    public Siape getMatriculaSiape() {
        return siape;
    }

    public abstract UnidadeReferencia getUnidadeRef();

    public void registrarFerias() {
        situacao = SituacaoFuncional.FERIAS;
    }

    public void concederLicenca() {
        situacao = SituacaoFuncional.LICENCA;
    }

    public void afastar() {
        situacao = SituacaoFuncional.AFASTADO;
    }

    public void reativar() {
        situacao = SituacaoFuncional.ATIVO;
    }

    public void desligar() {
        situacao = SituacaoFuncional.DESLIGADO;
    }

    @Override
    public boolean isAtivo() {
        return situacao.isVinculoAtivo();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Setor.java
```java
package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.TipoSetor;

public final class Setor extends UnidadeInstitucional {

    private final String campusId;
    private final TipoSetor tipoSetor;

    public Setor(String codigo, String campusId, TipoSetor tipoSetor) {
        super(montarId(codigo, campusId, tipoSetor), tipoSetor.getNomeOficial(), codigo, true);

        this.campusId = campusId.trim();
        this.tipoSetor = tipoSetor;
    }

    public static Setor recriar(String id, String campusId, TipoSetor tipoSetor) {
        if (id == null || campusId == null || tipoSetor == null) {
            throw new IllegalArgumentException("Os dados do setor não podem ser nulos.");
        }
        String marcador = "_" + tipoSetor.name() + "_";
        int posicao = id.lastIndexOf(marcador);
        if (posicao < 0 || !id.substring(0, posicao).equals(campusId)) {
            throw new IllegalArgumentException("O identificador do setor é inválido.");
        }
        String codigo = id.substring(posicao + marcador.length());
        Setor setor = new Setor(codigo, campusId, tipoSetor);
        if (!setor.getId().equals(id)) {
            throw new IllegalArgumentException("O identificador do setor não corresponde aos dados.");
        }
        return setor;
    }

    @Override
    public EscopoGestao getTipoUnidade() {
        return EscopoGestao.SETOR;
    }

    public String getCampusId() {
        return this.campusId;
    }

    public TipoSetor getTipoSetor() {
        return this.tipoSetor;
    }

    private static String montarId(String codigo, String campusId, TipoSetor tipoSetor) {
        if (codigo == null || campusId == null || campusId.trim().isEmpty() || tipoSetor == null) {
            throw new IllegalArgumentException("Os dados do setor nao podem ser nulos ou vazios.");
        }

        String codigoNormalizado = codigo.trim().toUpperCase();

        if (!codigoNormalizado.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O codigo deve ter de 2 a 10 caracteres alfanumericos.");
        }

        return campusId.trim() + "_" + tipoSetor.name() + "_" + codigoNormalizado;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\TAE.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDateTime;
import java.util.Optional;

import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.valueobjects.Siape;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public final class TAE extends Servidor {

    private final Cargo cargo;
    private final String setorId;
    private String cursoVinculadoId;

    public TAE(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId) {
        this(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                cargo,
                setorId,
                null,
                PerfilAcesso.COMUM,
                false);
    }

    private TAE(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId,
            String cursoVinculadoId,
            PerfilAcesso perfil,
            boolean restauracao) {
        super(idUsuario, perfil, dataInicioVinculo, siape, situacaoFuncional);
        if (cargo == null || setorId == null || setorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Os dados do TAE não podem ser nulos.");
        }
        this.cargo = cargo;
        this.setorId = setorId.trim();
        this.cursoVinculadoId = cursoVinculadoId == null || cursoVinculadoId.trim().isEmpty()? null : cursoVinculadoId.trim();
    }

    public static TAE recriar(
            String idUsuario,
            LocalDateTime dataInicioVinculo,
            Siape siape,
            SituacaoFuncional situacaoFuncional,
            Cargo cargo,
            String setorId,
            String cursoVinculadoId,
            PerfilAcesso perfil) {
        if (idUsuario == null
                || dataInicioVinculo == null
                || siape == null
                || situacaoFuncional == null
                || cargo == null
                || setorId == null
                || perfil == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        return new TAE(
                idUsuario,
                dataInicioVinculo,
                siape,
                situacaoFuncional,
                cargo,
                setorId,
                cursoVinculadoId,
                perfil,
                true);
    }

    public void alocarEm(String cursoId) {
        if (cursoId == null || cursoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O cursoId não pode ser vazio.");
        }
        cursoVinculadoId = cursoId.trim();
    }

    public void desalocar() {
        cursoVinculadoId = null;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public String getSetorId() {
        return setorId;
    }

    public Optional<String> getCursoVinculadoId() {
        return Optional.ofNullable(cursoVinculadoId);
    }

    @Override
    public UnidadeReferencia getUnidadeRef() {
        return new UnidadeReferencia(EscopoGestao.SETOR, setorId);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Turma.java
```java
package com.ssqm.portal.model.entities;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class Turma extends EntidadeRaiz {

    private final TipoTurma tipoTurma;
    private final String turmaPaiId;
    private final String codigo;
    private final String disciplinaId;
    private final PeriodoLetivo periodo;
    private final Set<String> docentesId;
    private int vagasDisponiveis;
    private int vagasTotais;
    private final Set<HorarioAula> horarios;
    private StatusTurma status;
    private final RegraRecuperacao regraRecuperacao;

    private Turma(
            String id,
            TipoTurma tipoTurma,
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasDisponiveis,
            int vagasTotais,
            Set<HorarioAula> horarios,
            StatusTurma status,
            RegraRecuperacao regraRecuperacao,
            boolean restauracao) {
        super(id);
        if (tipoTurma == null
                || codigo == null
                || disciplinaId == null
                || periodo == null
                || docentesId == null
                || horarios == null
                || status == null) {
            throw new IllegalArgumentException("Os dados da turma não podem ser nulos.");
        }
        this.tipoTurma = tipoTurma;
        this.turmaPaiId = turmaPaiId;
        this.codigo = codigo.trim().toUpperCase();
        this.disciplinaId = disciplinaId.trim();
        this.periodo = periodo;
        this.docentesId = new HashSet<>(docentesId);
        this.vagasDisponiveis = vagasDisponiveis;
        this.vagasTotais = vagasTotais;
        this.horarios = new HashSet<>(horarios);
        this.status = status;
        this.regraRecuperacao = regraRecuperacao;
    }

    public static Turma criarPratica(
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios) {
        if (turmaPaiId == null || turmaPaiId.trim().isEmpty()) {
            throw new IllegalArgumentException("Turma prática deve informar turmaPaiId.");
        }
        validarVagas(vagasTotais);
        validarCodigo(codigo);
        return new Turma(
                UUID.randomUUID().toString(),
                TipoTurma.PRATICA,
                turmaPaiId.trim(),
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasTotais,
                vagasTotais,
                horarios,
                StatusTurma.ABERTA,
                null,
                false);
    }

    public static Turma criarTeorica(
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao) {
        validarVagas(vagasTotais);
        validarCodigo(codigo);
        if (regraRecuperacao == null) {
            throw new IllegalArgumentException("Turma teórica deve informar regra de recuperação.");
        }
        return new Turma(
                UUID.randomUUID().toString(),
                TipoTurma.TEORICA,
                null,
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasTotais,
                vagasTotais,
                horarios,
                StatusTurma.ABERTA,
                regraRecuperacao,
                false);
    }

    public static Turma recriar(
            String id,
            String turmaPaiId,
            StatusTurma status,
            int vagasDisponiveis,
            Set<String> docentesId,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao,
            TipoTurma tipoTurma,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            int vagasTotais) {
        return new Turma(
                id,
                tipoTurma,
                turmaPaiId,
                codigo,
                disciplinaId,
                periodo,
                docentesId,
                vagasDisponiveis,
                vagasTotais,
                horarios,
                status,
                regraRecuperacao,
                true);
    }

    public TipoTurma getTipoTurma() {
        return tipoTurma;
    }

    public Optional<String> getTurmaPaiId() {
        return Optional.ofNullable(turmaPaiId);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public PeriodoLetivo getPeriodo() {
        return periodo;
    }

    public Set<String> getDocentesId() {
        return Set.copyOf(docentesId);
    }

    public int getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public int getVagasTotais() {
        return vagasTotais;
    }

    public Set<HorarioAula> getHorarios() {
        return Set.copyOf(horarios);
    }

    public StatusTurma getStatus() {
        return status;
    }

    public Optional<RegraRecuperacao> getRegraRecuperacao() {
        return Optional.ofNullable(regraRecuperacao);
    }

    public void alterarVagasTotais(int novoTotal) {
        int ocupadas = vagasTotais - vagasDisponiveis;
        if (novoTotal <= ocupadas) {
            throw new IllegalArgumentException("O novo total deve ser maior que as vagas ocupadas.");
        }
        vagasTotais = novoTotal;
        vagasDisponiveis = novoTotal - ocupadas;
    }

    public void removerHorario(HorarioAula horario) {
        horarios.remove(horario);
    }

    public void adicionarHorario(HorarioAula horario) {
        if (horario == null) {
            throw new IllegalArgumentException("O horário não pode ser nulo.");
        }
        horarios.add(horario);
    }

    public void liberarVaga() {
        if (vagasDisponiveis < vagasTotais) {
            vagasDisponiveis++;
        }
    }

    public void reservarVaga() {
        if (!temVaga()) {
            throw new IllegalStateException("Não há vaga disponível.");
        }
        vagasDisponiveis--;
    }

    public boolean temVaga() {
        return vagasDisponiveis > 0;
    }

    public void removerDocente(String docenteId) {
        docentesId.remove(docenteId);
    }

    public void adicionarDocente(String docenteId) {
        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docenteId não pode ser vazio.");
        }
        docentesId.add(docenteId.trim());
    }

    public boolean isTurmaPratica() {
        return tipoTurma == TipoTurma.PRATICA;
    }

    public void iniciarTurma() {
        status = StatusTurma.ANDAMENTO;
    }

    public void cancelarTurma() {
        status = StatusTurma.CANCELADA;
    }

    public void encerrarTurma() {
        status = StatusTurma.CONCLUIDA;
    }

    private static void validarVagas(int vagas) {
        if (vagas < 0) {
            throw new IllegalArgumentException("A quantidade de vagas não pode ser negativa.");
        }
    }

    private static void validarCodigo(String codigo) {
        if (codigo == null || !codigo.trim().toUpperCase().matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código da turma deve ter de 2 a 10 caracteres alfanuméricos.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\UnidadeInstitucional.java
```java
package com.ssqm.portal.model.entities;

import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;

public abstract sealed class UnidadeInstitucional extends EntidadeRaiz implements Inativavel
        permits Campus, Curso, Departamento, Setor {

    private String nome;
    private final String codigo;
    private boolean ativo;

    protected UnidadeInstitucional(String id, String nome, String codigo, boolean ativo) {
        super(id);
        this.nome = validarNome(nome);
        this.codigo = normalizarCodigo(codigo);
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public abstract EscopoGestao getTipoUnidade();

    public abstract String getCampusId();

    public UnidadeReferencia ref() {
        return new UnidadeReferencia(getTipoUnidade(), getId());
    }

    public void atualizarNome(String novoNome) {
        this.nome = validarNome(novoNome);
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }

    protected static String normalizarCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("O código não pode ser nulo.");
        }
        String normalizado = codigo.trim().toUpperCase();
        if (!normalizado.matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código deve ter de 2 a 10 caracteres alfanuméricos.");
        }
        return normalizado;
    }

    protected static String montarIdUnidade(String campusId, String nomeClasse, String codigo) {
        if (campusId == null || campusId.trim().isEmpty()) {
            throw new IllegalArgumentException("O campusId não pode ser vazio.");
        }
        return normalizarCodigo(campusId) + "_" + nomeClasse + "_" + normalizarCodigo(codigo);
    }

    protected static String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        return nome.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\entities\Usuario.java
```java
package com.ssqm.portal.model.entities;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.SenhaAlteravel;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Telefone;

public class Usuario extends EntidadeRaiz implements SenhaAlteravel, Inativavel {

    private final String nomeCompleto;
    private String nomeSocial;
    private final LocalDate dataNascimento;
    private String senhaHash;
    private final DadosCivis dadosCivis;
    private final CPF cpf;
    private final Email email;
    private final Telefone telefone;
    private final Endereco endereco;
    private boolean ativo;
    private boolean trocaSenhaPendente;

    public Usuario(
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            String senhaHash,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {
        super(cpf.numero());
        validarTexto(nomeCompleto, "nomeCompleto");
        if (dataNascimento == null
                || senhaHash == null
                || email == null
                || telefone == null
                || endereco == null
                || dadosCivis == null) {
            throw new IllegalArgumentException("Os dados obrigatórios do usuário não podem ser nulos.");
        }

        this.nomeCompleto = nomeCompleto.trim();
        this.nomeSocial = normalizarNomeSocial(nomeSocial);
        this.dataNascimento = dataNascimento;
        this.senhaHash = senhaHash;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
        this.dadosCivis = dadosCivis;
        this.ativo = true;
        this.trocaSenhaPendente = false;
    }

    private Usuario(
            boolean ativo,
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            String senhaHash,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {
        super(cpf.numero());
        if (nomeCompleto == null
                || dataNascimento == null
                || senhaHash == null
                || email == null
                || telefone == null
                || endereco == null
                || dadosCivis == null) {
            throw new IllegalArgumentException("Os dados não podem ser nulos.");
        }
        this.ativo = ativo;
        this.trocaSenhaPendente = false;
        this.nomeCompleto = nomeCompleto;
        this.nomeSocial = nomeSocial;
        this.dataNascimento = dataNascimento;
        this.senhaHash = senhaHash;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
        this.dadosCivis = dadosCivis;
    }

    public static Usuario recriar(
            boolean ativo,
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            String senhaHash,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {
        return new Usuario(
                ativo,
                nomeCompleto,
                nomeSocial,
                dataNascimento,
                senhaHash,
                email,
                cpf,
                telefone,
                endereco,
                dadosCivis);
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getNomeExibir() {
        return nomeSocial == null ? nomeCompleto : nomeSocial;
    }

    public Optional<String> getNomeSocial() {
        return Optional.ofNullable(nomeSocial);
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public boolean isTrocaSenhaPendente() {
        return trocaSenhaPendente;
    }

    public void setTrocaSenhaPendente(boolean trocaSenhaPendente) {
        this.trocaSenhaPendente = trocaSenhaPendente;
    }

    public DadosCivis getDadosCivis() {
        return dadosCivis;
    }

    public CPF getCpf() {
        return cpf;
    }

    public Email getEmail() {
        return email;
    }

    public Telefone getTelefone() {
        return telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public boolean possuiCIN() {
        return dadosCivis.identidadeCorrespondenteAo(cpf);
    }

    public void atualizarNomeSocial(String novoNome) {
        validarTexto(novoNome, "novo nome social");
        nomeSocial = novoNome.trim();
    }

    @Override
    public void ativar() {
        ativo = true;
    }

    @Override
    public void inativar() {
        ativo = false;
    }

    @Override
    public void alterarSenha(String novaSenhaHash) {
        if (novaSenhaHash == null) {
            throw new IllegalArgumentException("A nova senha não pode ser nula.");
        }
        senhaHash = novaSenhaHash;
    }

    @Override
    public boolean isAtivo() {
        return ativo;
    }

    private static void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("O " + campo + " não pode ser vazio.");
        }
    }

    private static String normalizarNomeSocial(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : valor.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Cargo.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\ClassificacaoEscolaridadeTAE.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Conceito.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\CriterioConclusaoMatricula.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\DesfechoMatricula.java
```java
package com.ssqm.portal.model.enums;

public enum DesfechoMatricula {
    APROVADO,
    REPROVADO
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\DiaSemana.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\EscopoGestao.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\EstadoCivil.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\FormaIngresso.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\FuncaoGestao.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\ModalidadeCurso.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\ModalidadeIngresso.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\NaturezaDisciplina.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\NivelEnsino.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\NivelEscolaridade.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\PerfilAcesso.java
```java
package com.ssqm.portal.model.enums;

public enum PerfilAcesso {
    COMUM, COORDENADOR_CURSO, ADMIN_ACADEMICO, ADMIN_RH, GESTOR_INSTITUCIONAL, SUPER_USUARIO;
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Periodicidade.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\RegimeEnsino.java
```java
package com.ssqm.portal.model.enums;

public enum RegimeEnsino {
    SERIADO, CREDITO
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\RegraRecuperacao.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\SemestreLetivo.java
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
        return switch (this) {
            case SEM_1, FERIAS_INVERNO -> SEM_2;
            case SEM_2, FERIAS_VERAO -> SEM_1;
        };
    }

    public SemestreLetivo proximo() {
        return values()[(ordinal() + 1) % values().length];
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Sexo.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\SituacaoDiscente.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\SituacaoENADE.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\SituacaoFuncional.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\SituacaoMatriculaTurma.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\StatusAproveitamento.java
```java
package com.ssqm.portal.model.enums;

public enum StatusAproveitamento {
    SOLICITADO,
    DEFERIDO,
    INDEFERIDO
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\StatusTurma.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoAproveitamentoCH.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoAvaliacao.java
```java
package com.ssqm.portal.model.enums;

public enum TipoAvaliacao {
    REGULAR,
    RECUPERACAO,
    PROVA_FINAL
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoCampus.java
```java
package com.ssqm.portal.model.enums;

public enum TipoCampus {
    REITORIA,
    TRADICIONAL,
    AVANCADO
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoDocMilitar.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoPapel.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPapel {
    DISCENTE, DOCENTE, TAE
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoPresenca.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPresenca {
    PRESENCA,
    FALTA,
    FALTA_JUSTIFICADA
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoSetor.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoSistemaAvaliacao.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\TipoTurma.java
```java
package com.ssqm.portal.model.enums;

public enum TipoTurma {
    TEORICA,
    PRATICA
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Titulacao.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\Turno.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\UF.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\enums\VinculoDocente.java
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

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\Inativavel.java
```java
package com.ssqm.portal.model.interfaces;

public interface Inativavel extends StatusAtividade {
    void ativar();
    void inativar();
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\Lecionavel.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.AreaConhecimento;

public interface Lecionavel {
    String identificador();
    AreaConhecimento areaConhecimento();
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\Nota.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\OrigemAproveitamento.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;

public sealed interface OrigemAproveitamento permits OrigemInterna, OrigemExterna {
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\PrazoIntegralizacao.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;

public sealed interface PrazoIntegralizacao permits PrazoAnos, PrazoPeriodos {
    boolean isEstourado(PeriodoLetivo periodoEntrada, PeriodoLetivo periodoAtual, int periodosTrancados);
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\SenhaAlteravel.java
```java
package com.ssqm.portal.model.interfaces;

public interface SenhaAlteravel {
    void alterarSenha(String novaSenhaHash);
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\interfaces\StatusAtividade.java
```java
package com.ssqm.portal.model.interfaces;

public interface StatusAtividade {
    boolean isAtivo();
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\AproveitamentoCH.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.time.LocalDate;

import com.ssqm.portal.model.enums.TipoAproveitamentoCH;

public record AproveitamentoCH(TipoAproveitamentoCH tipo, String descricao, Duration chValidada, LocalDate dataHomologacao) {

    public AproveitamentoCH {
        if (tipo == null || descricao == null || chValidada == null || dataHomologacao == null) {
            throw new IllegalArgumentException("Preencha os dados do aproveitamento.");
        }
    }

    public Duration getChValidada() {
        return chValidada;
    }

    @Override
    public String toString() {
        return "AproveitamentoCH[ dados do aproveitamento ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\AreaConhecimento.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.interfaces.Lecionavel;

public record AreaConhecimento(String codigoCapes, String nome) implements Lecionavel {
    public AreaConhecimento {
        Objects.requireNonNull(codigoCapes, "O código CAPES não pode ser nulo.");
        Objects.requireNonNull(nome, "O nome não pode ser nulo.");
        codigoCapes = codigoCapes.trim();
        nome = nome.trim();
        if (!codigoCapes.matches("[A-Z0-9]\\.[A-Z0-9]{2}\\.[A-Z0-9]{2}\\.[A-Z0-9]{2}-[A-Z0-9]")) {
            throw new IllegalArgumentException("O código CAPES deve seguir o formato X.XX.XX.XX-X.");
        }
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
    }

    public String getCodigoCapes() { return codigoCapes; }
    public String getNome() { return nome; }

    @Override
    public String identificador() { return codigoCapes; }

    @Override
    public AreaConhecimento areaConhecimento() { return this; }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Assunto.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.util.Objects;

public record Assunto(int ordem, String titulo, String detalhamento, Duration cargaHorariaEstimada) {
    public Assunto {
        if (ordem <= 0) throw new IllegalArgumentException("A ordem deve ser positiva.");
        
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O título não pode ser vazio.");

        Objects.requireNonNull(detalhamento, "O detalhamento não pode ser nulo.");
        Objects.requireNonNull(cargaHorariaEstimada, "A carga horária estimada não pode ser nula.");

        if (cargaHorariaEstimada.isNegative()) throw new IllegalArgumentException("A carga horária não pode ser negativa.");

        titulo = titulo.trim();
        detalhamento = detalhamento.trim();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\BlocoHorario.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public record BlocoHorario(String codigo, LocalTime inicio, LocalTime fim, int qteAulas) {

    public BlocoHorario {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do bloco não pode ser vazio.");
        }
        Objects.requireNonNull(inicio, "O início do bloco não pode ser nulo.");
        Objects.requireNonNull(fim, "O fim do bloco não pode ser nulo.");
        if (!fim.isAfter(inicio)) {
            throw new IllegalArgumentException("O fim deve ser posterior ao início.");
        }
        if (qteAulas <= 0) {
            throw new IllegalArgumentException("A quantidade de aulas deve ser positiva.");
        }
    }

    public boolean isConflitante(BlocoHorario outro) {
        Objects.requireNonNull(outro, "O outro bloco não pode ser nulo.");
        return inicio.isBefore(outro.fim) && outro.inicio.isBefore(fim);
    }

    public Duration getDuracao() {
        return Duration.between(inicio, fim);
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public LocalTime getFim() {
        return fim;
    }

    public int getQteAulas() {
        return qteAulas;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\CargaHoraria.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.Duration;
import java.util.Objects;

public record CargaHoraria(
        Duration chObrigatoria,
        Duration chOptativa,
        Duration chEletiva,
        Duration chAtividadesComplementares,
        Duration chPraticaProfissional,
        Duration chEstagioSupervisionado,
        Duration chExtensao
) {
    public CargaHoraria {
        Objects.requireNonNull(chObrigatoria, "A carga obrigatória não pode ser nula.");
        Objects.requireNonNull(chOptativa, "A carga optativa não pode ser nula.");
        Objects.requireNonNull(chEletiva, "A carga eletiva não pode ser nula.");
        Objects.requireNonNull(chAtividadesComplementares, "A carga de atividades complementares não pode ser nula.");
        Objects.requireNonNull(chPraticaProfissional, "A carga de prática profissional não pode ser nula.");
        Objects.requireNonNull(chEstagioSupervisionado, "A carga de estágio não pode ser nula.");
        Objects.requireNonNull(chExtensao, "A carga de extensão não pode ser nula.");

        if (chObrigatoria.isNegative()
                || chOptativa.isNegative()
                || chEletiva.isNegative()
                || chAtividadesComplementares.isNegative()
                || chPraticaProfissional.isNegative()
                || chEstagioSupervisionado.isNegative()
                || chExtensao.isNegative()) {
            throw new IllegalArgumentException("As cargas horárias não podem ser negativas.");
        }
    }

    public Duration getTotal() {
        return chObrigatoria
                .plus(chOptativa)
                .plus(chEletiva)
                .plus(chAtividadesComplementares)
                .plus(chPraticaProfissional)
                .plus(chEstagioSupervisionado)
                .plus(chExtensao);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\ConversaoConceitoNum.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;

public record ConversaoConceitoNum(List<FaixaConceito> faixas, BigDecimal notaMax) {

    public ConversaoConceitoNum {
        Objects.requireNonNull(faixas, "As faixas não podem ser nulas.");
        Objects.requireNonNull(notaMax, "A nota máxima não pode ser nula.");
        if (notaMax.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A nota máxima deve ser positiva.");
        }
        faixas = List.copyOf(faixas);
        if (faixas.isEmpty()) {
            throw new IllegalArgumentException("É necessário informar ao menos uma faixa.");
        }
        for (FaixaConceito faixa : faixas) {
            Objects.requireNonNull(faixa, "A lista não pode conter faixas nulas.");
            if (faixa.notaMinima().compareTo(notaMax) > 0 || faixa.valorEquivalente().compareTo(notaMax) > 0) {
                throw new IllegalArgumentException("Uma faixa não pode ultrapassar a nota máxima.");
            }
        }
    }

    public ConversaoConceitoNum(BigDecimal notaMax, List<FaixaConceito> faixas) {
        this(faixas, notaMax);
    }

    public BigDecimal paraNumerico(Conceito conceito) {
        Objects.requireNonNull(conceito, "O conceito não pode ser nulo.");
        for (FaixaConceito faixa : faixas) {
            if (faixa.conceito() == conceito) {
                return faixa.valorEquivalente();
            }
        }
        throw new IllegalArgumentException("Não existe faixa para o conceito " + conceito + ".");
    }

    public Conceito paraConceito(BigDecimal nota) {
        Objects.requireNonNull(nota, "A nota não pode ser nula.");
        if (nota.compareTo(BigDecimal.ZERO) < 0 || nota.compareTo(notaMax) > 0) {
            throw new IllegalArgumentException("A nota está fora da escala configurada.");
        }

        FaixaConceito faixaEscolhida = null;
        for (FaixaConceito faixa : faixas) {
            if (nota.compareTo(faixa.notaMinima()) >= 0) {
                if (faixaEscolhida == null || faixa.notaMinima().compareTo(faixaEscolhida.notaMinima()) > 0) {
                    faixaEscolhida = faixa;
                }
            }
        }

        if (faixaEscolhida == null) {
            throw new IllegalArgumentException("Nenhum conceito corresponde à nota informada.");
        }
        return faixaEscolhida.conceito();
    }

    public List<FaixaConceito> getFaixas() {
        return faixas;
    }

    public BigDecimal getNotaMax() {
        return notaMax;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\CPF.java
```java
package com.ssqm.portal.model.valueobjects;

public record CPF(String numero) {
    public CPF {
        if (numero == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
        numero = somenteDigitos(numero);
        if (numero.length() != 11 || !cpfValido(numero)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
    }

    public String formatado() {
        return numero.substring(0, 3) + "."
                + numero.substring(3, 6) + "."
                + numero.substring(6, 9) + "-"
                + numero.substring(9, 11);
    }

    public String mascarado() {
        return "***." +  numero.substring(3, 6) + "." + numero.substring(6, 9) + "-**";
    }

    static String somenteDigitos(String texto) {
        String resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere >= '0' && caractere <= '9') {
                resultado = resultado + caractere;
            }
        }
        return resultado;
    }

    private static boolean cpfValido(String cpf) {
        boolean todosIguais = true;
        for (int i = 1; i < cpf.length(); i++) {
            if (cpf.charAt(i) != cpf.charAt(0)) {
                todosIguais = false;
            }
        }
        if (todosIguais) {
            return false;
        }

        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma = soma + (cpf.charAt(i) - '0') * (10 - i);
        }
        int primeiro = (soma * 10) % 11;
        if (primeiro == 10) {
            primeiro = 0;
        }
        if (primeiro != cpf.charAt(9) - '0') {
            return false;
        }

        soma = 0;
        for (int i = 0; i < 10; i++) {
            soma = soma + (cpf.charAt(i) - '0') * (11 - i);
        }
        int segundo = (soma * 10) % 11;
        if (segundo == 10) {
            segundo = 0;
        }
        return segundo == cpf.charAt(10) - '0';
    }

    @Override
    public String toString() {
        return "CPF[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\DadosCivis.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.model.enums.EstadoCivil;
import com.ssqm.portal.model.enums.Sexo;
import com.ssqm.portal.util.TimeUtils;

public record DadosCivis(
        Identidade identidade,
        Sexo sexo,
        String nomePaiValor,
        String nomeMaeValor,
        EstadoCivil estadoCivil,
        String nacionalidade,
        String naturalidade,
        TituloEleitor tituloEleitorValor,
        DocMilitar docMilitarValor) {

    public DadosCivis {
        if (identidade == null || sexo == null || estadoCivil == null || nacionalidade == null || naturalidade == null) {
            throw new IllegalArgumentException("Preencha os dados civis obrigatórios.");
        }
    }

    public boolean identidadeCorrespondenteAo(CPF cpf) {
        return identidade.correspondeAoCPF(cpf);
    }

    public boolean isQuitacaoMilitarNecessaria(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Informe a data de nascimento.");
        }
        if (sexo != Sexo.MASCULINO) {
            return false;
        }
        if (!nacionalidade.toLowerCase().contains("brasil")) {
            return false;
        }

        LocalDate hoje = TimeUtils.hoje();
        int idade = hoje.getYear() - dataNascimento.getYear();
        if (hoje.isBefore(dataNascimento.plusYears(idade))) {
            idade--;
        }
        return idade >= 18;
    }

    public Optional<String> nomeMae() {
        return Optional.ofNullable(nomeMaeValor);
    }

    public Optional<String> nomePai() {
        return Optional.ofNullable(nomePaiValor);
    }

    public Optional<TituloEleitor> tituloEleitor() {
        return Optional.ofNullable(tituloEleitorValor);
    }

    public Optional<DocMilitar> docMilitar() {
        return Optional.ofNullable(docMilitarValor);
    }

    @Override
    public String toString() {
        return "DadosCivis[ dados pessoais ocultos ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\DocMilitar.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;

import com.ssqm.portal.model.enums.TipoDocMilitar;

public record DocMilitar(
        String numeroRA,
        TipoDocMilitar tipo,
        String orgaoExpedidor,
        LocalDate dataExpedicao) {

    public DocMilitar {
        if (numeroRA == null || tipo == null || dataExpedicao == null) {
            throw new IllegalArgumentException("Preencha os dados do documento militar.");
        }
        if (orgaoExpedidor == null) {
            orgaoExpedidor = "Ministério da Defesa";
        }
    }

    public boolean is12Digitos() {
        return CPF.somenteDigitos(numeroRA).length() == 12;
    }

    public boolean isQuitacaoDefinitiva() {
        return tipo.isQuitacaoDefinitiva();
    }

    public String formatado() {
        String digitos = CPF.somenteDigitos(numeroRA);
        if (digitos.length() != 12) {
            return numeroRA;
        }
        return digitos.substring(0, 2) + "."
                + digitos.substring(2, 5) + "."
                + digitos.substring(5, 11) + "-"
                + digitos.charAt(11);
    }

    @Override
    public String toString() {
        return "DocMilitar[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Email.java
```java
package com.ssqm.portal.model.valueobjects;

public record Email(String endereco) {

    public Email {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail deve ser informado.");
        }
        endereco = endereco.trim();
        int arroba = endereco.indexOf('@');
        int ponto = endereco.lastIndexOf('.');
        if (arroba <= 0 || ponto <= arroba + 1 || ponto == endereco.length() - 1) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
    }

    public String mascarado() {
        int arroba = endereco.indexOf('@');
        if (arroba <= 0 || arroba == endereco.length() - 1) {
            return "***";
        }
        return endereco.charAt(0) + "***" + endereco.substring(arroba);
    }

    @Override
    public String toString() {
        return "Email[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Endereco.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Optional;

import com.ssqm.portal.model.enums.UF;

public record Endereco(
        String cep,
        String logradouro,
        String numero,
        String complementoValor,
        String cidade,
        String bairro,
        UF uf) {

    public Endereco {
        if (cep == null || logradouro == null || numero == null || cidade == null || bairro == null || uf == null) {
            throw new IllegalArgumentException("Preencha os dados obrigatórios do endereço.");
        }
    }

    public String cepFormatado() {
        if (!uf.nacional) {
            return cep;
        }
        String digitos = CPF.somenteDigitos(cep);
        if (digitos.length() == 8) {
            return digitos.substring(0, 5) + "-" + digitos.substring(5, 8);
        }
        return cep;
    }

    public String formatado() {
        String resultado = logradouro + ", " + numero;
        if (complementoValor != null && !complementoValor.trim().isEmpty()) {
            resultado = resultado + ", " + complementoValor;
        }
        resultado = resultado + ", " + bairro + ", " + cidade + "/" + uf.name() + ", CEP: " + cepFormatado();
        return resultado;
    }

    public Optional<String> complemento() {
        return Optional.ofNullable(complementoValor);
    }

    @Override
    public String toString() {
        return "Endereco[ dados ocultos ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\FaixaConceito.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;

public record FaixaConceito(Conceito conceito, BigDecimal notaMinima, BigDecimal valorEquivalente) {

    public FaixaConceito {
        Objects.requireNonNull(conceito, "O conceito não pode ser nulo.");
        Objects.requireNonNull(notaMinima, "A nota mínima não pode ser nula.");
        Objects.requireNonNull(valorEquivalente, "O valor equivalente não pode ser nulo.");
    }

    public Conceito getConceito() {
        return conceito;
    }

    public BigDecimal getNotaMinima() {
        return notaMinima;
    }

    public BigDecimal getValorEquivalente() {
        return valorEquivalente;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\HorarioAula.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.DiaSemana;

public record HorarioAula(BlocoHorario blocoHorario, DiaSemana diaSemana) {

    public HorarioAula {
        Objects.requireNonNull(blocoHorario, "O bloco de horário não pode ser nulo.");
        Objects.requireNonNull(diaSemana, "O dia da semana não pode ser nulo.");
    }

    public boolean isConflitante(HorarioAula outro) {
        Objects.requireNonNull(outro, "O outro horário não pode ser nulo.");
        return diaSemana == outro.diaSemana && blocoHorario.isConflitante(outro.blocoHorario);
    }

    public BlocoHorario getBlocoHorario() {
        return blocoHorario;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Identidade.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.UF;

public record Identidade(String valor, String orgaoExpedidor, UF ufEmissao) {

    public Identidade {
        if (valor == null || orgaoExpedidor == null || ufEmissao == null) {
            throw new IllegalArgumentException("Preencha os dados da identidade.");
        }
    }

    public String formatado() {
        return valor + " - " + orgaoExpedidor + "/" + ufEmissao.name();
    }

    public boolean correspondeAoCPF(CPF usuarioCPF) {
        if (usuarioCPF == null) {
            return false;
        }
        return CPF.somenteDigitos(valor).equals(usuarioCPF.numero());
    }

    public boolean isNacional() {
        return ufEmissao.nacional;
    }

    @Override
    public String toString() {
        return "Identidade[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Ingresso.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.FormaIngresso;
import com.ssqm.portal.model.enums.ModalidadeIngresso;
import com.ssqm.portal.model.enums.NivelEscolaridade;

public record Ingresso(FormaIngresso forma, ModalidadeIngresso modalidadeIngresso, PeriodoLetivo periodoIngresso, String instituicaoOrigem, NivelEscolaridade escolaridadeAnterior) {
    public Ingresso {
        if (forma == null || modalidadeIngresso == null || periodoIngresso == null || escolaridadeAnterior == null) throw new IllegalArgumentException("Os dados obrigatórios do ingresso não podem ser nulos.");
    }

    public String formatado() { return forma.getDescricao() + " - " + periodoIngresso.formatado(); }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\NotaAvaliada.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaAvaliada(Nota nota, BigDecimal peso, int unidade, TipoAvaliacao tipo) {

    public NotaAvaliada {
        Objects.requireNonNull(peso, "O peso não pode ser nulo.");
        Objects.requireNonNull(tipo, "O tipo da avaliação não pode ser nulo.");
    }

    public boolean isLancada() {
        return nota != null;
    }

    public boolean pertenceAUnidade(int unidade) {
        return this.unidade == unidade;
    }

    public Nota getNota() {
        return nota;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public int getUnidade() {
        return unidade;
    }

    public TipoAvaliacao getTipo() {
        return tipo;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\NotaConceito.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.Conceito;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaConceito(Conceito conceito) implements Nota {

    public NotaConceito {
        Objects.requireNonNull(conceito, "O conceito da nota não pode ser nulo.");
    }

    @Override
    public TipoSistemaAvaliacao getSistema() {
        return TipoSistemaAvaliacao.CONCEITO;
    }

    public Conceito getConceito() {
        return conceito;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\NotaNumerica.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaNumerica(BigDecimal valor) implements Nota {

    public NotaNumerica {
        Objects.requireNonNull(valor, "O valor da nota não pode ser nulo.");
    }

    @Override
    public TipoSistemaAvaliacao getSistema() {
        return TipoSistemaAvaliacao.NUMERICO;
    }

    public BigDecimal getValor() {
        return valor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\OrigemExterna.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import java.util.Objects;

public record OrigemExterna(String nomeDisciplina, String instituicaoExterna) implements OrigemAproveitamento {

    public OrigemExterna {
        if (nomeDisciplina == null || nomeDisciplina.isBlank() || instituicaoExterna == null || instituicaoExterna.isBlank()) {
            throw new IllegalArgumentException("Dados da disciplina externa inválidos.");
        }

        nomeDisciplina = nomeDisciplina.trim();
        instituicaoExterna = instituicaoExterna.trim();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\OrigemInterna.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.OrigemAproveitamento;
import java.util.Objects;
import java.util.Set;

public record OrigemInterna(Set<String> disciplinasSubstitutivasIds) implements OrigemAproveitamento {

    public OrigemInterna {
        disciplinasSubstitutivasIds = Set.copyOf(Objects.requireNonNull(disciplinasSubstitutivasIds));

        if (disciplinasSubstitutivasIds.isEmpty()) {
            throw new IllegalArgumentException("Informe disciplinas substitutivas.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Percentual.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record Percentual(BigDecimal valor) {
    private static final BigDecimal CEM = new BigDecimal("100");
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public Percentual {
        Objects.requireNonNull(valor, "O valor percentual não pode ser nulo.");
        if (valor.compareTo(ZERO) < 0 || valor.compareTo(CEM) > 0) {
            throw new IllegalArgumentException("O percentual deve estar entre 0 e 100.");
        }
    }

    public static Percentual converterDe0a1(BigDecimal valor) {
        Objects.requireNonNull(valor, "O valor não pode ser nulo.");
        if (valor.compareTo(ZERO) < 0 || valor.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("O valor deve estar entre 0 e 1.");
        }
        return new Percentual(valor.multiply(CEM));
    }

    public static Percentual converterDe0a100(BigDecimal valor) {
        return new Percentual(valor);
    }

    public boolean isMaiorOuIgualA(Percentual outro) {
        Objects.requireNonNull(outro, "O outro percentual não pode ser nulo.");
        return valor.compareTo(outro.valor) >= 0;
    }

    public BigDecimal getValorDe0a100() {
        return valor;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public static BigDecimal getCEM() {
        return CEM;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\PeriodoLetivo.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.Year;
import java.util.Objects;

import com.ssqm.portal.model.enums.SemestreLetivo;

public record PeriodoLetivo(Year ano, SemestreLetivo semestre) implements Comparable<PeriodoLetivo> {
    public PeriodoLetivo {
        Objects.requireNonNull(ano, "O ano não pode ser nulo.");
        Objects.requireNonNull(semestre, "O semestre não pode ser nulo.");
    }

    public String formatado() { return ano + semestre.getCodigo(); }

    public static PeriodoLetivo parsePeriodo(String periodo) {
        if (periodo == null || periodo.trim().isEmpty()) {
            throw new IllegalArgumentException("O período letivo não pode ser vazio.");
        }
        String valor = periodo.trim();
        int separador = valor.indexOf('-');
        if (separador <= 0 || separador == valor.length() - 1) {
            throw new IllegalArgumentException("Use o formato AAAA-código do semestre.");
        }
        Year ano = Year.parse(valor.substring(0, separador));
        SemestreLetivo semestre = SemestreLetivo.parse(valor.substring(separador + 1));
        return new PeriodoLetivo(ano, semestre);
    }

    @Override
    public int compareTo(PeriodoLetivo outro) {
        Objects.requireNonNull(outro, "O período de comparação não pode ser nulo.");
        int anoComparado = ano.compareTo(outro.ano);
        if (anoComparado != 0) return anoComparado;
        return Integer.compare(semestre.getOrdemCronologica(), outro.semestre.getOrdemCronologica());
    }

    public PeriodoLetivo proximo() {
        if (semestre == SemestreLetivo.FERIAS_VERAO) {
            return new PeriodoLetivo(ano.plusYears(1), SemestreLetivo.SEM_1);
        }
        return new PeriodoLetivo(ano, semestre.proximo());
    }

    public PeriodoLetivo proximoRegular() {
        if (semestre == SemestreLetivo.SEM_2 || semestre == SemestreLetivo.FERIAS_VERAO) {
            return new PeriodoLetivo(ano.plusYears(1), SemestreLetivo.SEM_1);
        }
        return new PeriodoLetivo(ano, SemestreLetivo.SEM_2);
    }

    public Year getAno() { return ano; }
    public SemestreLetivo getSemestre() { return semestre; }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\PrazoAnos.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

import java.time.Period;
import java.util.Objects;

public record PrazoAnos(Period limiteAnos) implements PrazoIntegralizacao {

    public PrazoAnos {
        Objects.requireNonNull(limiteAnos, "O limite em anos não pode ser nulo.");
        if (limiteAnos.isNegative() || limiteAnos.isZero()) {
            throw new IllegalArgumentException("O prazo deve ser positivo.");
        }
    }

    @Override
    public boolean isEstourado(PeriodoLetivo entrada, PeriodoLetivo atual, int periodosTrancados) {
        validarPeriodos(entrada, atual, periodosTrancados);
        long mesesDecorridos = mesesEntre(entrada, atual) - (periodosTrancados * 6L);
        long limiteMeses = limiteAnos.toTotalMonths();
        return mesesDecorridos > limiteMeses;
    }

    static long mesesEntre(PeriodoLetivo entrada, PeriodoLetivo atual) {
        long diferenca = (atual.ano().getValue() - entrada.ano().getValue()) * 12L;
        int mesEntrada = entrada.semestre().getOrdemCronologica() <= 20 ? 0 : 6;
        int mesAtual = atual.semestre().getOrdemCronologica() <= 20 ? 0 : 6;
        return diferenca + mesAtual - mesEntrada;
    }

    static void validarPeriodos(PeriodoLetivo entrada, PeriodoLetivo atual, int trancados) {
        Objects.requireNonNull(entrada, "O período de entrada não pode ser nulo.");
        Objects.requireNonNull(atual, "O período atual não pode ser nulo.");
        if (trancados < 0) {
            throw new IllegalArgumentException("A quantidade de períodos trancados não pode ser negativa.");
        }
        if (atual.compareTo(entrada) < 0) {
            throw new IllegalArgumentException("O período atual não pode anteceder a entrada.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\PrazoPeriodos.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.SemestreLetivo;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;

public record PrazoPeriodos(int limitePeriodos) implements PrazoIntegralizacao {

    public PrazoPeriodos {
        if (limitePeriodos <= 0) {
            throw new IllegalArgumentException("O limite de períodos deve ser positivo.");
        }
    }

    @Override
    public boolean isEstourado(PeriodoLetivo entrada, PeriodoLetivo atual, int periodosTrancados) {
        Objects.requireNonNull(entrada, "O período de entrada não pode ser nulo.");
        Objects.requireNonNull(atual, "O período atual não pode ser nulo.");
        if (periodosTrancados < 0) {
            throw new IllegalArgumentException("A quantidade de períodos trancados não pode ser negativa.");
        }
        if (atual.compareTo(entrada) < 0) {
            throw new IllegalArgumentException("O período atual não pode anteceder a entrada.");
        }

        long diferenca = indice(atual) - indice(entrada) - periodosTrancados;
        return diferenca > limitePeriodos;
    }

    private static long indice(PeriodoLetivo periodo) {
        int semestre = (periodo.semestre() == SemestreLetivo.SEM_1 || periodo.semestre() == SemestreLetivo.FERIAS_INVERNO) ? 0 : 1;
        return periodo.ano().getValue() * 2L + semestre;
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\RegistroConclusao.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

import com.ssqm.portal.model.enums.SituacaoENADE;

public record RegistroConclusao(
        LocalDate dataConclusao,
        LocalDate colacaoGrau,
        LocalDate expedicaoDiploma,
        LocalDate dataENADE,
        SituacaoENADE situacaoENADE,
        String tituloTCCInformado) {

    public RegistroConclusao {
        Objects.requireNonNull(dataConclusao, "A data de conclusão não pode ser nula.");
        Objects.requireNonNull(situacaoENADE, "A situação do ENADE não pode ser nula.");

        if (tituloTCCInformado != null) {
            tituloTCCInformado = tituloTCCInformado.trim();
            if (tituloTCCInformado.isEmpty()) {
                tituloTCCInformado = null;
            }
        }
    }

    public String formatado() {
        StringJoiner dados = new StringJoiner(" | ");

        dados.add("Conclusão: " + dataConclusao);

        if (colacaoGrau != null) {
            dados.add("Colação de grau: " + colacaoGrau);
        }

        if (expedicaoDiploma != null) {
            dados.add("Expedição do diploma: " + expedicaoDiploma);
        }

        if (dataENADE != null) {
            dados.add("Data do ENADE: " + dataENADE);
        }

        dados.add("Situação do ENADE: " + situacaoENADE.getDescricao());

        if (tituloTCCInformado != null) {
            dados.add("Título do TCC: " + tituloTCCInformado);
        }

        return dados.toString();
    }

    public Optional<String> tituloTCC() {
        return Optional.ofNullable(tituloTCCInformado);
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\RegistroPresenca.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.TipoPresenca;

public record RegistroPresenca(int quantidadeFaltas, TipoPresenca tipo, String justificativa) {

    public RegistroPresenca {
        Objects.requireNonNull(tipo, "O tipo de presença não pode ser nulo.");
    }

    public static RegistroPresenca criarPresenca() {
        return new RegistroPresenca(0, TipoPresenca.PRESENCA, null);
    }

    public static RegistroPresenca criarFalta(int quantidadeFaltas) {
        if (quantidadeFaltas <= 0) {
            throw new IllegalArgumentException("A quantidade de faltas deve ser positiva.");
        }
        return new RegistroPresenca(quantidadeFaltas, TipoPresenca.FALTA, null);
    }

    public static RegistroPresenca criarFaltaJustificada(int quantidadeFaltas, String justificativa) {
        if (quantidadeFaltas <= 0) {
            throw new IllegalArgumentException("A quantidade de faltas deve ser positiva.");
        }
        if (justificativa == null || justificativa.trim().isEmpty()) {
            throw new IllegalArgumentException("A justificativa não pode ser vazia.");
        }
        return new RegistroPresenca(quantidadeFaltas, TipoPresenca.FALTA_JUSTIFICADA, justificativa);
    }

    public static RegistroPresenca recriar(int quantidadeFaltas,String justificativa, TipoPresenca tipo) {
        Objects.requireNonNull(tipo, "O tipo de presença não pode ser nulo.");
        return new RegistroPresenca(quantidadeFaltas, tipo, justificativa);
    }

    public int getQuantidadeFaltas() {
        return quantidadeFaltas;
    }

    public TipoPresenca getTipo() {
        return tipo;
    }

    public String getJustificativa() {
        return justificativa;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\ResultadoConclusaoMatricula.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.CriterioConclusaoMatricula;
import com.ssqm.portal.model.enums.DesfechoMatricula;
import com.ssqm.portal.model.interfaces.Nota;

public record ResultadoConclusaoMatricula(
        DesfechoMatricula desfecho,
        CriterioConclusaoMatricula criterio,
        Nota notaFinal,
        Percentual frequenciaFinal) {

    public ResultadoConclusaoMatricula {
        Objects.requireNonNull(desfecho, "O desfecho não pode ser nulo.");
        Objects.requireNonNull(criterio, "O critério não pode ser nulo.");
        Objects.requireNonNull(notaFinal, "A nota final não pode ser nula.");
        Objects.requireNonNull(frequenciaFinal, "O percentual final não pode ser nulo.");
    }

    public static ResultadoConclusaoMatricula aprovar(CriterioConclusaoMatricula criterio, Nota notaFinal, Percentual percentualFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.APROVADO, criterio, notaFinal, percentualFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorDesempenho(CriterioConclusaoMatricula criterio, Nota notaFinal, Percentual percentualFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, criterio, notaFinal, percentualFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorFalta(Nota notaFinal, Percentual percentualFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, CriterioConclusaoMatricula.FALTA, notaFinal, percentualFinal);
    }

    public static ResultadoConclusaoMatricula reprovarPorDesempenhoEFalta(Nota notaFinal, Percentual percentualFinal) {
        return new ResultadoConclusaoMatricula(DesfechoMatricula.REPROVADO, CriterioConclusaoMatricula.DESEMPENHO_E_FALTA, notaFinal, percentualFinal);
    }

    public static ResultadoConclusaoMatricula recriar(DesfechoMatricula desfecho, CriterioConclusaoMatricula criterio, Nota notaFinal, Percentual percentualFinal) {
        return new ResultadoConclusaoMatricula(desfecho, criterio, notaFinal, percentualFinal);
    }

    public DesfechoMatricula getDesfecho() { return desfecho; }
    public CriterioConclusaoMatricula getCriterio() { return criterio; }
    public Nota getNotaFinal() { return notaFinal; }
    public Percentual getFrequenciaFinal() { return frequenciaFinal; }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\ResultadoIntegralizacao.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;
import java.util.Set;

public record ResultadoIntegralizacao(
        boolean podeFormar,
        Set<String> obrigatoriasPendentesIds,
        boolean cargaHorariaSuficiente,
        boolean tccPendente,
        boolean prazoEstourado) {

    public ResultadoIntegralizacao {
        obrigatoriasPendentesIds = Set.copyOf(Objects.requireNonNull(obrigatoriasPendentesIds));
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\ResumoAcademico.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;
import java.util.Set;

public record ResumoAcademico(
        Set<String> disciplinasAprovadasIds,
        CargaHoraria cargaHorariaCumprida,
        boolean tccAprovado,
        PeriodoLetivo periodoEntrada,
        int periodosTrancados) {

    public ResumoAcademico {
        disciplinasAprovadasIds = Set.copyOf(Objects.requireNonNull(disciplinasAprovadasIds));
        Objects.requireNonNull(cargaHorariaCumprida);
        Objects.requireNonNull(periodoEntrada);

        if (periodosTrancados < 0) {
            throw new IllegalArgumentException("Períodos trancados inválidos.");
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Siape.java
```java
package com.ssqm.portal.model.valueobjects;

public record Siape(String valor) {
    public Siape {
        if (valor == null) {
            throw new IllegalArgumentException("O SIAPE não pode ser nulo.");
        }

        if (valor.isEmpty()) {
            throw new IllegalArgumentException("O SIAPE não pode ser vazio.");
        }

        if (!valor.trim().matches("^\\d{7}(-?\\d)?$")) {
            throw new IllegalArgumentException("SIAPE deve conter entre 7 e 8 dígitos.");
        }

        valor = valor.trim().replace("-", "");
    }

    public String formatado() {
        if (valor.length() == 8) {
            return valor.substring(0, 7) + "-" + valor.charAt(7);
        }

        return valor;
    }

    @Override
    public String toString() {
        return "SIAPE[ campo oculto]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\Telefone.java
```java
package com.ssqm.portal.model.valueobjects;

public record Telefone(String numero, boolean nacional) {

    public Telefone {
        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone deve ser informado.");
        }
        numero = numero.trim();
    }

    public boolean isCelular() {
        String digitos = CPF.somenteDigitos(numero);
        return nacional && digitos.length() == 11 && digitos.charAt(2) == '9';
    }

    public String formatado() {
        String digitos = CPF.somenteDigitos(numero);
        if (!nacional) {
            return numero;
        }
        if (digitos.length() == 11) {
            return "(" + digitos.substring(0, 2) + ") " + digitos.substring(2, 7) + "-" + digitos.substring(7, 11);
        }
        if (digitos.length() == 10) {
            return "(" + digitos.substring(0, 2) + ") " + digitos.substring(2, 6) + "-" + digitos.substring(6, 10);
        }
        return numero;
    }

    @Override
    public String toString() {
        return "Telefone[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\TituloEleitor.java
```java
package com.ssqm.portal.model.valueobjects;

import java.time.LocalDate;

public record TituloEleitor(String numero, LocalDate dataExpedicao) {

    public TituloEleitor {
        if (numero == null || dataExpedicao == null) {
            throw new IllegalArgumentException("Preencha o título de eleitor.");
        }
        numero = CPF.somenteDigitos(numero);
    }
    
    public boolean is12Digitos() {
        if (numero.length() != 12) {
            return false;
        }
        int codigoUF = Integer.parseInt(numero.substring(8, 10));
        return codigoUF >= 1 && codigoUF <= 28;
    }

    public String formatado() {
        if (numero.length() != 12) {
            return numero;
        }
        return numero.substring(0, 4) + " "
                + numero.substring(4, 8) + " "
                + numero.substring(8, 12);
    }

    @Override
    public String toString() {
        return "TituloEleitor[ dado oculto ]";
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\model\valueobjects\UnidadeReferencia.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.EscopoGestao;

public record UnidadeReferencia(EscopoGestao escopo, String unidadeId) {
}

```
