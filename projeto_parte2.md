### ./src/main/java/com/ssqm/portal/model/enums/StatusTurma.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoAproveitamentoCH.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoAvaliacao.java
```java
package com.ssqm.portal.model.enums;

public enum TipoAvaliacao {
    REGULAR,
    RECUPERACAO,
    PROVA_FINAL
}

```

### ./src/main/java/com/ssqm/portal/model/enums/TipoCampus.java
```java
package com.ssqm.portal.model.enums;

public enum TipoCampus {
    REITORIA,
    TRADICIONAL,
    AVANCADO
}

```

### ./src/main/java/com/ssqm/portal/model/enums/TipoDoc.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoDocMilitar.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoPapel.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPapel {
    DISCENTE, DOCENTE, TAE
}

```

### ./src/main/java/com/ssqm/portal/model/enums/TipoPresenca.java
```java
package com.ssqm.portal.model.enums;

public enum TipoPresenca {
    PRESENCA,
    FALTA,
    FALTA_JUSTIFICADA
}

```

### ./src/main/java/com/ssqm/portal/model/enums/TipoSetor.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoSistemaAvaliacao.java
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

### ./src/main/java/com/ssqm/portal/model/enums/TipoSolicitacaoProtocolo.java
```java
package com.ssqm.portal.model.enums;

public enum TipoSolicitacaoProtocolo {

}

```

### ./src/main/java/com/ssqm/portal/model/enums/TipoTurma.java
```java
package com.ssqm.portal.model.enums;

public enum TipoTurma {
    TEORICA,
    PRATICA
}

```

### ./src/main/java/com/ssqm/portal/model/enums/Titulacao.java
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

### ./src/main/java/com/ssqm/portal/model/enums/Turno.java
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

### ./src/main/java/com/ssqm/portal/model/enums/UF.java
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

### ./src/main/java/com/ssqm/portal/model/enums/VinculoDocente.java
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

### ./src/main/java/com/ssqm/portal/model/interfaces/Inativavel.java
```java
package com.ssqm.portal.model.interfaces;

public interface Inativavel extends StatusAtividade {
    void ativar();
    void inativar();
}

```

### ./src/main/java/com/ssqm/portal/model/interfaces/Lecionavel.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.AreaConhecimento;

public interface Lecionavel {
    String identificador();
    AreaConhecimento areaConhecimento();
}

```

### ./src/main/java/com/ssqm/portal/model/interfaces/Nota.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}

```

### ./src/main/java/com/ssqm/portal/model/interfaces/OrigemAproveitamento.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;

public sealed interface OrigemAproveitamento permits OrigemInterna, OrigemExterna {
}
```

### ./src/main/java/com/ssqm/portal/model/interfaces/PrazoIntegralizacao.java
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;

public sealed interface PrazoIntegralizacao permits PrazoAnos, PrazoPeriodos {
    boolean isEstourado(PeriodoLetivo periodoEntrada, PeriodoLetivo periodoAtual, int periodosTrancados);
}

```

### ./src/main/java/com/ssqm/portal/model/interfaces/SenhaAlteravel.java
```java
package com.ssqm.portal.model.interfaces;

public interface SenhaAlteravel {
    void alterarSenha(String novaSenhaHash);
}

```

### ./src/main/java/com/ssqm/portal/model/interfaces/StatusAtividade.java
```java
package com.ssqm.portal.model.interfaces;

public interface StatusAtividade {
    boolean isAtivo();
}

```

### ./src/main/java/com/ssqm/portal/model/valueobjects/AproveitamentoCH.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/AreaConhecimento.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Assunto.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/BlocoHorario.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/CargaHoraria.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/ConversaoConceitoNum.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/CPF.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/DadosCivis.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/DocMilitar.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Email.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Endereco.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/FaixaConceito.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/HorarioAula.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Identidade.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Ingresso.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/NotaAvaliada.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/NotaConceito.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/NotaNumerica.java
```java
package com.ssqm.portal.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;

public record NotaNumerica(BigDecimal valor) implements Nota {

    public NotaNumerica {
        Objects.requireNonNull(valor, "O valor da nota não pode ser nulo.");
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("A nota não pode ser negativa.");
        }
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/OrigemExterna.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/OrigemInterna.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Percentual.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/PeriodoLetivo.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/PrazoAnos.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/PrazoPeriodos.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/RegistroConclusao.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/RegistroPresenca.java
```java
package com.ssqm.portal.model.valueobjects;

import java.util.Objects;

import com.ssqm.portal.model.enums.TipoPresenca;

public record RegistroPresenca(int quantidadeFaltas, TipoPresenca tipo, String justificativa) {

    public RegistroPresenca {
        Objects.requireNonNull(tipo, "O tipo de presença não pode ser nulo.");

        if (quantidadeFaltas < 0) {
            throw new IllegalArgumentException("A quantidade de faltas não pode ser negativa.");
        }

        if (justificativa != null) {
            justificativa = justificativa.trim();
            if (justificativa.isEmpty()) {
                justificativa = null;
            }
        }

        if (tipo == TipoPresenca.PRESENCA) {
            if (quantidadeFaltas != 0 || justificativa != null) {
                throw new IllegalArgumentException("Presença não pode possuir faltas nem justificativa.");
            }
        } else if (tipo == TipoPresenca.FALTA) {
            if (quantidadeFaltas <= 0 || justificativa != null) {
                throw new IllegalArgumentException("Falta deve possuir quantidade positiva e não pode ter justificativa.");
            }
        } else if (tipo == TipoPresenca.FALTA_JUSTIFICADA) {
            if (quantidadeFaltas <= 0 || justificativa == null) {
                throw new IllegalArgumentException("Falta justificada exige quantidade positiva e justificativa.");
            }
        }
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/ResultadoConclusaoMatricula.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/ResultadoIntegralizacao.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/ResumoAcademico.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Siape.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/Telefone.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/TituloEleitor.java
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

### ./src/main/java/com/ssqm/portal/model/valueobjects/UnidadeReferencia.java
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.EscopoGestao;

public record UnidadeReferencia(EscopoGestao escopo, String unidadeId) {
}

```

### ./src/main/java/com/ssqm/portal/service/AutenticacaoService.java
```java
package com.ssqm.portal.service;

import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.controller.session.SnapshotSessao;
import com.ssqm.portal.dao.DAOs;
import com.ssqm.portal.exception.infrastructure.AutenticacaoException;
import com.ssqm.portal.model.dto.AlteracaoSenhaDTO;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.dto.CredenciaisLoginDTO;
import com.ssqm.portal.model.entities.*;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.enums.PerfilAcesso;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.model.enums.TipoSetor;
import com.ssqm.portal.model.valueobjects.UnidadeReferencia;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.TimeUtils;
import com.ssqm.portal.util.ValidadorSenhaUtil;

import java.time.Clock;
import java.time.LocalDate;
import java.util.*;

public class AutenticacaoService {
    private final DAOs daos;
    private final SessaoUsuario sessaoUsuario;
    private final Clock clock;


    public AutenticacaoService(DAOs daos, SessaoUsuario sessaoUsuario, Clock clock) {
        if (daos == null) {
            throw new IllegalArgumentException("objeto DAOs não pode ser null.");
        }

        if (sessaoUsuario == null) {
            throw new IllegalArgumentException("objeto SessaoUsuario não pode ser null.");
        }

        if (clock == null) {
            throw new IllegalArgumentException("objeto Clock não pode ser null.");
        }

        this.daos = daos;
        this.sessaoUsuario = sessaoUsuario;
        this.clock = clock;
    }

    public SnapshotSessao autenticar(CredenciaisLoginDTO credenciais) {
        if (credenciais == null) {
            throw new IllegalArgumentException("As credenciais não podem ser nulas.");
        }

        char[] copiaDaSenha = credenciais.senha().clone();
        try {
            Usuario usuario = buscarUsuarioPorIdentificador(credenciais.identificador()).orElseThrow(() -> new AutenticacaoException("Identificador ou senha inválidos."));

            if (!SecurityUtil.verificarSenha(copiaDaSenha, usuario.getSenhaHash())) {
                throw new AutenticacaoException("Identificador ou senha inválidos.");
            }

            if (!usuario.isAtivo()) {
                throw new AutenticacaoException("Cadastro inativo. Procure a Secretaria para mais informações.");
            }

            List<ContextoAcessoDTO> contextos = encontrarContextos(usuario);
            if (contextos.isEmpty()) {
                throw new AutenticacaoException("Nenhum vínculo encontrado para esse usuário.");
            }

            String nomeExibicao = usuario.getNomeExibir();

            this.sessaoUsuario.iniciarSessaoAutenticada(usuario.getCpf(), nomeExibicao, usuario.isTrocaSenhaPendente(), contextos);

            return this.sessaoUsuario.getSnapshotSessao();
        } finally {
            SecurityUtil.limparSenha(copiaDaSenha);
            credenciais.limparSenha();
        }
    }

    public ContextoAcessoDTO selecionarContexto(ContextoAcessoDTO escolhido) {
        if (escolhido == null) {
            throw new IllegalArgumentException("Contexto escolhido inválido.");
        }

        try {
            sessaoUsuario.selecionarContexto(escolhido);
            return escolhido;
        } catch (IllegalArgumentException e) {
            throw new AutenticacaoException("O contexto escolhido não é compatível com o usuário autenticado.", e);
        }
    }

    public List<ContextoAcessoDTO> selecionarTrocaContexto() {
        try {
            sessaoUsuario.reabrirSelecaoContexto();
            return sessaoUsuario.getSnapshotSessao().contextosDisponiveis();
        } catch (IllegalArgumentException e) {
            throw new AutenticacaoException(e.getMessage(), e);
        }
    }

    public SnapshotSessao alterarSenha(AlteracaoSenhaDTO alteracaoSenhaDTO) {
        if (alteracaoSenhaDTO == null) {
            throw new IllegalArgumentException("O objeto de alteração não pode ser null.");
        }

        SnapshotSessao snapshotSessao = sessaoUsuario.getSnapshotSessao();
        if (snapshotSessao.estado() == EstadoSessao.DESLOGADO) {
            throw new AutenticacaoException("É necessário estar autenticado para trocar a senha.");
        }

        if (!alteracaoSenhaDTO.usuarioCpf().equals(snapshotSessao.usuarioCpf())) {
            throw new AutenticacaoException("Não é permitido alterar senha de outro usuário.");
        }

        char[] senhaAtualCopia = alteracaoSenhaDTO.senhaAtual().clone();
        char[] novaSenhaCopia = alteracaoSenhaDTO.novaSenha().clone();

        try {
            if (Arrays.equals(senhaAtualCopia, novaSenhaCopia)) {
                throw new AutenticacaoException("A nova senha deve ser diferente da atual.");
            }

            Usuario usuario = daos.usuarios().buscarPorCpf(alteracaoSenhaDTO.usuarioCpf().numero()).orElseThrow(() -> new AutenticacaoException("Usuário não encontrado."));

            if (!usuario.isAtivo()) {
                throw new AutenticacaoException("Não é possível alterar a senha de uma conta inativa.");
            }

            if (!SecurityUtil.verificarSenha(senhaAtualCopia, usuario.getSenhaHash())) {
                throw new AutenticacaoException("Senha atual incorreta.");
            }

            try {
                ValidadorSenhaUtil.validar(novaSenhaCopia);
            } catch (IllegalArgumentException e) {
                throw new AutenticacaoException(e.getMessage());
            }

            String novoHash = SecurityUtil.gerarHash(novaSenhaCopia);
            usuario.alterarSenha(novoHash);
            usuario.setTrocaSenhaPendente(false);
            daos.usuarios().atualizar(usuario);

            if (snapshotSessao.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
                sessaoUsuario.concluirTrocaSenhaObrigatoria();
            }

            return sessaoUsuario.getSnapshotSessao();
        } finally {
            SecurityUtil.limparSenha(senhaAtualCopia, novaSenhaCopia);
            alteracaoSenhaDTO.limparSenhas();
        }
    }

    public void encerrarSessao() {
        sessaoUsuario.encerrar();
    }

    private Optional<Usuario> buscarUsuarioPorIdentificador(String identificador) {
        String limpo = identificador.trim();
        if (limpo.contains("@")) {
            return daos.usuarios().buscarPorEmail(limpo);
        }

        String digitos = limpo.replaceAll("\\D", "");
        if (digitos.length() != 11) {
            return Optional.empty();
        }

        try {
            return daos.usuarios().buscarPorCpf(digitos);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    private List<ContextoAcessoDTO> encontrarContextos(Usuario usuario) {
        List<PapelInstitucional> papeis = daos.papeis().listarPorUsuario(usuario.getCpf().numero());
        List<MandatoGestao> mandatos = daos.mandatos().listarTodos();
        LocalDate dataAtual = TimeUtils.hoje(clock);

        Set<ContextoAcessoDTO> contextosUnicos = new LinkedHashSet<>();

        for (PapelInstitucional papel: papeis) {
            if (!isPapelAtivo(papel)) {
                continue;
            }

            if (papel instanceof Servidor servidor) {
                adicionarContextosMandatosVigentes(servidor, mandatos, dataAtual, contextosUnicos);
            }

            contextosUnicos.add(converterParaContextoBase(papel));
        }

        return List.copyOf(contextosUnicos);
    }

    private void adicionarContextosMandatosVigentes(Servidor servidor, List<MandatoGestao> mandatos, LocalDate dataAtual, Set<ContextoAcessoDTO> contextosUnicos) {
        TipoPapel tipo = (servidor instanceof Docente) ? TipoPapel.DOCENTE : TipoPapel.TAE;
        String siape = servidor.getMatriculaSiape().valor();

        for (MandatoGestao mandato: mandatos) {
            if (!servidor.getId().equals(mandato.getServidorId()) || !mandato.isVigente(dataAtual)) {
                continue;
            }

            FuncaoGestao funcao = mandato.getFuncao();
            if (funcao.isSomenteDocente() && !(servidor instanceof Docente)) {
                continue;
            }

            if (mandato.getUnidade() == null || funcao.getEscopo() != mandato.getUnidade().escopo()) {
                throw new IllegalStateException("O escopo da unidade do mandato " + mandato.getId() + " não corresponde à função: " + funcao);
            }

            PerfilAcesso perfil = converterFuncaoParaPerfil(funcao, mandato.getUnidade());
            UnidadeResolvida unidade = resolverUnidadePorReferencia(mandato.getUnidade());
            String rotulo = formatarRotuloContexto(tipo, perfil, siape, unidade.nome()) + "-" + funcao.getDescricao();

            contextosUnicos.add(new ContextoAcessoDTO(servidor.getId(), tipo, perfil, unidade.id(), unidade.nome(), rotulo));
        }
    }

    private PerfilAcesso converterFuncaoParaPerfil(FuncaoGestao funcao, UnidadeReferencia unidade) {
        return switch (funcao) {
            case COORDENADOR_CURSO, VICE_COORDENADOR_CURSO -> PerfilAcesso.COORDENADOR_CURSO;
            case CHEFE_SETOR -> {
                Setor setor = daos.setores().buscarPorId(unidade.unidadeId()).orElseThrow(() -> new IllegalStateException("Setor " + unidade.unidadeId() + " não encontrado para o mandato."));
                // Só para retornar o valor entre as chaves desse tipo de switch
                yield (setor.getTipoSetor() ==  TipoSetor.RECURSOS_HUMANOS) ? PerfilAcesso.ADMIN_RH : PerfilAcesso.ADMIN_ACADEMICO;
            }
            case CHEFE_DEPARTAMENTO, DIRETOR_ENSINO -> PerfilAcesso.ADMIN_ACADEMICO;
            case REITOR, PRO_REITOR, DIRETOR_GERAL -> PerfilAcesso.GESTOR_INSTITUCIONAL;
        };
    }

    private UnidadeResolvida resolverUnidadePorReferencia(UnidadeReferencia referencia) {
        if (referencia == null || referencia.escopo() == null || referencia.unidadeId() == null || referencia.unidadeId().isBlank()) {
            throw new IllegalStateException("Referência da unidade incompleta.");
        }

        String id = referencia.unidadeId().trim();
        return switch (referencia.escopo()) {
            case REITORIA -> {
                Campus reitoria = null;
                Optional<Campus> reitoriaOptional = daos.campi().buscarPorId(id);

                if (reitoriaOptional.isPresent() && reitoriaOptional.get().isReitoria()) {
                    reitoria = reitoriaOptional.get();
                } else {
                    for (Campus c: daos.campi().listarTodos()) {
                        if (c.isReitoria()) {
                            reitoria = c;
                            break;
                        }
                    }
                }

                if (reitoria == null) {
                    throw new IllegalStateException("Não foi encontrada uma unidade de Reitoria com o id: " + id);
                }

                yield new UnidadeResolvida(reitoria.getId(), reitoria.getNome());
            }
            case CAMPUS -> {
                Optional<Campus> campus = daos.campi().buscarPorId(id);

                if (campus.isPresent()) {
                    yield new UnidadeResolvida(campus.get().getId(), campus.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Campus com o id: " + id);
            }
            case SETOR -> {
                Optional<Setor> setor = daos.setores().buscarPorId(id);

                if (setor.isPresent()) {
                    yield new UnidadeResolvida(setor.get().getId(), setor.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Setor com o id: " + id);
            }
            case DEPARTAMENTO -> {
                Optional<Departamento> departamento = daos.departamentos().buscarPorId(id);

                if (departamento.isPresent()) {
                    yield new UnidadeResolvida(departamento.get().getId(), departamento.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Departamento com o id: " + id);
            }
            case CURSO -> {
                Optional<Curso> curso = daos.cursos().buscarPorId(id);

                if (curso.isPresent()) {
                    yield new UnidadeResolvida(curso.get().getId(), curso.get().getNome());
                }

                throw new IllegalStateException("Não foi encontrada uma unidade de Curso com o id: " + id);
            }
        };
    }

    private ContextoAcessoDTO converterParaContextoBase(PapelInstitucional papel) {
        PerfilAcesso perfilAcesso = papel.getPerfilAcesso();

        switch (papel) {
            case Discente discente -> {
                UnidadeResolvida unidade = resolverUnidadeDiscente(discente);
                String rotulo = formatarRotuloContexto(TipoPapel.DISCENTE, perfilAcesso, discente.getId(), unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.DISCENTE, perfilAcesso, unidade.id(), unidade.nome(), rotulo);
            }

            case Docente docente -> {
                UnidadeResolvida unidade = resolverUnidadeDocente(docente);
                String rotulo = formatarRotuloContexto(TipoPapel.DOCENTE, perfilAcesso, docente.getMatriculaSiape().valor(), unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.DOCENTE, perfilAcesso, unidade.id(), unidade.nome(), rotulo);
            }

            case TAE tae -> {
                UnidadeResolvida unidade = resolverUnidadeTAE(tae);
                String rotulo = formatarRotuloContexto(TipoPapel.TAE, perfilAcesso, tae.getMatriculaSiape().valor(), unidade.nome());
                return new ContextoAcessoDTO(papel.getId(), TipoPapel.TAE, perfilAcesso, unidade.id(), unidade.nome(), rotulo);
            }

            default -> {
                throw new IllegalArgumentException("Instância de PapelInstitucional inválida: " + papel.getClass().getName());
            }
        }
    }



    private String formatarRotuloContexto(TipoPapel tipoPapel, PerfilAcesso perfilAcesso, String id, String nome) {
        return switch (tipoPapel) {
            case DISCENTE -> "Discente (" + id + ") / " + nome;
            case DOCENTE -> "Docente [SIAPE " + id + "] / " + nome;
            case TAE -> "TAE [SIAPE " + id + ", " + perfilAcesso.name() + "] / " + nome;
        };
    }

    private UnidadeResolvida resolverUnidadeDiscente(Discente discente) {
        String matrizId = discente.getMatrizCurricularId();
        Optional<MatrizCurricular> matrizOptional = daos.matrizes().buscarPorId(matrizId);

        if (matrizOptional.isPresent()) {
            String cursoId = matrizOptional.get().getCursoId();
            Optional<Curso> cursoOptional = daos.cursos().buscarPorId(cursoId);

            if (cursoOptional.isPresent()) {
                return new UnidadeResolvida(cursoOptional.get().getId(), cursoOptional.get().getNome());
            }
            return new UnidadeResolvida(cursoId, "Curso: " + cursoId);
        }

        throw new IllegalStateException("Matriz curricular " + matrizId + " sem curso.");
    }

    private UnidadeResolvida resolverUnidadeDocente(Docente docente) {
        String departamentoId = docente.getDepartamentoId();

        if (departamentoId != null && !departamentoId.isBlank()) {
            Optional<Departamento> departamentoOptional = daos.departamentos().buscarPorId(departamentoId);

            if (departamentoOptional.isPresent()) {
                return new UnidadeResolvida(departamentoOptional.get().getId(), departamentoOptional.get().getNome());
            }

            throw new IllegalStateException("Departamento " + departamentoId + " desconhecido referenciado pro docente.");
        }
        return new UnidadeResolvida("INSTITUIÇÂO", "Corpo Docente Institucional");
    }

    private UnidadeResolvida resolverUnidadeTAE(TAE tae) {
        if (tae.getCursoVinculadoId().isPresent()) {
            Optional<Curso> cursoOptional = daos.cursos().buscarPorId(tae.getCursoVinculadoId().get());

            if (cursoOptional.isPresent()) {
                return new UnidadeResolvida(cursoOptional.get().getId(), cursoOptional.get().getNome());
            }
        }

        String setorId = tae.getSetorId();

        if (setorId != null && !setorId.isBlank()) {
            Optional<Setor> setorOptional = daos.setores().buscarPorId(setorId);
            if (setorOptional.isPresent()) {
                return new UnidadeResolvida(setorOptional.get().getId(), setorOptional.get().getNome());
            }
        }

        return new UnidadeResolvida("INSTITUIÇÃO", "Administração Institucional");
    }

    private boolean isPapelAtivo(PapelInstitucional papel) {
        return switch (papel) {
            case Discente discente -> discente.isAtivo();
            case Docente docente -> docente.isAtivo();
            case TAE tae -> tae.isAtivo();
            default -> true;
        };
    }
}

```

### ./src/main/java/com/ssqm/portal/service/AutorizacaoService.java
```java
package com.ssqm.portal.service;

import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;

public class AutorizacaoService {
    private final SessaoUsuario sessaoUsuario;

    public AutorizacaoService(SessaoUsuario sessaoUsuario) {
        if (sessaoUsuario == null) {
            throw new IllegalArgumentException("SessaoUsuario não pode ser nula.");
        }
        this.sessaoUsuario = sessaoUsuario;
    }

    public void exigirSessaoAtiva() {
        if (sessaoUsuario.getSnapshotSessao().estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("É necessário estar autenticado para realizar esta operação.");
        }
    }
}
```

### ./src/main/java/com/ssqm/portal/service/DisciplinaService.java
```java
package com.ssqm.portal.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;

public class DisciplinaService {

    private final DisciplinaDAO disciplinaDAO;
    private final DepartamentoDAO departamentoDAO;
    private final AutorizacaoService autorizacaoService;

    public DisciplinaService( DisciplinaDAO disciplinaDAO,DepartamentoDAO departamentoDAO, 
        AutorizacaoService autorizacaoService) {

        if (disciplinaDAO == null || departamentoDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o serviço de autorização devem ser informados.");
        }
        this.disciplinaDAO = disciplinaDAO;
        this.departamentoDAO = departamentoDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Disciplina cadastrarDisciplina(
            String codigo,
            String nome,
            String departamentoId,
            AreaConhecimento area,
            int creditos,
            Duration cargaHoraria,
            String ementaResumo,
            TipoSistemaAvaliacao sistemaAvaliacao) {
        autorizacaoService.exigirSessaoAtiva();
        
        if (departamentoId == null || departamentoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O departamento deve ser informado.");
        }
        Optional<Departamento> departamentoResultado = departamentoDAO.buscarPorId(departamentoId.trim());
        
        if (!departamentoResultado.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        if (!departamentoResultado.get().isAtivo()) {
            throw new IllegalArgumentException("Não é possível cadastrar disciplina em departamento inativo.");
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        if (disciplinaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Já existe uma disciplina com esse código.");
        }

        Disciplina disciplina = new Disciplina(codigo, nome, departamentoId, area, creditos,
            cargaHoraria, ementaResumo, sistemaAvaliacao);
        disciplinaDAO.salvar(disciplina);
        return disciplina;
    }

    public void atualizarEmenta(String codigo, String novaEmentaResumo) {
        autorizacaoService.exigirSessaoAtiva();

        if (novaEmentaResumo == null) {
            throw new IllegalArgumentException("A ementa deve ser informada.");
        }

        Disciplina atual = obterDisciplina(codigo);
        Disciplina atualizada = Disciplina.recriar(
                atual.getId(),
                atual.isAtivo(),
                atual.getNome(),
                atual.getDepartamentoId(),
                atual.getArea(),
                atual.getCreditos(),
                atual.getCargaHoraria(),
                novaEmentaResumo,
                atual.getAssuntos(),
                atual.getSistemaAvaliacao());

        disciplinaDAO.atualizar(atualizada);
    }

    public void adicionarAssunto(String codigo, Assunto assunto) {
        autorizacaoService.exigirSessaoAtiva();

        if (assunto == null) {
            throw new IllegalArgumentException("O assunto deve ser informado.");
        }
        Disciplina disciplina = obterDisciplina(codigo);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível alterar a ementa de disciplina inativa.");
        }
        disciplina.addAssunto(assunto);
        disciplinaDAO.atualizar(disciplina);
    }

    public void inativarDisciplina(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);

        if (disciplina.isAtivo()) {
            disciplina.inativar();
            disciplinaDAO.atualizar(disciplina);
        }
    }

    public String obterEmenta(String codigo) {
        autorizacaoService.exigirSessaoAtiva();
        Disciplina disciplina = obterDisciplina(codigo);
        return disciplina.getEmentaResumo();
    }

    public List<Disciplina> listarCatalogo() {
        autorizacaoService.exigirSessaoAtiva();
        List<Disciplina> catalogo = disciplinaDAO.listarAtivas();
        return new ArrayList<>(catalogo);
    }

    private Disciplina obterDisciplina(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da disciplina deve ser informado.");
        }
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(codigo.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + codigo);
        }
        return resultado.get();
    }
}

```

### ./src/main/java/com/ssqm/portal/service/EstruturaAcademicaService.java
```java
package com.ssqm.portal.service;

import java.time.Period;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.model.entities.Campus;
import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.Curso;
import com.ssqm.portal.model.entities.Departamento;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.GrafoDisciplinas;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.enums.ModalidadeCurso;
import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.NivelEnsino;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.enums.TipoCampus;
import com.ssqm.portal.model.enums.Turno;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class EstruturaAcademicaService {

    private final CampusDAO campusDAO;
    private final DepartamentoDAO departamentoDAO;
    private final CursoDAO cursoDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final AutorizacaoService autorizacaoService;

    public EstruturaAcademicaService(
            CampusDAO campusDAO,
            DepartamentoDAO departamentoDAO,
            CursoDAO cursoDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            DisciplinaDAO disciplinaDAO,
            AutorizacaoService autorizacaoService) {

        if (campusDAO == null || departamentoDAO == null || cursoDAO == null
            || matrizCurricularDAO == null || disciplinaDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Todas as dependências da estrutura acadêmica devem ser informadas.");
        }
        this.campusDAO = campusDAO;
        this.departamentoDAO = departamentoDAO;
        this.cursoDAO = cursoDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Campus cadastrarCampus(String codigo, String nome, TipoCampus tipo, String campusPaiId, Endereco endereco) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(codigo, "O código do campus");

        if (campusPaiId != null && !campusPaiId.trim().isEmpty()) {
            Campus campusPai = obterCampus(campusPaiId);
            if (!campusPai.isAtivo()) {
                throw new IllegalArgumentException("O campus de referência está inativo.");
            }
        }

        Campus campus = new Campus(codigo, nome, tipo, campusPaiId, endereco);

        if (campusDAO.buscarPorId(campus.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um campus com esse código.");
        }
        campusDAO.salvar(campus);
        return campus;
    }

    public Departamento cadastrarDepartamento(String codigo, String nome, Set<AreaConhecimento> areas, String campusId) {
        autorizacaoService.exigirSessaoAtiva();
        Campus campus = obterCampus(campusId);

        if (!campus.isAtivo()) {
            throw new IllegalArgumentException("Não é possível cadastrar departamento em campus inativo.");
        }

        Departamento departamento = new Departamento(codigo, nome, areas, campus.getId());

        if (departamentoDAO.buscarPorId(departamento.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um departamento com esse código nesse campus.");
        }
        departamentoDAO.salvar(departamento);
        return departamento;
    }

    public Curso cadastrarCurso(
            String codigo,
            String nome,
            Turno turno,
            NivelEnsino ensino,
            PeriodoLetivo periodoInicial,
            ModalidadeCurso modalidade,
            String campusId,
            String departamentoId) {

        autorizacaoService.exigirSessaoAtiva();
        Campus campus = obterCampus(campusId);

        if (!campus.isAtivo()) {
            throw new IllegalArgumentException("Não é possível cadastrar curso em campus inativo.");
        }

        if (departamentoId != null && !departamentoId.trim().isEmpty()) {
            Departamento departamento = obterDepartamento(departamentoId);
            if (!departamento.isAtivo()) {
                throw new IllegalArgumentException("O departamento informado está inativo.");
            }
            if (!departamento.getCampusId().equals(campus.getId())) {
                throw new IllegalArgumentException("O departamento informado não pertence ao campus do curso.");
            }
        }

        Curso curso = new Curso(codigo, nome, turno, ensino, periodoInicial, modalidade,campus.getId(), departamentoId);

        if (cursoDAO.buscarPorId(curso.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe um curso com esse código nesse campus.");
        }
        cursoDAO.salvar(curso);
        return curso;
    }

    public MatrizCurricular criarMatrizCurricular(
            String matrizId,
            String cursoId,
            PeriodoLetivo vigenciaInicial,
            boolean exigeTCC,
            RegimeEnsino regime,
            Periodicidade periodicidade,
            CargaHoraria exigenciaCH,
            PrazoIntegralizacao prazoMaximo,
            Period duracaoPadrao) {

        autorizacaoService.exigirSessaoAtiva();
        validarTexto(matrizId, "O identificador da matriz");

        if (vigenciaInicial == null || regime == null || periodicidade == null
            || exigenciaCH == null || prazoMaximo == null || duracaoPadrao == null) {
            throw new IllegalArgumentException("Os dados obrigatórios da matriz curricular devem ser informados.");
        }
        Curso curso = obterCurso(cursoId);

        if (!curso.isAtivo()) {
            throw new IllegalArgumentException("Não é possível criar matriz para curso inativo.");
        }

        if (matrizCurricularDAO.buscarPorId(matrizId).isPresent()) {
            throw new IllegalArgumentException("Já existe uma matriz com esse identificador.");
        }

        MatrizCurricular matriz = new MatrizCurricular(
                matrizId, curso.getId(), vigenciaInicial, new GrafoDisciplinas(), exigeTCC,
                regime, periodicidade, exigenciaCH, prazoMaximo, duracaoPadrao, true);
                
        matrizCurricularDAO.salvar(matriz);
        return matriz;
    }

    public void adicionarComponenteNaMatriz(String matrizId, String disciplinaId, NaturezaDisciplina natureza, int periodoOtimo) {
        autorizacaoService.exigirSessaoAtiva();
        MatrizCurricular matriz = obterMatriz(matrizId);

        if (!matriz.isAtivo()) {
            throw new IllegalArgumentException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível adicionar disciplina inativa à matriz.");
        }
        matriz.addComponente(disciplina.getId(), natureza, periodoOtimo);
        matrizCurricularDAO.atualizar(matriz);
    }

    public void vincularPreRequisito(String matrizId, String disciplinaId, String preRequisitoId) {
        autorizacaoService.exigirSessaoAtiva();
        MatrizCurricular matriz = obterMatriz(matrizId);

        if (!matriz.isAtivo()) {
            throw new IllegalArgumentException("Não é possível alterar uma matriz curricular inativa.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);
        Disciplina preRequisito = obterDisciplina(preRequisitoId);

        if (!disciplina.isAtivo() || !preRequisito.isAtivo()) {
            throw new IllegalArgumentException("A disciplina e o pré-requisito devem estar ativos.");
        }

        Optional<CompCurricular> componente = matriz.buscarComponente(disciplina.getCodigo());
        Optional<CompCurricular> requisito = matriz.buscarComponente(preRequisito.getCodigo());

        if (!componente.isPresent() || !requisito.isPresent()) {
            throw new IllegalArgumentException("A disciplina e seu pré-requisito devem estar na mesma matriz.");
        }

        matriz.addPreRequisito(componente.get(), requisito.get());
        matrizCurricularDAO.atualizar(matriz);
    }

    private Campus obterCampus(String campusId) {

        validarTexto(campusId, "O identificador do campus");
        Optional<Campus> resultado = campusDAO.buscarPorId(campusId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Campus não encontrado: " + campusId);
        }
        return resultado.get();
    }

    private Departamento obterDepartamento(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");
        Optional<Departamento> resultado = departamentoDAO.buscarPorId(departamentoId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }
        return resultado.get();
    }

    private Curso obterCurso(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");
        Optional<Curso> resultado = cursoDAO.buscarPorId(cursoId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Curso não encontrado: " + cursoId);
        }
        return resultado.get();
    }

    private MatrizCurricular obterMatriz(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz");
        Optional<MatrizCurricular> resultado = matrizCurricularDAO.buscarPorId(matrizId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId);
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        validarTexto(disciplinaId, "O código da disciplina");
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorCodigo(disciplinaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada: " + disciplinaId);
        }
        return resultado.get();
    }

    private void validarTexto(String valor, String campo) {
        
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/service/MatriculaService.java
```java
package com.ssqm.portal.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.DiarioAvaliacoesDAO;
import com.ssqm.portal.dao.interfaces.MatriculaDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.RegrasInstitucionaisDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoConceito;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoFinal;
import com.ssqm.portal.model.domainservices.AvaliadorResultadoNumerico;
import com.ssqm.portal.model.domainservices.CalculadoraMedia;
import com.ssqm.portal.model.domainservices.CalculadoraMediaCon;
import com.ssqm.portal.model.domainservices.CalculadoraMediaNum;
import com.ssqm.portal.model.entities.Avaliacao;
import com.ssqm.portal.model.entities.CompCurricular;
import com.ssqm.portal.model.entities.DiarioAvaliacoes;
import com.ssqm.portal.model.entities.Discente;
import com.ssqm.portal.model.entities.MatriculaTurma;
import com.ssqm.portal.model.entities.MatrizCurricular;
import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.entities.RegrasInstitucionais;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.DesfechoMatricula;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.SituacaoMatriculaTurma;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoAvaliacao;
import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Nota;
import com.ssqm.portal.model.valueobjects.NotaNumerica;
import com.ssqm.portal.model.valueobjects.Percentual;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.RegistroPresenca;
import com.ssqm.portal.model.valueobjects.ResultadoConclusaoMatricula;

public class MatriculaService {

    private final MatriculaDAO matriculaDAO;
    private final TurmaDAO turmaDAO;
    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final PresencaDAO presencaDAO;
    private final DiarioAvaliacoesDAO diarioAvaliacoesDAO;
    private final RegrasInstitucionaisDAO regrasInstitucionaisDAO;
    private final AutorizacaoService autorizacaoService;
    private final Clock clock;

    public MatriculaService(
            MatriculaDAO matriculaDAO,
            TurmaDAO turmaDAO,
            PapelInstitucionalDAO papelInstitucionalDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            PresencaDAO presencaDAO,
            DiarioAvaliacoesDAO diarioAvaliacoesDAO,
            RegrasInstitucionaisDAO regrasInstitucionaisDAO,
            AutorizacaoService autorizacaoService,
            Clock clock) {

        if (matriculaDAO == null || turmaDAO == null || papelInstitucionalDAO == null
            || matrizCurricularDAO == null || presencaDAO == null || diarioAvaliacoesDAO == null
            || regrasInstitucionaisDAO == null || autorizacaoService == null || clock == null) {
            throw new IllegalArgumentException("Todas as dependências do MatriculaService devem ser informadas.");
        }

        this.matriculaDAO = matriculaDAO;
        this.turmaDAO = turmaDAO;
        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.presencaDAO = presencaDAO;
        this.diarioAvaliacoesDAO = diarioAvaliacoesDAO;
        this.regrasInstitucionaisDAO = regrasInstitucionaisDAO;
        this.autorizacaoService = autorizacaoService;
        this.clock = clock;
    }

    public MatriculaTurma matricularDiscente(String discenteId, String turmaId) {
        List<String> turmas = new ArrayList<>();
        turmas.add(turmaId);
        return matricularDiscenteEmTurmas(discenteId, turmas).get(0);
    }

    public List<MatriculaTurma> matricularDiscenteEmTurmas(String discenteId, List<String> turmasIds) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(discenteId, "O identificador do discente");

        if (turmasIds == null || turmasIds.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos uma turma para a matrícula.");
        }

        Discente discente = obterDiscente(discenteId);
        if (!discente.isAtivo()) {
            throw new IllegalStateException("O discente não possui vínculo ativo.");
        }

        MatrizCurricular matriz = obterMatriz(discente.getMatrizCurricularId());
        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular do discente está inativa.");
        }

        List<MatriculaTurma> historico = matriculaDAO.listarPorDiscente(discente.getId());
        List<Turma> turmasSelecionadas = new ArrayList<>();
        List<CompCurricular> componentesSelecionados = new ArrayList<>();
        List<MatriculaTurma> novasMatriculas = new ArrayList<>();
        Set<String> idsTurmas = new HashSet<>();
        Set<String> disciplinasSelecionadas = new HashSet<>();

        for (String turmaId : turmasIds) {
            validarTexto(turmaId, "O identificador da turma");
            if (!idsTurmas.add(turmaId.trim())) {
                throw new IllegalArgumentException("A mesma turma foi informada mais de uma vez.");
            }

            Turma turma = obterTurma(turmaId);
            if (turma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.TEORICA) {
                throw new IllegalArgumentException("A matrícula deve ser feita na turma teórica. A turma prática é vinculada depois.");
            }
            if (turma.getStatus() == StatusTurma.CANCELADA || turma.getStatus() == StatusTurma.CONCLUIDA) {
                throw new IllegalStateException("Não é possível realizar matrícula em uma turma encerrada ou cancelada.");
            }
            if (!turma.temVaga()) {
                throw new IllegalStateException("A turma não possui vagas disponíveis.");
            }
            if (matriculaDAO.buscarPorDiscenteETurma(discente.getId(), turma.getId()).isPresent()) {
                throw new IllegalStateException("O discente já possui matrícula nessa turma.");
            }
            if (!disciplinasSelecionadas.add(turma.getDisciplinaId())) {
                throw new IllegalArgumentException("Não é possível matricular o discente em duas turmas da mesma disciplina neste conjunto.");
            }

            Optional<CompCurricular> componenteEncontrado = matriz.buscarComponente(turma.getDisciplinaId());
            if (componenteEncontrado.isEmpty()) {
                throw new IllegalStateException("A disciplina da turma não pertence à matriz curricular do discente.");
            }

            CompCurricular componente = componenteEncontrado.get();
            validarPreRequisitos(discente, matriz, componente);
            DiarioAvaliacoes diario = obterDiario(turma.getId());

            MatriculaTurma matricula = new MatriculaTurma(
                    discente.getId(), turma.getId(), diario.getSistemaAvaliacao());
            matricula.confirmarMatricula();

            turmasSelecionadas.add(turma);
            componentesSelecionados.add(componente);
            novasMatriculas.add(matricula);
        }

        validarCoRequisitos(matriz, turmasSelecionadas, componentesSelecionados, historico);

        List<Turma> vagasAtualizadas = new ArrayList<>();
        List<MatriculaTurma> matriculasSalvas = new ArrayList<>();

        try {
            for (Turma turma : turmasSelecionadas) {
                turma.reservarVaga();
                turmaDAO.atualizar(turma);
                vagasAtualizadas.add(turma);
            }

            for (MatriculaTurma matricula : novasMatriculas) {
                matriculaDAO.salvar(matricula);
                matriculasSalvas.add(matricula);
            }
        } catch (RuntimeException e) {
            for (MatriculaTurma matricula : matriculasSalvas) {
                try {
                    matriculaDAO.deletar(matricula.getId());
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            for (Turma turma : vagasAtualizadas) {
                try {
                    turma.liberarVaga();
                    turmaDAO.atualizar(turma);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            throw e;
        }

        return List.copyOf(novasMatriculas);
    }

    public void vincularSubTurmaPratica(String matriculaId, String subTurmaId) {
        autorizacaoService.exigirSessaoAtiva();
        MatriculaTurma matricula = obterMatricula(matriculaId);

        if (!matricula.ocupaVaga()) {
            throw new IllegalStateException("A matrícula não está ativa para receber uma subturma prática.");
        }
        if (matricula.getSubTurmaId().isPresent()) {
            throw new IllegalStateException("A matrícula já possui uma subturma prática vinculada.");
        }

        Turma turmaTeorica = obterTurma(matricula.getTurmaId());
        Turma subturma = obterTurma(subTurmaId);
        if (turmaTeorica.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.TEORICA
                || subturma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.PRATICA
                || subturma.getTurmaPaiId().isEmpty()
                || !subturma.getTurmaPaiId().get().equals(turmaTeorica.getId())) {
            throw new IllegalArgumentException("A subturma prática não pertence à turma teórica da matrícula.");
        }
        if (!turmaTeorica.getDisciplinaId().equals(subturma.getDisciplinaId())
                || !turmaTeorica.getPeriodo().equals(subturma.getPeriodo())) {
            throw new IllegalArgumentException("A subturma deve ter a mesma disciplina e período da turma teórica.");
        }
        if (subturma.getStatus() == StatusTurma.CANCELADA || subturma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A subturma prática está encerrada ou cancelada.");
        }
        if (!subturma.temVaga()) {
            throw new IllegalStateException("A subturma prática não possui vagas disponíveis.");
        }

        subturma.reservarVaga();
        turmaDAO.atualizar(subturma);
        matricula.alterarSubTurma(subturma.getId());
        try {
            matriculaDAO.atualizar(matricula);
        } catch (RuntimeException e) {
            try {
                subturma.liberarVaga();
                turmaDAO.atualizar(subturma);
            } catch (RuntimeException erroRollback) {
                e.addSuppressed(erroRollback);
            }
            throw e;
        }
    }

    public void trancarMatricula(String matriculaId) {
        autorizacaoService.exigirSessaoAtiva();
        MatriculaTurma matricula = obterMatricula(matriculaId);

        if (!matricula.ocupaVaga()) {
            throw new IllegalStateException("A matrícula não ocupa uma vaga e não pode ser trancada.");
        }

        List<Turma> turmasLiberadas = new ArrayList<>();
        Turma turma = obterTurma(matricula.getTurmaId());

        Optional<String> subTurmaId = matricula.getSubTurmaId();
        Turma subTurma = null;
        if (subTurmaId.isPresent()) {
            subTurma = obterTurma(subTurmaId.get());
            if (subTurma.getTipoTurma() != com.ssqm.portal.model.enums.TipoTurma.PRATICA
                    || subTurma.getTurmaPaiId().isEmpty()
                    || !subTurma.getTurmaPaiId().get().equals(turma.getId())) {
                throw new IllegalStateException("A subturma vinculada à matrícula está inconsistente.");
            }
        }

        turma.liberarVaga();
        turmaDAO.atualizar(turma);
        turmasLiberadas.add(turma);

        if (subTurma != null) {
            subTurma.liberarVaga();
            try {
                turmaDAO.atualizar(subTurma);
                turmasLiberadas.add(subTurma);
            } catch (RuntimeException e) {
                try {
                    turma.reservarVaga();
                    turmaDAO.atualizar(turma);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
                throw e;
            }
        }

        matricula.trancar();
        try {
            matriculaDAO.atualizar(matricula);
        } catch (RuntimeException e) {
            for (Turma turmaLiberada : turmasLiberadas) {
                try {
                    turmaLiberada.reservarVaga();
                    turmaDAO.atualizar(turmaLiberada);
                } catch (RuntimeException erroRollback) {
                    e.addSuppressed(erroRollback);
                }
            }
            throw e;
        }
    }

    public void lancarNotas(String matriculaId, String avaliacaoId, Nota nota) {
        autorizacaoService.exigirSessaoAtiva();

        validarTexto(matriculaId, "O identificador da matrícula");
        validarTexto(avaliacaoId, "O identificador da avaliação");

        if (nota == null) {
            throw new IllegalArgumentException("A nota deve ser informada.");
        }

        MatriculaTurma matricula = obterMatricula(matriculaId);
        if (!matricula.getSituacao().isPermiteLancamento()) {
            throw new IllegalStateException("A situação atual da matrícula não permite lançamento de notas.");
        }

        DiarioAvaliacoes diario = obterDiario(matricula.getTurmaId());

        if (!diario.possuiAvaliacao(avaliacaoId)) {
            throw new IllegalArgumentException("A avaliação informada não pertence ao diário da turma.");
        }
        if (!diario.getSistemaAvaliacao().compativelCom(nota)) {
            throw new IllegalArgumentException("A nota não é compatível com o sistema de avaliação da turma.");
        }
        if (nota instanceof NotaNumerica) {
            RegrasInstitucionais regras = obterRegrasInstitucionais();
            NotaNumerica notaNumerica = (NotaNumerica) nota;
            if (notaNumerica.valor().compareTo(regras.getNotaMaxEscala()) > 0) {
                throw new IllegalArgumentException("A nota não pode ultrapassar a escala máxima institucional.");
            }
        }

        matricula.adicionarNota(avaliacaoId, nota);
        matriculaDAO.atualizar(matricula);
    }

    public void registrarFrequencia(String matriculaId, LocalDate data, RegistroPresenca registro) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(matriculaId, "O identificador da matrícula");

        if (data == null || registro == null) {
            throw new IllegalArgumentException("A data e o registro de presença devem ser informados.");
        }
        if (data.isAfter(LocalDate.now(clock))) {
            throw new IllegalArgumentException("Não é possível registrar frequência em uma data futura.");
        }

        MatriculaTurma matricula = obterMatricula(matriculaId);
        if (!matricula.getSituacao().isPermiteLancamento()) {
            throw new IllegalStateException("A situação atual da matrícula não permite registro de frequência.");
        }

        Optional<RegistroAula> registroEncontrado = presencaDAO.buscarPorTurmaEData(matricula.getTurmaId(), data);
        if (registroEncontrado.isEmpty()) {
            throw new IllegalArgumentException("Não existe registro de aula para a turma na data informada.");
        }

        RegistroAula aula = registroEncontrado.get();
        if (registro.getQuantidadeFaltas() > aula.getQuantidadeAulas()) {
            throw new IllegalArgumentException("A quantidade de faltas não pode superar a quantidade de aulas do registro.");
        }

        aula.registrarPresenca(matricula.getId(), registro);
        presencaDAO.atualizar(aula);
    }

    public void fecharTurmaEMatriculas(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CANCELADA || turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A turma já está encerrada ou cancelada.");
        }

        List<MatriculaTurma> matriculas = matriculaDAO.listarPorTurma(turmaId);
        List<MatriculaTurma> matriculasAtivas = new ArrayList<>();

        for (MatriculaTurma matricula : matriculas) {
            if (matricula.getSituacao() == SituacaoMatriculaTurma.EM_CURSO || matricula.getSituacao() == SituacaoMatriculaTurma.RESERVADA) {
                matriculasAtivas.add(matricula);
            }
        }

        if (!matriculasAtivas.isEmpty()) {
            DiarioAvaliacoes diario = obterDiario(turmaId);
            RegrasInstitucionais regras = obterRegrasInstitucionais();
            RegraRecuperacao regraRecuperacao = obterRegraRecuperacao(turma);
            CalculadoraMedia calculadora = obterCalculadora(diario.getSistemaAvaliacao(), regras);
            AvaliadorResultadoFinal avaliador = obterAvaliador(diario.getSistemaAvaliacao());

            for (MatriculaTurma matricula : matriculasAtivas) {
                List<com.ssqm.portal.model.valueobjects.NotaAvaliada> notasAvaliadas = diario.gerarNotasAvaliadas(matricula.getNotas());
                Nota notaFinal = calculadora.calcularMediaFinal(notasAvaliadas, regraRecuperacao);
                boolean realizouProvaFinal = realizouProvaFinal(diario, matricula);
                Percentual frequencia = calcularFrequencia(matricula);
                ResultadoConclusaoMatricula resultado = avaliador.avaliar(notaFinal, frequencia, realizouProvaFinal, regras);

                matricula.concluirMatricula(resultado);
                matriculaDAO.atualizar(matricula);
            }
        }

        encerrarTurmaEFamilia(turma);
    }

    private void encerrarTurmaEFamilia(Turma turma) {
        List<Turma> familia = new ArrayList<>();
        Turma teorica = turma;

        if (turma.getTipoTurma() == com.ssqm.portal.model.enums.TipoTurma.PRATICA) {
            teorica = obterTurma(turma.getTurmaPaiId().orElse(null));
        }

        familia.add(teorica);
        for (Turma outra : turmaDAO.listarTodos()) {
            if (outra.getTurmaPaiId().isPresent()
                    && outra.getTurmaPaiId().get().equals(teorica.getId())) {
                familia.add(outra);
            }
        }

        Map<String, StatusTurma> estadosOriginais = new LinkedHashMap<>();
        for (Turma integrante : familia) {
            estadosOriginais.put(integrante.getId(), integrante.getStatus());
        }

        List<String> atualizadas = new ArrayList<>();
        try {
            for (Turma integrante : familia) {
                if (integrante.getStatus() == StatusTurma.CANCELADA
                        || integrante.getStatus() == StatusTurma.CONCLUIDA) {
                    continue;
                }
                integrante.encerrarTurma();
                turmaDAO.atualizar(integrante);
                atualizadas.add(integrante.getId());
            }
        } catch (RuntimeException erro) {
            for (String id : atualizadas) {
                try {
                    restaurarStatusTurma(id, estadosOriginais.get(id));
                } catch (RuntimeException erroRollback) {
                    erro.addSuppressed(erroRollback);
                }
            }
            throw erro;
        }
    }

    private void restaurarStatusTurma(String turmaId, StatusTurma statusOriginal) {
        Turma atual = obterTurma(turmaId);
        Turma restaurada = Turma.recriar(
                atual.getId(),
                atual.getTurmaPaiId().orElse(null),
                statusOriginal,
                atual.getVagasDisponiveis(),
                atual.getDocentesId(),
                atual.getHorarios(),
                atual.getRegraRecuperacao().orElse(null),
                atual.getTipoTurma(),
                atual.getCodigo(),
                atual.getDisciplinaId(),
                atual.getPeriodo(),
                atual.getVagasTotais());
        turmaDAO.atualizar(restaurada);
    }

    public List<MatriculaTurma> gerarBoletimDiscente(String discenteId) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(discenteId);

        return List.copyOf(matriculaDAO.listarPorDiscente(discente.getId()));
    }

    public List<MatriculaTurma> gerarHistoricoEscolar(String discenteId) {
        autorizacaoService.exigirSessaoAtiva();
        Discente discente = obterDiscente(discenteId);
        List<MatriculaTurma> historico = new ArrayList<>();

        for (MatriculaTurma matricula : matriculaDAO.listarPorDiscente(discente.getId())) {
            if (matricula.getSituacao() == SituacaoMatriculaTurma.CONCLUIDA) {
                historico.add(matricula);
            }
        }

        return List.copyOf(historico);
    }

    private void validarPreRequisitos(Discente discente, MatrizCurricular matriz, CompCurricular componente) {
        List<CompCurricular> preRequisitos = matriz.getPreRequisitos(componente);

        for (CompCurricular requisito : preRequisitos) {
            boolean aprovado = false;
            List<MatriculaTurma> historico = matriculaDAO.listarPorDiscente(discente.getId());

            for (MatriculaTurma matriculaAnterior : historico) {
                if (matriculaAnterior.getSituacao() != SituacaoMatriculaTurma.CONCLUIDA
                        || matriculaAnterior.getResultado().isEmpty()
                        || matriculaAnterior.getResultado().get().getDesfecho() != DesfechoMatricula.APROVADO) {
                    continue;
                }

                Optional<Turma> turmaAnterior = turmaDAO.buscarPorId(matriculaAnterior.getTurmaId());
                if (turmaAnterior.isPresent() && turmaAnterior.get().getDisciplinaId().equals(requisito.getDisciplinaId())) {
                    aprovado = true;
                    break;
                }
            }

            if (!aprovado) {
                throw new IllegalStateException("O discente ainda não foi aprovado em um dos pré-requisitos da disciplina.");
            }
        }
    }

    private void validarCoRequisitos(
            MatrizCurricular matriz,
            List<Turma> turmasSelecionadas,
            List<CompCurricular> componentesSelecionados,
            List<MatriculaTurma> historico) {

        for (int i = 0; i < componentesSelecionados.size(); i++) {
            CompCurricular componente = componentesSelecionados.get(i);
            PeriodoLetivo periodo = turmasSelecionadas.get(i).getPeriodo();

            for (CompCurricular coRequisito : matriz.getGrafo().getCoRequisitos(componente)) {
                String disciplinaId = coRequisito.getDisciplinaId();
                if (disciplinaSelecionadaOuAprovada(disciplinaId, periodo, turmasSelecionadas, historico)) {
                    continue;
                }
                throw new IllegalStateException("O discente deve cursar junto ou já ter sido aprovado no co-requisito "
                        + disciplinaId + ". Para matrícula simultânea, informe as duas turmas no mesmo pedido.");
            }
        }
    }

    private boolean disciplinaSelecionadaOuAprovada(
            String disciplinaId,
            PeriodoLetivo periodo,
            List<Turma> turmasSelecionadas,
            List<MatriculaTurma> historico) {

        for (Turma selecionada : turmasSelecionadas) {
            if (selecionada.getDisciplinaId().equals(disciplinaId)
                    && selecionada.getPeriodo().equals(periodo)) {
                return true;
            }
        }

        for (MatriculaTurma anterior : historico) {
            Optional<Turma> turmaAnteriorResultado = turmaDAO.buscarPorId(anterior.getTurmaId());
            if (turmaAnteriorResultado.isEmpty()) {
                continue;
            }
            Turma turmaAnterior = turmaAnteriorResultado.get();
            if (!turmaAnterior.getDisciplinaId().equals(disciplinaId)) {
                continue;
            }
            if (anterior.getSituacao() == SituacaoMatriculaTurma.CONCLUIDA
                    && anterior.getResultado().isPresent()
                    && anterior.getResultado().get().getDesfecho() == DesfechoMatricula.APROVADO) {
                return true;
            }
            if (anterior.ocupaVaga() && turmaAnterior.getPeriodo().equals(periodo)) {
                return true;
            }
        }
        return false;
    }

    private Percentual calcularFrequencia(MatriculaTurma matricula) {
        List<RegistroAula> aulas = presencaDAO.listarPorTurma(matricula.getTurmaId());
        int totalAulas = 0;
        int aulasPresentes = 0;

        for (RegistroAula aula : aulas) {
            int quantidadeAulas = aula.getQuantidadeAulas();
            int quantidadePresencas = aula.getQtePresencas(matricula.getId());

            if (quantidadePresencas > quantidadeAulas) {
                quantidadePresencas = quantidadeAulas;
            }

            totalAulas += quantidadeAulas;
            aulasPresentes += quantidadePresencas;
        }

        if (totalAulas == 0) {
            return new Percentual(BigDecimal.ZERO);
        }

        BigDecimal percentual = BigDecimal.valueOf(aulasPresentes)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(totalAulas), 2, RoundingMode.HALF_UP);
        return new Percentual(percentual);
    }

    private boolean realizouProvaFinal(DiarioAvaliacoes diario, MatriculaTurma matricula) {
        for (Avaliacao avaliacao : diario.getAvaliacoes()) {
            if (avaliacao.getTipo() == TipoAvaliacao.PROVA_FINAL && matricula.getNotas().containsKey(avaliacao.getId())) {
                return true;
            }
        }
        return false;
    }

    private CalculadoraMedia obterCalculadora(TipoSistemaAvaliacao sistema, RegrasInstitucionais regras) {
        if (sistema == TipoSistemaAvaliacao.NUMERICO) {
            return new CalculadoraMediaNum();
        }
        if (sistema == TipoSistemaAvaliacao.CONCEITO) {
            return new CalculadoraMediaCon(regras.getConversaoNota());
        }
        throw new IllegalArgumentException("Sistema de avaliação não reconhecido.");
    }

    private AvaliadorResultadoFinal obterAvaliador(TipoSistemaAvaliacao sistema) {
        if (sistema == TipoSistemaAvaliacao.NUMERICO) {
            return new AvaliadorResultadoNumerico();
        }
        if (sistema == TipoSistemaAvaliacao.CONCEITO) {
            return new AvaliadorResultadoConceito();
        }
        throw new IllegalArgumentException("Sistema de avaliação não reconhecido.");
    }

    private RegraRecuperacao obterRegraRecuperacao(Turma turma) {
        if (turma.getRegraRecuperacao().isPresent()) {
            return turma.getRegraRecuperacao().get();
        }

        Optional<String> turmaPaiId = turma.getTurmaPaiId();

        if (turmaPaiId.isPresent()) {
            Turma turmaPai = obterTurma(turmaPaiId.get());

            if (turmaPai.getRegraRecuperacao().isPresent()) {
                return turmaPai.getRegraRecuperacao().get();
            }
        }

        return RegraRecuperacao.NENHUMA;
    }

    private Discente obterDiscente(String discenteId) {
        validarTexto(discenteId, "O identificador do discente");

        for (Discente discente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (discente.getId().equals(discenteId.trim())) {
                return discente;
            }
        }

        throw new IllegalArgumentException("Discente não encontrado.");
    }

    private Turma obterTurma(String turmaId) {
        validarTexto(turmaId, "O identificador da turma");
        Optional<Turma> turma = turmaDAO.buscarPorId(turmaId.trim());

        if (turma.isEmpty()) {
            throw new IllegalArgumentException("Turma não encontrada.");
        }
        return turma.get();
    }

    private MatriculaTurma obterMatricula(String matriculaId) {
        validarTexto(matriculaId, "O identificador da matrícula");
        Optional<MatriculaTurma> matricula = matriculaDAO.buscarPorId(matriculaId.trim());

        if (matricula.isEmpty()) {
            throw new IllegalArgumentException("Matrícula não encontrada.");
        }
        return matricula.get();
    }

    private MatrizCurricular obterMatriz(String matrizId) {
        Optional<MatrizCurricular> matriz = matrizCurricularDAO.buscarPorId(matrizId);
        if (matriz.isEmpty()) {
            throw new IllegalArgumentException("A matriz curricular do discente não foi encontrada.");
        }
        return matriz.get();
    }

    private DiarioAvaliacoes obterDiario(String turmaId) {
        Optional<DiarioAvaliacoes> diario = diarioAvaliacoesDAO.buscarPorTurma(turmaId);
        if (diario.isEmpty()) {
            throw new IllegalStateException("O diário de avaliações da turma não foi encontrado.");
        }
        return diario.get();
    }

    private RegrasInstitucionais obterRegrasInstitucionais() {
        Optional<RegrasInstitucionais> regras = regrasInstitucionaisDAO.buscar();
        if (regras.isEmpty()) {
            throw new IllegalStateException("As regras institucionais não foram cadastradas.");
        }
        return regras.get();
    }

    private void validarTexto(String valor, String nome) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(nome + " deve ser informado.");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/service/PapelInstitucionalService.java
```java

package com.ssqm.portal.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.CampusDAO;
import com.ssqm.portal.dao.interfaces.CursoDAO;
import com.ssqm.portal.dao.interfaces.DepartamentoDAO;
import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.MandatoGestaoDAO;
import com.ssqm.portal.dao.interfaces.MatrizCurricularDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.SetorDAO;
import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.*;
import com.ssqm.portal.model.enums.Cargo;
import com.ssqm.portal.model.enums.EscopoGestao;
import com.ssqm.portal.model.enums.FuncaoGestao;
import com.ssqm.portal.model.enums.SituacaoFuncional;
import com.ssqm.portal.model.enums.Titulacao;
import com.ssqm.portal.model.enums.VinculoDocente;
import com.ssqm.portal.model.valueobjects.*;

public class PapelInstitucionalService {

    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final UsuarioDAO usuarioDAO;
    private final CursoDAO cursoDAO;
    private final MatrizCurricularDAO matrizCurricularDAO;
    private final DepartamentoDAO departamentoDAO;
    private final CampusDAO campusDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final SetorDAO setorDAO;
    private final MandatoGestaoDAO mandatoGestaoDAO;
    private final AutorizacaoService autorizacaoService;
    private final Clock clock;

    public PapelInstitucionalService(
            PapelInstitucionalDAO papelInstitucionalDAO,
            UsuarioDAO usuarioDAO,
            CursoDAO cursoDAO,
            MatrizCurricularDAO matrizCurricularDAO,
            DepartamentoDAO departamentoDAO,
            CampusDAO campusDAO,
            DisciplinaDAO disciplinaDAO,
            AutorizacaoService autorizacaoService,
            Clock clock,
            SetorDAO setorDAO,
            MandatoGestaoDAO mandatoGestaoDAO) {

        if (papelInstitucionalDAO == null || usuarioDAO == null || campusDAO == null
                || departamentoDAO == null || cursoDAO == null || matrizCurricularDAO == null
                || disciplinaDAO == null || setorDAO == null || mandatoGestaoDAO == null
                || autorizacaoService == null || clock == null) {
            throw new IllegalArgumentException("Todas as dependências do PapelInstitucionalService devem ser informadas.");
        }

        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.usuarioDAO = usuarioDAO;
        this.cursoDAO = cursoDAO;
        this.matrizCurricularDAO = matrizCurricularDAO;
        this.departamentoDAO = departamentoDAO;
        this.campusDAO = campusDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.setorDAO = setorDAO;
        this.mandatoGestaoDAO = mandatoGestaoDAO;
        this.autorizacaoService = autorizacaoService;
        this.clock = clock;
    }

    public Discente vincularDiscente(
            CPF cpfUsuario,
            String numeroMatricula,
            String matrizCurricularId,
            Ingresso ingresso) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);
        validarTexto(numeroMatricula, "O número de matrícula");

        if (ingresso == null) {
            throw new IllegalArgumentException("Os dados de ingresso devem ser informados.");
        }

        if (papelInstitucionalDAO.buscarPorId(numeroMatricula.trim()).isPresent()) {
            throw new IllegalArgumentException("Já existe um vínculo cadastrado com essa matrícula.");
        }

        MatrizCurricular matriz = obterMatrizAtiva(matrizCurricularId);
        Curso curso = obterCursoAtivo(matriz.getCursoId());

        for (Discente existente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (existente.getIdUsuario().equals(usuario.getId()) && existente.isAtivo()) {
                Optional<MatrizCurricular> matrizExistente =
                        matrizCurricularDAO.buscarPorId(existente.getMatrizCurricularId());

                if (matrizExistente.isPresent()
                        && matrizExistente.get().getCursoId().equals(curso.getId())) {
                    throw new IllegalStateException("O usuário já possui vínculo discente ativo neste curso.");
                }
            }
        }

        LocalDateTime dataHora = LocalDateTime.now(clock);

        Discente discente = new Discente(
                numeroMatricula.trim(),
                usuario.getId(),
                dataHora,
                ingresso,
                matriz.getId());

        papelInstitucionalDAO.salvar(discente);
        return discente;
    }

    public void registrarConclusao(String matricula, PeriodoLetivo periodo, RegistroConclusao dados) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null || dados == null) {
            throw new IllegalArgumentException("O período letivo e os dados de conclusão do discente devem ser informados.");
        }

        Discente discente = obterDiscente(matricula);
        discente.registrarConclusao(dados, periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void trancarVinculo(String matricula) {
        autorizacaoService.exigirSessaoAtiva();

        Discente discente = obterDiscente(matricula);

        if (!discente.isAtivo()) {
            throw new IllegalStateException("Apenas discentes com vínculo ativo podem solicitar trancamento.");
        }

        discente.trancarMatricula();
        papelInstitucionalDAO.atualizar(discente);
    }

    public void reativarVinculo(String matricula) {
        autorizacaoService.exigirSessaoAtiva();

        Discente discente = obterDiscente(matricula);

        if (discente.isAtivo()) {
            throw new IllegalStateException("O discente já possui vínculo ativo.");
        }

        discente.reativarVinculo();
        papelInstitucionalDAO.atualizar(discente);
    }

    public void jubilarDiscente(String matricula, PeriodoLetivo periodo) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo do jubilamento deve ser informado.");
        }

        Discente discente = obterDiscente(matricula);
        discente.jubilar(periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void desligarDiscente(String matricula, PeriodoLetivo periodo) {
        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo do desligamento deve ser informado.");
        }

        Discente discente = obterDiscente(matricula);
        discente.desligar(periodo);
        papelInstitucionalDAO.atualizar(discente);
    }

    public void registrarAtividadeExtra(String matricula, AproveitamentoCH atividadeExtra) {
        autorizacaoService.exigirSessaoAtiva();

        if (atividadeExtra == null) {
            throw new IllegalArgumentException("Os dados da atividade complementar devem ser informados.");
        }

        Discente discente = obterDiscente(matricula);

        if (!discente.isAtivo()) {
            throw new IllegalStateException("Não é possível registrar aproveitamento de carga horária para discente inativo.");
        }

        discente.adicionarAproveitamento(atividadeExtra);
        papelInstitucionalDAO.atualizar(discente);
    }

    public Docente vincularDocente(
            CPF cpfUsuario,
            Siape siape,
            String departamentoId,
            VinculoDocente vinculo,
            Titulacao titulacao) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);

        if (siape == null || vinculo == null || titulacao == null) {
            throw new IllegalArgumentException("SIAPE, vínculo e titulação do docente devem ser informados.");
        }

        if (papelInstitucionalDAO.buscarPorId(siape.valor()).isPresent()) {
            throw new IllegalArgumentException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        obterDepartamentoAtivo(departamentoId);

        Docente docente = new Docente(
                usuario.getId(),
                LocalDateTime.now(clock),
                siape,
                SituacaoFuncional.ATIVO,
                vinculo,
                titulacao,
                departamentoId.trim());

        papelInstitucionalDAO.salvar(docente);
        return docente;
    }

    public void adicionarHabilitacaoDocente(String siapeDocente, HabilitacaoDocente habilitacao) {
        autorizacaoService.exigirSessaoAtiva();

        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível adicionar habilitação a um docente inativo.");
        }

        if (docentePossuiHabilitacao(docente, habilitacao)) {
            throw new IllegalArgumentException("Essa habilitação já está vinculada ao docente.");
        }

        docente.adicionarHabilitacao(habilitacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void inativarHabilitacaoDocente(String siapeDocente, HabilitacaoDocente habilitacao) {
        autorizacaoService.exigirSessaoAtiva();

        if (habilitacao == null) {
            throw new IllegalArgumentException("A habilitação docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível inativar habilitação de um docente inativo.");
        }

        if (!docentePossuiHabilitacao(docente, habilitacao)) {
            throw new IllegalArgumentException("A habilitação informada não pertence a esse docente.");
        }

        docente.inativarHabilitacao(habilitacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void promoverTitulacao(String siapeDocente, Titulacao titulacao) {
        autorizacaoService.exigirSessaoAtiva();

        if (titulacao == null) {
            throw new IllegalArgumentException("A titulação do docente deve ser informada.");
        }

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar a titulação de um docente inativo.");
        }

        docente.promoverTitulacao(titulacao);
        papelInstitucionalDAO.atualizar(docente);
    }

    public void transferirPara(String siapeDocente, String departamentoId) {
        autorizacaoService.exigirSessaoAtiva();
        obterDepartamentoAtivo(departamentoId);

        Docente docente = obterDocente(siapeDocente);

        if (!docente.isAtivo()) {
            throw new IllegalStateException("Não é possível transferir um docente inativo.");
        }

        docente.transferirParaDepartamento(departamentoId.trim());
        papelInstitucionalDAO.atualizar(docente);
    }

    public TAE vincularTae(
            CPF cpfUsuario,
            Siape siape,
            Cargo cargo,
            String campusId,
            String setorId,
            String cursoVinculadoId) {

        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuarioAtivo(cpfUsuario);

        if (siape == null || cargo == null) {
            throw new IllegalArgumentException("SIAPE e cargo do TAE devem ser informados.");
        }

        validarTexto(setorId, "O identificador do setor");

        if (papelInstitucionalDAO.buscarPorId(siape.valor()).isPresent()) {
            throw new IllegalArgumentException("Já existe um servidor cadastrado com esse SIAPE.");
        }

        Campus campus = obterCampusAtivo(campusId);
        Setor setor = obterSetorAtivo(setorId);

        if (!setor.getCampusId().equals(campus.getId())) {
            throw new IllegalArgumentException("O setor informado não pertence ao campus do TAE.");
        }

        TAE tae = new TAE(
                usuario.getId(),
                LocalDateTime.now(clock),
                siape,
                SituacaoFuncional.ATIVO,
                cargo,
                setor.getId());

        if (cursoVinculadoId != null && !cursoVinculadoId.trim().isEmpty()) {
            Curso curso = obterCursoAtivo(cursoVinculadoId);

            if (!curso.getCampusId().equals(campus.getId())) {
                throw new IllegalArgumentException("O curso vinculado não pertence ao campus do TAE.");
            }

            tae.alocarEm(curso.getId());
        }

        papelInstitucionalDAO.salvar(tae);
        return tae;
    }

    public void alocarTae(String siape, String cursoId) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(cursoId, "O curso");

        TAE servidor = obterTae(siape);
        Curso curso = obterCursoAtivo(cursoId);
        Setor setor = obterSetorAtivo(servidor.getSetorId());

        if (!curso.getCampusId().equals(setor.getCampusId())) {
            throw new IllegalArgumentException("O curso não pertence ao mesmo campus do setor do TAE.");
        }

        servidor.alocarEm(curso.getId());
        papelInstitucionalDAO.atualizar(servidor);
    }

    public void desalocarTae(String siape) {
        autorizacaoService.exigirSessaoAtiva();

        TAE servidor = obterTae(siape);
        servidor.desalocar();
        papelInstitucionalDAO.atualizar(servidor);
    }

    public MandatoGestao registrarMandatoGestao(
            String servidorId,
            UnidadeReferencia unidade,
            FuncaoGestao funcao,
            String portariaNomeacao,
            LocalDate dataInicio,
            LocalDate dataFim,
            LocalDate dataEncerramento) {

        autorizacaoService.exigirSessaoAtiva();
        Servidor servidor = obterServidor(servidorId);

        if (!servidor.isAtivo()) {
            throw new IllegalStateException("Não é possível atribuir mandato de gestão a servidor inativo.");
        }

        if (funcao == null || portariaNomeacao == null || dataInicio == null
                || dataFim == null || unidade == null) {
            throw new IllegalArgumentException("Função, unidade, portaria e datas de início e fim do mandato devem ser informadas.");
        }

        validarTexto(portariaNomeacao, "A portaria de designação");

        if (funcao.isSomenteDocente() && !(servidor instanceof Docente)) {
            throw new IllegalArgumentException("A função de gestão informada só pode ser ocupada por docente.");
        }

        if (unidade.escopo() != funcao.getEscopo()) {
            throw new IllegalArgumentException("O escopo da unidade não corresponde à função de gestão.");
        }

        validarUnidadePorEscopo(unidade);

        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de término do mandato não pode ser anterior ao início.");
        }

        if (dataEncerramento != null && (dataEncerramento.isBefore(dataInicio) || dataEncerramento.isAfter(dataFim))) {
            throw new IllegalArgumentException("A data de encerramento deve estar dentro do período do mandato.");
        }

        MandatoGestao mandato = new MandatoGestao(
                servidor.getId(),
                unidade,
                funcao,
                portariaNomeacao.trim(),
                dataInicio,
                dataFim,
                dataEncerramento);

        mandatoGestaoDAO.salvar(mandato);
        return mandato;
    }

    public List<PapelInstitucional> listarPapeisPorUsuario(String usuarioId) {
        autorizacaoService.exigirSessaoAtiva();
        validarTexto(usuarioId, "O identificador do usuário");

        return new ArrayList<>(papelInstitucionalDAO.listarPorUsuario(usuarioId.trim()));
    }

    private Usuario obterUsuarioAtivo(CPF cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF do usuário deve ser informado.");
        }

        Optional<Usuario> resultadoUsuario = usuarioDAO.buscarPorCpf(cpf.numero());

        if (!resultadoUsuario.isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado para o CPF informado.");
        }

        Usuario usuario = resultadoUsuario.get();

        if (!usuario.isAtivo()) {
            throw new IllegalStateException("Não é possível criar vínculo institucional para usuário inativo.");
        }

        return usuario;
    }

    private Discente obterDiscente(String matricula) {
        validarTexto(matricula, "A matrícula do discente");

        for (Discente discente : papelInstitucionalDAO.listarApenasDiscentes()) {
            if (discente.getId().equals(matricula.trim())) {
                return discente;
            }
        }

        throw new IllegalArgumentException("Discente não encontrado: " + matricula);
    }

    private Docente obterDocente(String siape) {
        validarTexto(siape, "O SIAPE do docente");

        for (Docente docente : papelInstitucionalDAO.listarApenasDocentes()) {
            if (docente.getId().equals(siape.trim())) {
                return docente;
            }
        }

        throw new IllegalArgumentException("Docente não encontrado: " + siape);
    }

    private TAE obterTae(String taeId) {
        validarTexto(taeId, "O identificador do TAE");

        for (TAE tae : papelInstitucionalDAO.listarApenasTAEs()) {
            if (tae.getId().equals(taeId.trim())) {
                return tae;
            }
        }

        throw new IllegalArgumentException("TAE não encontrado: " + taeId);
    }

    private Servidor obterServidor(String siape) {
        validarTexto(siape, "O SIAPE do servidor");

        Optional<PapelInstitucional> resultadoPapel =
                papelInstitucionalDAO.buscarPorId(siape.trim());

        if (!resultadoPapel.isPresent()) {
            throw new IllegalArgumentException("Servidor não encontrado: " + siape);
        }

        PapelInstitucional papel = resultadoPapel.get();

        if (!(papel instanceof Servidor)) {
            throw new IllegalArgumentException("O vínculo informado não pertence a um servidor (Docente ou TAE).");
        }

        return (Servidor) papel;
    }

    private Campus obterCampusAtivo(String campusId) {
        validarTexto(campusId, "O identificador do campus");

        Optional<Campus> resultadoCampus = campusDAO.buscarPorId(campusId.trim());

        if (!resultadoCampus.isPresent()) {
            throw new IllegalArgumentException("Campus não encontrado: " + campusId);
        }

        Campus campus = resultadoCampus.get();

        if (!campus.isAtivo()) {
            throw new IllegalStateException("O campus informado está inativo.");
        }

        return campus;
    }

    private Departamento obterDepartamentoAtivo(String departamentoId) {
        validarTexto(departamentoId, "O identificador do departamento");

        Optional<Departamento> resultadoDepartamento =
                departamentoDAO.buscarPorId(departamentoId.trim());

        if (!resultadoDepartamento.isPresent()) {
            throw new IllegalArgumentException("Departamento não encontrado: " + departamentoId);
        }

        Departamento departamento = resultadoDepartamento.get();

        if (!departamento.isAtivo()) {
            throw new IllegalStateException("O departamento informado está inativo.");
        }

        return departamento;
    }

    private Curso obterCursoAtivo(String cursoId) {
        validarTexto(cursoId, "O identificador do curso");

        Optional<Curso> resultadoCurso = cursoDAO.buscarPorId(cursoId.trim());

        if (!resultadoCurso.isPresent()) {
            throw new IllegalArgumentException("Curso não encontrado: " + cursoId);
        }

        Curso curso = resultadoCurso.get();

        if (!curso.isAtivo()) {
            throw new IllegalStateException("O curso informado está inativo.");
        }

        return curso;
    }

    private MatrizCurricular obterMatrizAtiva(String matrizId) {
        validarTexto(matrizId, "O identificador da matriz curricular");

        Optional<MatrizCurricular> resultadoMatriz =
                matrizCurricularDAO.buscarPorId(matrizId.trim());

        if (!resultadoMatriz.isPresent()) {
            throw new IllegalArgumentException("Matriz curricular não encontrada: " + matrizId);
        }

        MatrizCurricular matriz = resultadoMatriz.get();

        if (!matriz.isAtivo()) {
            throw new IllegalStateException("A matriz curricular informada está inativa.");
        }

        return matriz;
    }

    private Setor obterSetorAtivo(String setorId) {
        validarTexto(setorId, "O identificador do setor");

        Optional<Setor> resultadoSetor = setorDAO.buscarPorId(setorId.trim());

        if (!resultadoSetor.isPresent()) {
            throw new IllegalArgumentException("Setor não encontrado: " + setorId);
        }

        Setor setor = resultadoSetor.get();

        if (!setor.isAtivo()) {
            throw new IllegalStateException("O setor informado está inativo.");
        }

        obterCampusAtivo(setor.getCampusId());

        return setor;
    }

    private void validarUnidadePorEscopo(UnidadeReferencia unidade) {
        if (unidade == null || unidade.escopo() == null) {
            throw new IllegalArgumentException("A unidade de gestão deve possuir um escopo válido.");
        }

        validarTexto(unidade.unidadeId(), "O identificador da unidade de gestão");

        if (unidade.escopo() == EscopoGestao.REITORIA) {
            Campus campus = obterCampusAtivo(unidade.unidadeId());

            if (!campus.isReitoria()) {
                throw new IllegalArgumentException("A unidade informada não é a Reitoria.");
            }

        } else if (unidade.escopo() == EscopoGestao.CAMPUS) {
            obterCampusAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.DEPARTAMENTO) {
            obterDepartamentoAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.CURSO) {
            obterCursoAtivo(unidade.unidadeId());

        } else if (unidade.escopo() == EscopoGestao.SETOR) {
            obterSetorAtivo(unidade.unidadeId());

        } else {
            throw new IllegalArgumentException("O escopo da unidade de gestão é inválido.");
        }
    }

    private boolean docentePossuiHabilitacao(
            Docente docente,
            HabilitacaoDocente habilitacao) {

        for (HabilitacaoDocente habilitacaoAtual : docente.getHabilitacoes()) {
            if (habilitacaoAtual.equals(habilitacao)) {
                return true;
            }
        }

        return false;
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser informado.");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/service/TurmaService.java
```java

package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.ssqm.portal.dao.interfaces.DisciplinaDAO;
import com.ssqm.portal.dao.interfaces.PapelInstitucionalDAO;
import com.ssqm.portal.dao.interfaces.PresencaDAO;
import com.ssqm.portal.dao.interfaces.TurmaDAO;
import com.ssqm.portal.model.entities.Disciplina;
import com.ssqm.portal.model.entities.Docente;
import com.ssqm.portal.model.entities.RegistroAula;
import com.ssqm.portal.model.entities.Turma;
import com.ssqm.portal.model.enums.RegraRecuperacao;
import com.ssqm.portal.model.enums.StatusTurma;
import com.ssqm.portal.model.enums.TipoTurma;
import com.ssqm.portal.model.valueobjects.BlocoHorario;
import com.ssqm.portal.model.valueobjects.HorarioAula;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

public class TurmaService {

    private final TurmaDAO turmaDAO;
    private final DisciplinaDAO disciplinaDAO;
    private final PapelInstitucionalDAO papelInstitucionalDAO;
    private final PresencaDAO presencaDAO;
    private final AutorizacaoService autorizacaoService;

    public TurmaService(
            TurmaDAO turmaDAO,
            DisciplinaDAO disciplinaDAO,
            PapelInstitucionalDAO papelInstitucionalDAO,
            PresencaDAO presencaDAO,
            AutorizacaoService autorizacaoService) {

        if (turmaDAO == null || disciplinaDAO == null || papelInstitucionalDAO == null
            || presencaDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Todos os DAOs e o serviço de autorização devem ser informados.");
        }

        this.turmaDAO = turmaDAO;
        this.disciplinaDAO = disciplinaDAO;
        this.papelInstitucionalDAO = papelInstitucionalDAO;
        this.presencaDAO = presencaDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Turma criarTurma(
            TipoTurma tipoTurma,
            String turmaPaiId,
            String codigo,
            String disciplinaId,
            PeriodoLetivo periodo,
            Set<String> docentesId,
            int vagasTotais,
            Set<HorarioAula> horarios,
            RegraRecuperacao regraRecuperacao) {

        autorizacaoService.exigirSessaoAtiva();

        if (tipoTurma == null || periodo == null || docentesId == null || horarios == null) {
            throw new IllegalArgumentException("Tipo, período, docentes e horários devem ser informados.");
        }

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da turma deve ser informado.");
        }

        if (disciplinaId == null || disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina deve ser informada.");
        }

        if (turmaDAO.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Já existe uma turma com o código informado.");
        }

        Disciplina disciplina = obterDisciplina(disciplinaId);

        if (!disciplina.isAtivo()) {
            throw new IllegalArgumentException("Não é possível criar turma para uma disciplina inativa.");
        }

        if (horarios.isEmpty()) {
            throw new IllegalArgumentException("A turma deve possuir pelo menos um horário.");
        }

        validarHorariosDaTurma(horarios);

        Set<String> docentes = new HashSet<>(docentesId);

        for (String docenteId : docentes) {
            Docente docente = obterDocente(docenteId);

            validarDocenteParaDisciplina(docente, disciplina);
            validarChoqueHorario(docenteId, periodo, horarios, null);
        }
        Turma turma;

        if (tipoTurma == TipoTurma.TEORICA) {
            if (turmaPaiId != null && !turmaPaiId.trim().isEmpty()) {
                throw new IllegalArgumentException("Turma teórica não deve possuir turma-pai.");
            }

            turma = Turma.criarTeorica(
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios,
                    regraRecuperacao);

        } else if (tipoTurma == TipoTurma.PRATICA) {
            Turma turmaPai = obterTurma(turmaPaiId);
            if (turmaPai.getTipoTurma() != TipoTurma.TEORICA) {
                throw new IllegalArgumentException("A turma-pai de uma turma prática deve ser teórica.");
            }
            if (!turmaPai.getDisciplinaId().equals(disciplinaId.trim())
                    || !turmaPai.getPeriodo().equals(periodo)) {
                throw new IllegalArgumentException("A turma prática deve pertencer à mesma disciplina e período da turma teórica.");
            }
            if (turmaPai.getStatus() == StatusTurma.CANCELADA || turmaPai.getStatus() == StatusTurma.CONCLUIDA) {
                throw new IllegalArgumentException("Não é possível criar turma prática para uma turma-pai encerrada ou cancelada.");
            }
            turma = Turma.criarPratica(
                    turmaPai.getId(),
                    codigo,
                    disciplinaId,
                    periodo,
                    docentes,
                    vagasTotais,
                    horarios);

        } else {
            throw new IllegalArgumentException("Tipo de turma inválido.");
        }
        turmaDAO.salvar(turma);
        return turma;
    }

    public void alocarDocente(String turmaId, String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível alocar docente em uma turma encerrada ou cancelada.");
        }

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }

        String idNormalizado = docenteId.trim();

        if (turma.getDocentesId().contains(idNormalizado)) {
            throw new IllegalArgumentException("O docente já está alocado nesta turma.");
        }

        Docente docente = obterDocente(idNormalizado);
        Disciplina disciplina = obterDisciplina(turma.getDisciplinaId());

        validarDocenteParaDisciplina(docente, disciplina);
        validarChoqueHorario(idNormalizado, turma.getPeriodo(),turma.getHorarios(),turma.getId());

        turma.adicionarDocente(idNormalizado);
        turmaDAO.atualizar(turma);
    }

    public RegistroAula registrarAulaDiario(
            String turmaId,
            LocalDate data,
            BlocoHorario blocoHorario,
            String conteudo) {

        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA || turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Não é possível registrar aula em uma turma encerrada ou cancelada.");
        }

        if (data == null || blocoHorario == null || conteudo == null) {
            throw new IllegalArgumentException("Data, bloco de horário e conteúdo devem ser informados.");
        }

        if (presencaDAO.buscarPorTurmaEData(turma.getId(), data).isPresent()) {
            throw new IllegalArgumentException("Já existe registro de aula para esta turma na data informada.");
        }

        RegistroAula registro = new RegistroAula(turma.getId(),data, blocoHorario, conteudo);

        HorarioAula horarioDoRegistro = registro.getHorarioAula();
        boolean horarioEncontrado = false;

        for (HorarioAula horario : turma.getHorarios()) {
            if (horario.equals(horarioDoRegistro)) {
                horarioEncontrado = true;
                break;
            }
        }

        if (!horarioEncontrado) {
            throw new IllegalArgumentException("O bloco informado não corresponde ao horário cadastrado para a turma.");
        }
        presencaDAO.salvar(registro);

        if (turma.getStatus() == StatusTurma.ABERTA) {
            try {
                alterarStatusDaFamilia(turma, StatusTurma.ANDAMENTO);
            } catch (RuntimeException erro) {
                try {
                    presencaDAO.deletar(registro.getId());
                } catch (RuntimeException erroRollback) {
                    erro.addSuppressed(erroRollback);
                }
                throw erro;
            }
        }
        return registro;
    }

    public void encerrarTurma(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("Uma turma cancelada não pode ser encerrada.");
        }
        if (turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("A turma já está encerrada.");
        }

        alterarStatusDaFamilia(turma, StatusTurma.CONCLUIDA);
    }

    public void cancelarTurma(String turmaId) {
        autorizacaoService.exigirSessaoAtiva();
        Turma turma = obterTurma(turmaId);

        if (turma.getStatus() == StatusTurma.CONCLUIDA) {
            throw new IllegalStateException("Uma turma concluída não pode ser cancelada.");
        }
        if (turma.getStatus() == StatusTurma.CANCELADA) {
            throw new IllegalStateException("A turma já está cancelada.");
        }

        alterarStatusDaFamilia(turma, StatusTurma.CANCELADA);
    }

    private void alterarStatusDaFamilia(Turma turma, StatusTurma novoStatus) {
        List<Turma> familia = listarFamilia(turma);
        List<String> atualizadas = new ArrayList<>();
        Map<String, StatusTurma> statusOriginais = new LinkedHashMap<>();

        for (Turma integrante : familia) {
            statusOriginais.put(integrante.getId(), integrante.getStatus());
        }

        try {
            for (Turma integrante : familia) {
                if (integrante.getStatus() == StatusTurma.CONCLUIDA
                        || integrante.getStatus() == StatusTurma.CANCELADA) {
                    continue;
                }

                if (novoStatus == StatusTurma.ANDAMENTO) {
                    if (integrante.getStatus() == StatusTurma.ABERTA) {
                        integrante.iniciarTurma();
                    }
                } else if (novoStatus == StatusTurma.CONCLUIDA) {
                    integrante.encerrarTurma();
                } else if (novoStatus == StatusTurma.CANCELADA) {
                    integrante.cancelarTurma();
                }

                turmaDAO.atualizar(integrante);
                atualizadas.add(integrante.getId());
            }
        } catch (RuntimeException erro) {
            for (String id : atualizadas) {
                try {
                    restaurarStatus(id, statusOriginais.get(id));
                } catch (RuntimeException erroRestauracao) {
                    erro.addSuppressed(erroRestauracao);
                }
            }
            throw erro;
        }
    }

    private List<Turma> listarFamilia(Turma turma) {
        List<Turma> resultado = new ArrayList<>();
        Turma teorica = turma;

        if (turma.getTipoTurma() == TipoTurma.PRATICA) {
            String turmaPaiId = turma.getTurmaPaiId().orElse(null);
            teorica = obterTurma(turmaPaiId);
        }

        resultado.add(teorica);
        resultado.addAll(listarSubturmas(teorica.getId()));
        return resultado;
    }

    private void restaurarStatus(String turmaId, StatusTurma statusOriginal) {
        Turma atual = obterTurma(turmaId);
        Turma restaurada = Turma.recriar(
                atual.getId(),
                atual.getTurmaPaiId().orElse(null),
                statusOriginal,
                atual.getVagasDisponiveis(),
                atual.getDocentesId(),
                atual.getHorarios(),
                atual.getRegraRecuperacao().orElse(null),
                atual.getTipoTurma(),
                atual.getCodigo(),
                atual.getDisciplinaId(),
                atual.getPeriodo(),
                atual.getVagasTotais());
        turmaDAO.atualizar(restaurada);
    }

    public List<Turma> listarTurmasPorDocente(String docenteId) {
        autorizacaoService.exigirSessaoAtiva();

        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O docente deve ser informado.");
        }
        obterDocente(docenteId.trim());
        return new ArrayList<>(turmaDAO.listarPorDocente(docenteId.trim()));
    }

    public List<Turma> listarTurmasPorPeriodo(PeriodoLetivo periodo) {

        autorizacaoService.exigirSessaoAtiva();

        if (periodo == null) {
            throw new IllegalArgumentException("O período letivo deve ser informado.");
        }

        return new ArrayList<>(turmaDAO.listarPorPeriodo(periodo));
    }

    private List<Turma> listarSubturmas(String turmaPaiId) {
        List<Turma> resultado = new ArrayList<>();
        for (Turma turma : turmaDAO.listarTodos()) {
            if (turma.getTurmaPaiId().isPresent()
                    && turma.getTurmaPaiId().get().equals(turmaPaiId)) {
                resultado.add(turma);
            }
        }
        return resultado;
    }

    private Turma obterTurma(String turmaId) {
        if (turmaId == null || turmaId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador da turma deve ser informado.");
        }

        Optional<Turma> resultado = turmaDAO.buscarPorId(turmaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Turma não encontrada.");
        }
        return resultado.get();
    }

    private Disciplina obterDisciplina(String disciplinaId) {
        Optional<Disciplina> resultado = disciplinaDAO.buscarPorId(disciplinaId.trim());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Disciplina não encontrada.");
        }

        return resultado.get();
    }

    private Docente obterDocente(String docenteId) {
        if (docenteId == null || docenteId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do docente deve ser informado.");
        }

        List<Docente> docentes = papelInstitucionalDAO.listarApenasDocentes();

        for (Docente docente : docentes) {
            if (docente.getId().equals(docenteId.trim())) {

                if (!docente.isAtivo()) {
                    throw new IllegalArgumentException("O docente informado não está ativo.");
                }
                return docente;
            }
        }

        throw new IllegalArgumentException("Docente não encontrado.");
    }

    private void validarDocenteParaDisciplina(Docente docente, Disciplina disciplina) {
        if (!docente.isHabilitadoPara(disciplina)) {
            throw new IllegalArgumentException("O docente não possui habilitação ativa para lecionar esta disciplina.");
        }
    }

    private void validarChoqueHorario(
            String docenteId,
            PeriodoLetivo periodo,
            Set<HorarioAula> horariosNovos,
            String turmaIgnoradaId) {

        List<Turma> turmasDoDocente = turmaDAO.listarPorDocente(docenteId);

        for (Turma outraTurma : turmasDoDocente) {
            if (turmaIgnoradaId != null && outraTurma.getId().equals(turmaIgnoradaId)) {
                continue;
            }

            if (!outraTurma.getPeriodo().equals(periodo) || outraTurma.getStatus() == StatusTurma.CANCELADA || outraTurma.getStatus() == StatusTurma.CONCLUIDA) {
                continue;
            }

            for (HorarioAula horarioNovo : horariosNovos) {
                for (HorarioAula horarioExistente : outraTurma.getHorarios()) {
                    if (horarioNovo.isConflitante(horarioExistente)) {
                        throw new IllegalArgumentException("O docente já possui turma em horário conflitante neste período.");
                    }
                }
            }
        }
    }

    private void validarHorariosDaTurma(Set<HorarioAula> horarios) {
        List<HorarioAula> lista = new ArrayList<>(horarios);

        for (int i=0; i <lista.size(); i++) {
            for (int j= i+1; j <lista.size(); j++) {
                if (lista.get(i).isConflitante(lista.get(j))) {
                    throw new IllegalArgumentException("A turma possui horários conflitantes entre si.");
                }
            }
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/service/UnidadeResolvida.java
```java
package com.ssqm.portal.service;

public record UnidadeResolvida(String id, String nome) {}

```

### ./src/main/java/com/ssqm/portal/service/UsuarioService.java
```java
package com.ssqm.portal.service;

import java.time.LocalDate;
import java.util.Optional;

import com.ssqm.portal.dao.interfaces.UsuarioDAO;
import com.ssqm.portal.model.entities.Usuario;
import com.ssqm.portal.model.valueobjects.CPF;
import com.ssqm.portal.model.valueobjects.DadosCivis;
import com.ssqm.portal.model.valueobjects.Email;
import com.ssqm.portal.model.valueobjects.Endereco;
import com.ssqm.portal.model.valueobjects.Telefone;
import com.ssqm.portal.util.SecurityUtil;
import com.ssqm.portal.util.ValidadorSenhaUtil;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;
    private final AutorizacaoService autorizacaoService;

    public UsuarioService(UsuarioDAO usuarioDAO, AutorizacaoService autorizacaoService) {
        
        if (usuarioDAO == null || autorizacaoService == null) {
            throw new IllegalArgumentException("O DAO e o servico de autorizacao devem ser informados.");
        }
        this.usuarioDAO = usuarioDAO;
        this.autorizacaoService = autorizacaoService;
    }

    public Usuario cadastrarUsuario(
            String nomeCompleto,
            String nomeSocial,
            LocalDate dataNascimento,
            char[] senhaInicial,
            Email email,
            CPF cpf,
            Telefone telefone,
            Endereco endereco,
            DadosCivis dadosCivis) {

        autorizacaoService.exigirSessaoAtiva();

        if (cpf == null || email == null) {
            throw new IllegalArgumentException("CPF e e-mail devem ser informados.");
        }
        if (usuarioDAO.buscarPorCpf(cpf.numero()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este CPF.");
        }
        if (usuarioDAO.buscarPorEmail(email.endereco()).isPresent()) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este e-mail.");
        }

        if (senhaInicial == null) {
            throw new IllegalArgumentException("A senha inicial deve ser informada.");
        }

        String senhaHash;

        try {
            ValidadorSenhaUtil.validar(senhaInicial);
            senhaHash = SecurityUtil.gerarHash(senhaInicial);
        } finally {
            SecurityUtil.limparSenha(senhaInicial);
        }

        Usuario usuario = new Usuario(
                nomeCompleto,
                nomeSocial,
                dataNascimento,
                senhaHash,
                email,
                cpf,
                telefone,
                endereco,
                dadosCivis);

        usuarioDAO.salvar(usuario);
        return usuario;
    }

    public void atualizarContatos(CPF cpf, Email novoEmail, Telefone novoTelefone, Endereco novoEndereco) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);

        if (novoEmail == null || novoTelefone == null || novoEndereco == null) {
            throw new IllegalArgumentException("E-mail, telefone e endereco devem ser informados.");
        }

        Usuario usuarioAtual = obterUsuario(cpf);
        Optional<Usuario> usuarioComEmail = usuarioDAO.buscarPorEmail(novoEmail.endereco());

        if (usuarioComEmail.isPresent() && !usuarioComEmail.get().getCpf().equals(usuarioAtual.getCpf())) {
            throw new IllegalArgumentException("O e-mail informado ja pertence a outro usuario.");
        }

        String nomeSocial = usuarioAtual.getNomeSocial().orElse(null);
        Usuario usuarioAtualizado = Usuario.recriar(
                usuarioAtual.isAtivo(),
                usuarioAtual.getNomeCompleto(),
                nomeSocial,
                usuarioAtual.getDataNascimento(),
                usuarioAtual.getSenhaHash(),
                novoEmail,
                usuarioAtual.getCpf(),
                novoTelefone,
                novoEndereco,
                usuarioAtual.getDadosCivis());
        usuarioAtualizado.setTrocaSenhaPendente(usuarioAtual.isTrocaSenhaPendente());
        usuarioDAO.atualizar(usuarioAtualizado);
    }

    public void ativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (!usuario.isAtivo()) {
            usuario.ativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public void desativarUsuario(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        Usuario usuario = obterUsuario(cpf);

        if (usuario.isAtivo()) {
            usuario.inativar();
            usuarioDAO.atualizar(usuario);
        }
    }

    public Optional<Usuario> buscarPorCpf(CPF cpf) {
        autorizacaoService.exigirSessaoAtiva();
        validarCpf(cpf);
        return usuarioDAO.buscarPorCpf(cpf.numero());
    }

    private Usuario obterUsuario(CPF cpf) {
        Optional<Usuario> resultado = usuarioDAO.buscarPorCpf(cpf.numero());

        if (!resultado.isPresent()) {
            throw new IllegalArgumentException("Usuario nao encontrado para o CPF informado.");
        }
        return resultado.get();
    }

    private void validarCpf(CPF cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("O CPF deve ser informado.");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/util/CsvUtils.java
```java
package com.ssqm.portal.util;

import java.util.ArrayList;
import java.util.List;

public final class CsvUtils {
    private static final char DELIMITADOR_COLUNA = ';';
    private static final char DELIMITADOR_INTERNO = '|';
    private static final char ASPAS = '"';
    private static final char ESCAPE_INTERNO = '\\';

    private CsvUtils() {
    }

    public static String montarLinha(String... colunas) {
        if (colunas == null || colunas.length == 0) {
            return "";
        }

        StringBuilder linha = new StringBuilder();

        for (int i = 0; i < colunas.length; i++) {
            if (i > 0) {
                linha.append(DELIMITADOR_COLUNA);
            }

            String valor = (colunas[i] == null) ? "" : colunas[i];
            boolean precisaDeAspas = (colunas.length == 1 && valor.isEmpty()) || precisaDeAspas(valor);

            if (precisaDeAspas) {
                linha.append(ASPAS);
                for (int j = 0; j < valor.length(); j++) {
                    char caractere = valor.charAt(j);
                    if (caractere == ASPAS) {
                        linha.append(ASPAS).append(ASPAS);
                    } else {
                        linha.append(caractere);
                    }
                }
                linha.append(ASPAS);
            } else {
                linha.append(valor);
            }
        }

        return linha.toString();
    }

    public static String[] separarLinha(String linha) {
        if (linha == null || linha.isEmpty()) {
            return new String[0];
        }

        if (linha.charAt(0) == '\uFEFF') {
            linha = linha.substring(1);
            if (linha.isEmpty()) {
                return new String[0];
            }
        }

        List<String> colunas = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean dentroDeAspas = false, inicioDeCampo = true, aposFecharAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);

            if (caractere == ASPAS) {
                if (dentroDeAspas) {
                    if (i + 1 < linha.length() && linha.charAt(i + 1) == ASPAS) {
                        campo.append(ASPAS);
                        i++;
                    } else {
                        dentroDeAspas = false;
                        inicioDeCampo = true;
                        aposFecharAspas = true;
                    }
                } else if (inicioDeCampo) {
                    dentroDeAspas = true;
                    aposFecharAspas = false;
                } else {
                    throw new IllegalArgumentException("Aspas inesperadas em meio de campo não delimitado por aspas.");
                }
            } else if (caractere == DELIMITADOR_COLUNA && !dentroDeAspas) {
                colunas.add(campo.toString());
                campo.setLength(0);
                inicioDeCampo = true;
                aposFecharAspas = false;
            } else {
                if (aposFecharAspas) {
                    throw new IllegalArgumentException("Caracteres inválidos após fechamento de aspas.");
                }
                campo.append(caractere);
                inicioDeCampo = false;
            }
        }

        if (dentroDeAspas) {
            throw new IllegalArgumentException("Linha CSV com campo entre aspas não finalizado.");
        }

        colunas.add(campo.toString());
        return colunas.toArray(new String[0]);
    }

    public static String juntarCamposInternos(String... campos) {
        if (campos == null || campos.length == 0) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                resultado.append(DELIMITADOR_INTERNO);
            }

            String valor = campos[i] == null ? "" : campos[i];
            for (int j = 0; j < valor.length(); j++) {
                char caractere = valor.charAt(j);
                if (caractere == ESCAPE_INTERNO || caractere == DELIMITADOR_INTERNO) {
                    resultado.append(ESCAPE_INTERNO);
                }
                resultado.append(caractere);
            }
        }

        return resultado.toString();
    }

    public static String[] separarCamposInternos(String texto) {
        if (texto == null || texto.isEmpty()) {
            return new String[0];
        }

        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escape = false;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (escape) {
                campo.append(caractere);
                escape = false;
            } else if (caractere == ESCAPE_INTERNO) {
                escape = true;
            } else if (caractere == DELIMITADOR_INTERNO) {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        if (escape) {
            campo.append(ESCAPE_INTERNO);
        }
        campos.add(campo.toString());
        return campos.toArray(new String[0]);
    }

    private static boolean precisaDeAspas(String valor) {
        if (valor.isEmpty()) {
            return false;
        }

        if (Character.isWhitespace(valor.charAt(0)) || Character.isWhitespace(valor.charAt(valor.length()-1))) {
            return true;
        }

        return valor.indexOf(DELIMITADOR_COLUNA) >= 0 || valor.indexOf(ASPAS) >= 0 ||
                valor.indexOf('\n') >= 0 || valor.indexOf('\r') >= 0;
    }
}

```

### ./src/main/java/com/ssqm/portal/util/MascaraFXUtil.java
```java
package com.ssqm.portal.util;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.DoubleStringConverter;

import java.util.function.UnaryOperator;

public final class MascaraFXUtil {

    private MascaraFXUtil() {}

    public static void aplicarCpf(TextField campo) {
        aplicarMascaraFixa(campo, "###.###.###-##", 11);
    }

    public static void aplicarTelefone(TextField campo) {
        aplicarMascaraFixa(campo, "(##) #####-####", 11);
    }

    public static void aplicarData(TextField campo) {
        aplicarMascaraFixa(campo, "##/##/####", 8);
    }

    public static void aplicarNotaDecimal(TextField campo) {
        UnaryOperator<TextFormatter.Change> filtro = change -> {
            String novoTexto = change.getControlNewText();
            if (novoTexto.isEmpty()) {
                return change;
            }
            if (!novoTexto.matches("\\d{1,2}(\\.\\d{0,2})?")) {
                return null;
            }
            try {
                double valor = Double.parseDouble(novoTexto);
                return (valor >= 0.0 && valor <= 10.0) ? change : null;
            } catch (NumberFormatException e) {
                return null;
            }
        };
        campo.setTextFormatter(new TextFormatter<>(new DoubleStringConverter(), null, filtro));
    }

    
    public static String extrairSomenteDigitos(String textoMascarado) {
        return textoMascarado == null ? "" : textoMascarado.replaceAll("\\D", "");
    }

    private static void aplicarMascaraFixa(TextField campo, String padrao, int maxDigitos) {
        UnaryOperator<TextFormatter.Change> filtro = change -> {
            String apenasDigitos = change.getControlNewText().replaceAll("\\D", "");
            if (apenasDigitos.length() > maxDigitos) {
                apenasDigitos = apenasDigitos.substring(0, maxDigitos);
            }

            StringBuilder formatado = new StringBuilder();
            int indiceDigito = 0;

            for (int i = 0; i < padrao.length() && indiceDigito < apenasDigitos.length(); i++) {
                char c = padrao.charAt(i);
                if (c == '#') {
                    formatado.append(apenasDigitos.charAt(indiceDigito++));
                } else {
                    formatado.append(c);
                }
            }

            String resultado = formatado.toString();
            change.setText(resultado);
            change.setRange(0, change.getControlText().length());
            change.setCaretPosition(resultado.length());
            change.setAnchor(resultado.length());
            return change;
        };

        campo.setTextFormatter(new TextFormatter<>(filtro));
    }
}
```

### ./src/main/java/com/ssqm/portal/util/MenuSistema.java
```java
package com.ssqm.portal.util;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public enum MenuSistema {

    MATRICULA("Matrícula em Turmas", "/com/ssqm/portal/view/MatriculaView.fxml", Set.of("DISCENTE")),
    HISTORICO("Meu Histórico", "/com/ssqm/portal/view/HistoricoView.fxml", Set.of("DISCENTE")),
    TURMAS_DOCENTE("Minhas Turmas & Notas", "/com/ssqm/portal/view/LancamentoNotasView.fxml", Set.of("DOCENTE")),
    ESTRUTURA("Estrutura Acadêmica", "/com/ssqm/portal/view/EstruturaAcademicaView.fxml", Set.of("ADMIN", "COORDENADOR")),
    GOVERNANCA("Mandatos de Gestão", "/com/ssqm/portal/view/MandatosView.fxml", Set.of("ADMIN"));

    private final String tituloBotao;
    private final String caminhoFxml;
    private final Set<String> perfisPermitidos;

    MenuSistema(String tituloBotao, String caminhoFxml, Set<String> perfisPermitidos) {
        this.tituloBotao = tituloBotao;
        this.caminhoFxml = caminhoFxml;
        this.perfisPermitidos = perfisPermitidos;
    }

    public String getTituloBotao() {
        return tituloBotao;
    }

    public String getCaminhoFxml() {
        return caminhoFxml;
    }

    public static List<MenuSistema> obterMenusPorPerfil(String perfil) {
        return Arrays.stream(values())
                .filter(menu -> menu.perfisPermitidos.contains(perfil.toUpperCase()))
                .toList();
    }
}
```

### ./src/main/java/com/ssqm/portal/util/PathUtils.java
```java
package com.ssqm.portal.util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

public final class PathUtils {
    private static final String PASTA_DADOS = "data";
    private static final String NOME_APLICACAO = "SSQM";

    private PathUtils() {}

    public static Path getPastaDados() {
        Path pastaLocal = Path.of(System.getProperty("user.dir"), PASTA_DADOS).toAbsolutePath().normalize();
        if (prepararPasta(pastaLocal)) {
            return pastaLocal;
        }

        Path pastaAlternativa = obterPastaDoUsuario().toAbsolutePath().normalize();
        if (prepararPasta(pastaAlternativa)) {
            return pastaAlternativa;
        }

        throw new IllegalStateException("Não foi possível criar uma pasta de dados que se possa gravar para o Portal CELINA.");
    }

    public static Path getCaminhoArquivo(String nomeArquivo) {
        if (nomeArquivo == null || nomeArquivo.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do arquivo não pode ser vazio.");
        }

        Path pastaDados = getPastaDados();
        Path caminhoArquivo = pastaDados.resolve(nomeArquivo.trim()).normalize(); // há formas de não juntar o diretório da pasta com o do arquivo.
        if (caminhoArquivo.equals(pastaDados) || !caminhoArquivo.startsWith(getPastaDados())) {
            throw new IllegalArgumentException("Caminho inválido: fora do diretório de dados.");
        }

        return caminhoArquivo;
    }

    public static void escreverLinhasAtomicamente(Path destino, List<String> linhas) {
        if (destino == null) {
            throw new IllegalArgumentException("O caminho do destino não pode ser null.");
        }

        if (linhas == null) {
            throw new IllegalArgumentException("A lista de linhas não pode ser null.");
        }

        Path destinoNormalizado = destino.toAbsolutePath().normalize();
        if (Files.isDirectory(destinoNormalizado)) {
            throw new IllegalArgumentException("O caminho não é de um arquivo: " + destinoNormalizado);
        }

        Path diretorioPai = destinoNormalizado.getParent();
        if (diretorioPai == null) { // Verifica se é a raiz do disco
            throw new IllegalArgumentException("O arquivo deve possuir um diretório pai");
        }

        Path arqTemp = null;
        try {
            Files.createDirectories(diretorioPai);

            String nomeArqTemp = "tmp_" + destinoNormalizado.getFileName() + ".";
            arqTemp = Files.createTempFile(diretorioPai, nomeArqTemp, ".temp");

            Files.write(arqTemp, linhas, StandardCharsets.UTF_8);

            try {
                Files.move(arqTemp, destinoNormalizado, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(arqTemp, destinoNormalizado, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar o arquivo: " + destinoNormalizado, e);
        } finally {
            if (arqTemp != null) {
                try {
                    Files.deleteIfExists(arqTemp);
                } catch (IOException e) {
                    System.err.println("Arquivo " + arqTemp + " temporário não pôde ser apagado.");
                }
            }
        }
    }

    private static boolean prepararPasta(Path pasta) {
        try {
            Files.createDirectories(pasta);
            return Files.isDirectory(pasta) && Files.isWritable(pasta);
        } catch (IOException e) {
            return false;
        }
    }

    private static Path obterPastaDoUsuario() {
        String sistema = System.getProperty("os.name", "").toLowerCase();
        String home = System.getProperty("user.home");

        if (sistema.contains("win")) {
            String local = System.getenv("LOCALAPPDATA");
            if (local != null && !local.trim().isEmpty()) {
                return Paths.get(local, NOME_APLICACAO, PASTA_DADOS);
            }

            String roaming = System.getenv("APPDATA");
            if (roaming != null && !roaming.trim().isEmpty()) {
                return Paths.get(roaming, NOME_APLICACAO, PASTA_DADOS);
            }

            return Paths.get(home, NOME_APLICACAO, PASTA_DADOS);
        }

        if (sistema.contains("mac")) {
            return Paths.get(home, "Library", "Application Support", NOME_APLICACAO, PASTA_DADOS);
        }

        return Path.of(home, ".ssqm", PASTA_DADOS);
    }
}
```

### ./src/main/java/com/ssqm/portal/util/SecurityUtil.java
```java
package com.ssqm.portal.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class SecurityUtil {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERACOES = 600000;
    private static final int TAMANHO_SALT = 16;
    private static final int TAMANHO_HASH = 256;
    private static final int MAX_TAM_SENHA = 160;

    private static final SecureRandom GERADOR_ALEATORIO = new SecureRandom();

    private SecurityUtil() {}

    public static String gerarHash(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("A senha deve ser válida.");
        }
        char[] caracteres = senha.toCharArray();

        try {
            return gerarHash(caracteres);
        } finally {
            limparSenha(caracteres);
        }
    }

    public static String gerarHash(char[] senha) {
        if (senha == null || senha.length == 0 || senha.length > MAX_TAM_SENHA) {
            throw new IllegalArgumentException("A senha deve conter entre 1 e " + MAX_TAM_SENHA + " caracteres");
        }

        byte[] salt = new byte[TAMANHO_SALT];
        GERADOR_ALEATORIO.nextBytes(salt);

        try {
            byte[] hash = calcularHash(senha, salt, ITERACOES);

            String saltTexto = Base64.getEncoder().withoutPadding().encodeToString(salt);
            String hashTexto = Base64.getEncoder().withoutPadding().encodeToString(hash);

            return ALGORITMO + "$" + ITERACOES + "$" + saltTexto + "$" + hashTexto;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível gerar o hash da senha.", e);
        }
    }

    public static boolean verificarSenha(String senha, String hashArmazenado) {
        if (senha == null) {
            return false;
        }
        char[] caracteres = senha.toCharArray();

        try {
            return verificarSenha(caracteres, hashArmazenado);
        } finally {
            limparSenha(caracteres);
        }
    }

    public static boolean verificarSenha(char[] senha, String hashArmazenado) {
        if (senha == null || senha.length == 0 || senha.length > MAX_TAM_SENHA || hashArmazenado == null) {
            return false;
        }

        String[] partes = hashArmazenado.split("\\$", -1);
        if (partes.length != 4 || !ALGORITMO.equals(partes[0])) {
            return false;
        }

        int iteracoesArmazenadas;
        try {
            iteracoesArmazenadas = Integer.parseInt(partes[1]);
        } catch (NumberFormatException e) {
            return false;
        }

        if (iteracoesArmazenadas < 100_000 || iteracoesArmazenadas > 5_000_000) {
            return false;
        }

        try {
            byte[] salt = Base64.getDecoder().decode(partes[2]);
            byte[] hashOriginal = Base64.getDecoder().decode(partes[3]);

            if (salt.length != TAMANHO_SALT || hashOriginal.length != TAMANHO_HASH / 8) {
                return false;
            }

            byte[] hashInformado = calcularHash(senha, salt, iteracoesArmazenadas);
            return MessageDigest.isEqual(hashOriginal, hashInformado);
        } catch (IllegalArgumentException e) {
            return false;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível verificar a senha.", e);
        }
    }

    private static byte[] calcularHash(char[] senha, byte[] salt, int iteracoes) throws GeneralSecurityException {
        PBEKeySpec especificacao = new PBEKeySpec(senha, salt, iteracoes, TAMANHO_HASH);

        try {
            SecretKeyFactory fabrica = SecretKeyFactory.getInstance(ALGORITMO);
            return fabrica.generateSecret(especificacao).getEncoded();
        } finally {
            especificacao.clearPassword();
        }
    }

    public static void limparSenha(char[]... caracteres) {
        if (caracteres != null) {
            for (char[] c: caracteres) {
                if (c != null) {
                    Arrays.fill(c, '\0');
                }
            }
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/util/TimeUtils.java
```java
package com.ssqm.portal.util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public final class TimeUtils {

    private static final ZoneOffset FUSO_UTC_MENOS_3 = ZoneOffset.ofHours(-3);
    private static final Clock CLOCK = Clock.system(FUSO_UTC_MENOS_3);

    private static final DateTimeFormatter FORMATO_DATA_BR = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_DATA_HORA_BR = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_HORA_CURTA = DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private TimeUtils() {}

    public static Clock getClock() {
        return CLOCK;
    }

    public static LocalDate hoje() {
        return LocalDate.now(CLOCK);
    }

    public static LocalDate hoje(Clock clock) {
        return LocalDate.now(clock);
    }

    public static LocalDateTime agora() {
        return LocalDateTime.now(CLOCK);
    }

    public static LocalDateTime agora(Clock clock) {
        return LocalDateTime.now(clock);
    }

    public static OffsetDateTime agoraComOffset() {
        return OffsetDateTime.now(CLOCK);
    }

    public static Instant instanteAtual() {
        return CLOCK.instant();
    }



    public static String formatarDataIso(LocalDate data) {
        return (data == null) ? "" : data.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static LocalDate parseDataIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return LocalDate.parse(texto.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
    }



    public static String formatarHoraIso(LocalTime hora) {
        return (hora == null) ? "" : hora.format(FORMATO_HORA_CURTA);
    }

    public static LocalTime parseHoraIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return LocalTime.parse(texto.trim(), DateTimeFormatter.ISO_LOCAL_TIME);
    }



    public static String formatarOffsetDateTimeIso(OffsetDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.withOffsetSameInstant(FUSO_UTC_MENOS_3).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    public static OffsetDateTime parseOffsetDateTimeIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return OffsetDateTime.parse(texto.trim(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }



    public static String formatarDataBr(LocalDate data) {
        return (data == null) ? "" : data.format(FORMATO_DATA_BR);
    }

    public static LocalDate parseDataBr(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }

        return LocalDate.parse(texto.trim(), FORMATO_DATA_BR);
    }

    public static String formatarDataHoraBr(OffsetDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.withOffsetSameInstant(FUSO_UTC_MENOS_3).format(FORMATO_DATA_HORA_BR);
    }

    public static String formatarDataHoraBr(LocalDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.format(FORMATO_DATA_HORA_BR);
    }
}

```

### ./src/main/java/com/ssqm/portal/util/ValidadorSenhaUtil.java
```java
package com.ssqm.portal.util;

public class ValidadorSenhaUtil {
    private static final int TAMANHO_MINIMO = 8;
    private static final int TAMANHO_MAXIMO = 160;

    private ValidadorSenhaUtil() {}

    public static void validar(char[] senha) {
        if (senha == null) {
            throw new IllegalArgumentException("A senha não pode ser null.");
        }

        if (senha.length < TAMANHO_MINIMO || senha.length > TAMANHO_MAXIMO) {
            throw new IllegalArgumentException("A senha deve conter entre " + TAMANHO_MINIMO + " e " + TAMANHO_MAXIMO + " caracteres.");
        }

        boolean possuiLetra = false;
        boolean possuiDigito = false;

        for (char c: senha) {
            if (Character.isWhitespace(c) || Character.isISOControl(c)) {
                throw new IllegalArgumentException("A senha não pode conter espaços ou caracteres de controle.");
            }

            if (Character.isLetter(c)) {
                possuiLetra = true;
            }

            if (Character.isDigit(c)) {
                possuiDigito = true;
            }
        }

        if (!possuiLetra || !possuiDigito) {
            throw new IllegalArgumentException("A senha deve conter ao menos uma letra e um número.");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/util/VinculoAcesso.java
```java
package com.ssqm.portal.util;

public record VinculoAcesso(
    String tipoPerfil,      // Ex.: "DISCENTE", "DOCENTE", "COORDENADOR", "GESTOR"
    String titulo,          // Ex.: "Discente - Ciência da Computação"
    String subtitulo,       // Ex.: "Matrícula: 202410045 • Campus Vitória da Conquista"
    String referenciaId     // Ex.: ID do discente, servidor ou mandato de gestão
) {}
```

### ./src/main/java/com/ssqm/portal/view/factory/ViewFactory.java
```java
package com.ssqm.portal.view.factory;

import javafx.util.Callback;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ViewFactory implements Callback<Class<?>, Object> {
    private final Map<Class<?>, Supplier<?>> mapeadorConstrutorParametrizado = new HashMap<>();

    public <V> void registrar(Class<V> classView, Supplier<? extends V> fornecedor) {
        mapeadorConstrutorParametrizado.put(classView, fornecedor);
    }
    @Override
    public Object call(Class<?> tipoView) {
        Supplier<?> fornecedor = mapeadorConstrutorParametrizado.get(tipoView);

        if (fornecedor != null) {
            return fornecedor.get(); // Retorna o que está após a seta da função lambda.
        }

        try {
            return tipoView.getDeclaredConstructor().newInstance(); // Tenta criar com o construtor padrão.
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao instanciar a classe View no factory: " + tipoView.getName(), e);
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/CarregadorImagens.java
```java
package com.ssqm.portal.view.navigation.loaders;

import javafx.scene.image.Image;

import java.io.InputStream;

public class CarregadorImagens {
    private static final String CAMINHO_PASTA_IMAGES = "/com/ssqm/portal/images/";

    public static Image carregar(String nomeArquivo) throws IllegalStateException {
        String caminhoCompleto = CAMINHO_PASTA_IMAGES + nomeArquivo;
        InputStream stream = CarregadorImagens.class.getResourceAsStream(caminhoCompleto);

        if (stream == null) {
            throw new IllegalStateException("Nao foi possivel localizar a imagem.");
        }

        return new Image(stream);
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/ConfiguracaoRotas.java
```java
package com.ssqm.portal.view.navigation.loaders;

public record ConfiguracaoRotas(String caminhoPartindoDeFxmls, String titulo) {}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/ConteudoIo.java
```java
package com.ssqm.portal.view.navigation.loaders;

import javafx.scene.Parent;

public record ConteudoIo(String titulo, Parent root) {}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/InicializadorIo.java
```java
package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.iointerfaces.IoInterface;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.util.Callback;

import java.io.IOException;
import java.net.URL;

public class InicializadorIo {
    private static final String CAMINHO_PASTA_FXMLS = "/com/ssqm/portal/fxmls/";
    private static final String formato = ".fxml";
    private final Roteador roteador;
    private Callback<Class<?>, Object> controllerInicializador;

    public InicializadorIo(Roteador roteador) {
        this.roteador = roteador;
    }

    public void setControllerInicializador(Callback<Class<?>, Object> controllerInicializador) {
        this.controllerInicializador = controllerInicializador;
    }

    public ConteudoIo gerarIointerface(IoInterface destino, ParametroNavegacao parametro)
            throws IOException, IllegalStateException {
        ConfiguracaoRotas config = roteador.getConfiguracaoTela(destino);
        String caminhoCompleto = CAMINHO_PASTA_FXMLS + config.caminhoPartindoDeFxmls() + formato;

        URL enderecoFXML = getClass().getResource(caminhoCompleto);
        if (enderecoFXML == null) {
            throw new IOException("Arquivo FXML não encontrado no endereço: " + caminhoCompleto);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(enderecoFXML);
        if (controllerInicializador != null) {
            fxmlLoader.setControllerFactory(controllerInicializador);
        }

        Parent root = fxmlLoader.load();

        if (fxmlLoader.getController() == null) {
            System.err.println("\nAVISO: classe view (fxController) não encontrada no caminho: " + caminhoCompleto);
        }

        if (parametro != null) {
            if (fxmlLoader.getController() instanceof ViewControllerParametrizado<?> view) {
                view.controladorParametrizado().receberParametro(parametro);
            } else {
                throw new IllegalArgumentException("A tela " + destino.name() + " não aceita parâmetros (não implementa ViewControllerParametrizado).");
            }
        }

        return new ConteudoIo(config.titulo(), root);
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/PastaFXMLS.java
```java
package com.ssqm.portal.view.navigation.loaders;

public enum PastaFXMLS {
    DISCENTE("discente"), DOCENTE("docente"), TAE("tae");

    private final String pasta;

    PastaFXMLS(String pasta) {
        this.pasta = pasta;
    }

    public String getPasta() {
        return pasta;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/Roteador.java
```java
package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.iointerfaces.*;
import com.ssqm.portal.controller.navigation.iointerfaces.IoInterface;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;

import java.util.HashMap;
import java.util.Map;

public class Roteador {
    private final Map<IoInterface, ConfiguracaoRotas> roteador = new HashMap<>();

    public Roteador() {
        mapearTelasRaiz();
        mapearModais();
        mapearSubTelas();
    }

    private void mapearTelasRaiz() {
        roteador.putAll(Map.ofEntries(
                parRoteador(TelaDestino.LOGIN, "Portal SSQM - Login"),
                parRoteador(TelaDestino.TROCA_SENHA_OBRIGATORIA, "Troque sua senha"),
                parRoteador(TelaDestino.RECUPERAR_SENHA, "Recuperar Senha"),
                parRoteador(TelaDestino.VISUALIZADOR_DOC, "Visualizar Documento"),
                parRoteador(TelaDestino.DISCENTE_SHELL, "Portal do Aluno", PastaFXMLS.DISCENTE),
                parRoteador(TelaDestino.DOCENTE_SHELL, "Portal do Professor", PastaFXMLS.DOCENTE),
                parRoteador(TelaDestino.TAE_SHELL, "Portal Administrativo", PastaFXMLS.TAE)
        ));
    }

    private void mapearModais() {
        roteador.putAll(Map.ofEntries(
                parRoteador(JanelaDestino.SELECIONAR_PERFIL, "Selecionar Perfil"),
                parRoteador(JanelaDestino.NOVO_PROTOCOLO, "Novo protocolo", PastaFXMLS.DISCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_FREQUENCIA, "Lancar Frequencia", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_NOTAS, "Lancar Notas", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.CADASTRO_DISCENTE, "Cadastrar Aluno", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_DOCENTE, "Cadastrar Professor", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_TAE, "Cadastrar Técnico", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CADASTRO_DISCIPLINA, "Cadastrar Disciplina", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CRIAR_TURMA, "Criar Turma", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.MATRIZ_CURRICULAR, "Matriz Curricular", PastaFXMLS.TAE)
        ));
    }

    private void mapearSubTelas() {
        addSubTela(SubTelaDiscenteDestino.values(), PastaFXMLS.DISCENTE);
        addSubTela(SubTelaDocenteDestino.values(), PastaFXMLS.DOCENTE);
        addSubTela(SubTelaTAEDestino.values(), PastaFXMLS.TAE);
    }

    public ConfiguracaoRotas getConfiguracaoTela(IoInterface destino) throws IllegalArgumentException {
        ConfiguracaoRotas config = roteador.get(destino);

        if (config == null) {
            throw new IllegalArgumentException("Nao ha endereco mapeado para esse destino.");
        }

        return config;
    }

    private void addSubTela(SubTela[] subTelas, PastaFXMLS pasta) {
        for (SubTela s: subTelas) {
            roteador.put(s, new ConfiguracaoRotas(pasta.getPasta() + "/" + getFxmlEquivalente(s), null));
        }
    }

    private String getFxmlEquivalente(IoInterface tela) {
        return tela.name().toLowerCase().replace('_', '-');
    }

    private Map.Entry<IoInterface, ConfiguracaoRotas> parRoteador(IoInterface tela, String titulo) {
        return Map.entry(tela, new ConfiguracaoRotas(getFxmlEquivalente(tela), titulo));
    }

    private Map.Entry<IoInterface, ConfiguracaoRotas> parRoteador(IoInterface tela, String titulo, PastaFXMLS pasta) {
        return Map.entry(tela, new ConfiguracaoRotas(pasta.getPasta() + "/" + getFxmlEquivalente(tela), titulo));
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/loaders/ViewControllerParametrizado.java
```java
package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public interface ViewControllerParametrizado<P extends ParametroNavegacao> {
    ControllerParametrizado<P> controladorParametrizado();
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/Cena.java
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import javafx.scene.Scene;

public record Cena(TelaDestino tela, Scene scene, String titulo) {}
```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/DimensaoModal.java
```java
package com.ssqm.portal.view.navigation.managers;

public enum DimensaoModal {
    SIMPLES(450, 300),
    INTERMEDIARIO(900, 600),
    COMPLEXO(1024, 650);

    private final double width, height;

    private DimensaoModal(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorAlerts.java
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.PrintWriter;
import java.io.StringWriter;

public class GerenciadorAlerts implements ExibidorMensagem {

    private final Stage primaryStage;

    public GerenciadorAlerts(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void exibirInfo(String cabecalho, String conteudo) {
        gerarAlert(Alert.AlertType.INFORMATION, "INFORMACAO", cabecalho, conteudo).showAndWait();
    }

    @Override
    public void exibirAviso(String cabecalho, String conteudo) {
        gerarAlert(Alert.AlertType.WARNING, "AVISO", cabecalho, conteudo).showAndWait();
    }

    @Override
    public void exibirErro(String cabecalho, String conteudo) {
        gerarAlert(Alert.AlertType.ERROR, "ERRO", cabecalho, conteudo).showAndWait();
    }

    @Override
    public void exibirErro(String cabecalho, String conteudo, Throwable excecaoDisparada) {
        Alert alert = gerarAlert(Alert.AlertType.ERROR, "ERRO NO SISTEMA", cabecalho, conteudo);

        if (excecaoDisparada != null) {
            criarMostrarDetalhesAlert(alert, excecaoDisparada);

            System.err.println("\n===========================\nERRO: " + cabecalho + " - " + excecaoDisparada.getMessage());
            excecaoDisparada.printStackTrace();
            System.err.println("===========================\n");
        }

        alert.showAndWait();
    }

    @Override
    public boolean exibirConfirmacao(String cabecalho, String conteudo) {
        ButtonType btnConfirmar = gerarAlert(Alert.AlertType.CONFIRMATION, "CONFIRMAÇÃO", cabecalho, conteudo).showAndWait().orElse(ButtonType.CANCEL);
        return btnConfirmar == ButtonType.OK;
    }

    private Alert gerarAlert(Alert.AlertType type, String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);

        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);

        Window palcoDono = JanelaEmUso.getJanelaEmUso(primaryStage);

        if (palcoDono.isShowing()) {
            alert.initOwner(palcoDono);
        }

        return alert;
    }

    private void criarMostrarDetalhesAlert(Alert alert, Throwable excecao) {
        StringWriter sw = new StringWriter(); // Para capturar o texto da exceção em vez de dispará-la no terminal.
        try (PrintWriter writer = new PrintWriter(sw)) {
            excecao.printStackTrace(writer);
        }

        TextArea txaErro = new TextArea(sw.toString());
        txaErro.setEditable(false);
        txaErro.setPrefRowCount(12);

        // As linhas abaixo são para que o erro ocupe o espaço disponível.
        txaErro.setMaxHeight(Double.MAX_VALUE);
        txaErro.setMaxWidth(Double.MAX_VALUE);
        GridPane.setVgrow(txaErro, Priority.ALWAYS);
        GridPane.setHgrow(txaErro, Priority.ALWAYS);

        GridPane gdExpansivel = new GridPane();
        gdExpansivel.setMaxWidth(Double.MAX_VALUE);
        gdExpansivel.setMaxHeight(Double.MAX_VALUE);
        gdExpansivel.add(txaErro, 0, 0);

        alert.getDialogPane().setExpandableContent(gdExpansivel);
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorCenas.java
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.*;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorCenas implements NavegadorTelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private final RegistradorBorderPaneSubTelas registrador;
    private final NavegadorJanelas navegadorJanelas;

    private Deque<Cena> pilhaCenas = new ArrayDeque<>();
    private Stage primaryStage;
    private int inicialWidth, inicialHeight;

    public GerenciadorCenas(ExibidorMensagem exibidor, InicializadorIo inicializador, RegistradorBorderPaneSubTelas registrador,
                            NavegadorJanelas navegadorJanelas, Stage primaryStage, int width, int height, int minWidth, int minHeight) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
        this.registrador = registrador;
        this.navegadorJanelas = navegadorJanelas;
        configurarPrimaryStage(primaryStage, width, height, minWidth, minHeight);
    }

    private void configurarPrimaryStage(Stage primaryStage, int width, int height, int minWidth, int minHeight) throws IllegalArgumentException {
        if (primaryStage == null) {
            throw new IllegalArgumentException("O stage principal deve ser uma instância.");
        }
        if (!(width >= minWidth && height >= minHeight && minWidth > 0 && minHeight > 0)) {
            throw new IllegalArgumentException("Valor invalido de largura e/ou altura da janela.");
        }

        this.primaryStage = primaryStage;
        this.inicialWidth = width;
        this.inicialHeight = height;
        this.primaryStage.setMinWidth(minWidth);
        this.primaryStage.setMinHeight(minHeight);
    }

    @Override
    public boolean irParaTela(TelaDestino destino) {
        return configurarTelaIO(destino, null);
    }

    @Override
    public boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro) {
        return configurarTelaIO(destino, parametro);
    }

    @Override
    public boolean temTelaAnterior() {
        return pilhaCenas.size() > 1;
    }

    @Override
    public boolean voltarTelaAnterior() {
        if (!temTelaAnterior()) {
            return false;
        }

        Cena cenaAtual = pilhaCenas.pop(), cenaAnterior = pilhaCenas.peek();

        try {
            if (cenaAnterior == null) {
                throw new IllegalStateException("Cena anterior não válida.");
            }

            aplicarCena(cenaAnterior.scene(), cenaAnterior.titulo());
            return true;

        } catch (IllegalStateException e) {
            pilhaCenas.push(cenaAtual); // Se a operação deu errado, volte a tela que estava antes
            String preenchimento = (cenaAnterior == null) ? " " : ": " + cenaAnterior.titulo();
            exibidor.exibirErro("Nao foi possivel voltar a tela" + preenchimento, "Contate o suporte para solucionar.", e);
        }

        return false;
    }

    @Override
    public void reiniciarHistoricoTelas(TelaDestino destino) {
        reiniciarHistoricoTelas(destino, null);
    }

    @Override
    public void reiniciarHistoricoTelas(TelaDestino destino, ParametroNavegacao parametro) {
        navegadorJanelas.reiniciarHistoricoJanelas();
        registrador.limparBorderPane();

        Deque<Cena> pilhaReserva = new ArrayDeque<>(pilhaCenas);
        pilhaCenas.clear();
        if (irParaTela(destino, parametro)) {
            pilhaReserva.clear();
        } else {
            pilhaCenas = new ArrayDeque<>(pilhaReserva);
        }
    }

    private void aplicarCena(Scene scene, String titulo) {
        if (!primaryStage.isShowing()) {
            primaryStage.setScene(scene);
            primaryStage.setTitle(titulo);

            primaryStage.setWidth(inicialWidth);
            primaryStage.setHeight(inicialHeight);

            primaryStage.show();
            primaryStage.centerOnScreen();
            return;
        }

        double width = primaryStage.getWidth(), height = primaryStage.getHeight();
        boolean maximizada = primaryStage.isMaximized();

        primaryStage.setScene(scene);
        primaryStage.setTitle(titulo);

        if (maximizada) {
            primaryStage.setMaximized(true);
        } else {
            primaryStage.setWidth(width);
            primaryStage.setHeight(height);

        }
    }

    private boolean configurarTelaIO(TelaDestino destino, ParametroNavegacao parametro) {
        if (!pilhaCenas.isEmpty() && pilhaCenas.peek().tela().equals(destino) && parametro == null) {
            return true; // Proteção contra duplo clique
        }

        ConteudoIo conteudoIO = null;
        try {
            conteudoIO = inicializador.gerarIointerface(destino, parametro);
            Scene novaScene = new Scene(conteudoIO.root());

            aplicarCena(novaScene, conteudoIO.titulo());
            pilhaCenas.push(new Cena(destino, novaScene, conteudoIO.titulo()));

            return true;

        } catch (IOException | IllegalStateException | IllegalArgumentException e) {
            String titulo = (conteudoIO != null && conteudoIO.titulo() != null) ? conteudoIO.titulo() : destino.name();
            exibidor.exibirErro("Nao foi possivel exibir a tela: " + titulo, "Contate o suporte para solucionar.", e);
            return false;
        }
    }
}
```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorPalcos.java
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.event.EventHandler;

import java.io.IOException;
import java.util.*;

public class GerenciadorPalcos implements NavegadorJanelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private final Stage stage;
    private final Map<JanelaDestino, Stage> palcosPorJanela = new LinkedHashMap<>();

    public GerenciadorPalcos(InicializadorIo inicializador, ExibidorMensagem exibidor, Stage stage) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
        this.stage = stage;
    }

    @Override
    public boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai) {
        return configurarJanelaIO(destino, bloquearJanelaPai, null);
    }

    @Override
    public boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro) {
        return configurarJanelaIO(destino, bloquearJanelaPai, parametro);
    }

    @Override
    public void fecharJanela(JanelaDestino janela) {
        Stage palco = palcosPorJanela.remove(janela);
        if (palco != null && palco.isShowing()) {
            palco.close();
        }
    }

    @Override
    public void reiniciarHistoricoJanelas() {
        for (Stage palco: List.copyOf(palcosPorJanela.values())) {
            palco.close();
        }

        palcosPorJanela.clear();
    }

    private DimensaoModal tradutorModal(JanelaDestino destino) {
        switch (destino.getComplexidade()) {
            case SIMPLES:
                return DimensaoModal.SIMPLES;
            case INTERMEDIARIO:
                return DimensaoModal.INTERMEDIARIO;
            case COMPLEXO:
                return DimensaoModal.COMPLEXO;
            default:
                throw new IllegalArgumentException("Complexidade de janela inválida.");
        }
    }

    private boolean configurarJanelaIO(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro) {
        Stage palcoExistente = palcosPorJanela.get(destino);
        if (palcoExistente != null) {
            if (parametro != null) {
                exibidor.exibirAviso("Janela já aberta", "Feche a janela para abrir com outros dados.");
                return false;
            }

            palcoExistente.toFront();
            return true;
        }

        try {
            DimensaoModal dimensao = tradutorModal(destino);
            ConteudoIo conteudo = inicializador.gerarIointerface(destino, parametro);

            Stage novoStage = new Stage();
            novoStage.setMinWidth(dimensao.getWidth());
            novoStage.setWidth(dimensao.getWidth());
            novoStage.setMinHeight(dimensao.getHeight() + 32);
            novoStage.setHeight(dimensao.getHeight() + 32);

            novoStage.setTitle(conteudo.titulo());
            novoStage.setScene(new Scene(conteudo.root()));

            if (bloquearJanelaPai) {
                novoStage.initModality(Modality.WINDOW_MODAL);
                novoStage.initOwner(JanelaEmUso.getJanelaEmUso(stage));
            }

            novoStage.setOnHidden(new EventHandler<WindowEvent>() {
                @Override
                public void handle(WindowEvent event) {
                    palcosPorJanela.remove(destino);
                }
            });
            novoStage.show();

            palcosPorJanela.put(destino, novoStage);
            return true;

        } catch (IOException e) {
            exibidor.exibirErro("Não foi possível abrir a janela: " + destino.name(), "Contate o suporte.", e);
        } catch (Exception e) {
            exibidor.exibirErro("Erro ao tentar criar a janela: " + destino.name(), "Contate o suporte.", e);
        }

        return false;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorSubBorderPane.java
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class GerenciadorSubBorderPane implements NavegadorSubTelas, RegistradorBorderPaneSubTelas {
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;
    private BorderPane borderPane;

    public GerenciadorSubBorderPane(InicializadorIo inicializador, ExibidorMensagem exibidor) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
    }

    @Override
    public void registrarBorderPane(BorderPane borderPane) {
        this.borderPane = borderPane;
    }

    @Override
    public void limparBorderPane() {
        this.borderPane = null;
    }

    @Override
    public boolean mudarSubTelaCentral(SubTela destino) {
        return configurarSubTelaIO(destino, null);
    }

    @Override
    public boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro) {
        return configurarSubTelaIO(destino, parametro);
    }

    private boolean configurarSubTelaIO(SubTela destino, ParametroNavegacao parametro) {
        if (borderPane == null) {
            exibidor.exibirErro("Erro ao tentar mudar a tela", "Sem conteiner definido, contate o suporte.");
            return false;
        }

        try {
            ConteudoIo conteudo = inicializador.gerarIointerface(destino, parametro);
            borderPane.setCenter(conteudo.root());
            return true;

        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            exibidor.exibirErro("Erro ao tentar trocar a tela.", "contate o suporte.", e);
        }

        return false;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/managers/JanelaEmUso.java
```java
package com.ssqm.portal.view.navigation.managers;

import javafx.stage.Stage;
import javafx.stage.Window;

final class JanelaEmUso {
    private JanelaEmUso() {}

    static Window getJanelaEmUso(Stage primaryStage) {
        for (Window w: Window.getWindows()) {
            if (w instanceof Stage && w.isFocused()) {
                return w;
            }
        }

        return primaryStage;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/navigation/RegistradorBorderPaneSubTelas.java
```java
package com.ssqm.portal.view.navigation;

import javafx.scene.layout.BorderPane;

public interface RegistradorBorderPaneSubTelas {
    void registrarBorderPane(BorderPane borderPane);
    void limparBorderPane();
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/BoletimView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.BoletimController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.BoletimPeriodoNav;
import com.ssqm.portal.view.navigation.loaders.CarregadorImagens;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class BoletimView implements ViewControllerParametrizado<BoletimPeriodoNav> {
    private final BoletimController controller;

    @FXML private ImageView imgComico;
    @FXML private Label lbMensagemSingela;

    public BoletimView(BoletimController controller) {
        this.controller = controller;
    }

    public void OnPrintButtonClick() {
        try {
            Image print = CarregadorImagens.carregar("imagemComica.png");
            imgComico.setImage(print);
            lbMensagemSingela.setText("\"Devo tanto ao banco que se chamar alguém de meu bem o banco toma\"");

        } catch (IllegalStateException e) {
            controller.alertarImpossibilidadeOperacao(e);
        }
    }

    @Override
    public BoletimController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/DiscenteHomeView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteHomeController;

public class DiscenteHomeView {
    private final DiscenteHomeController controller;

    public DiscenteHomeView(DiscenteHomeController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/DiscenteShellView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;


import java.util.List;

public class DiscenteShellView extends ShellView {
    private final DiscenteShellController controller;

    @FXML private Button btnHome, btnBoletim, btnHorarios, btnHistorico;
    @FXML private Button btnMatricula, btnProtocolos, btnSair, btnPerfil;
    @FXML private BorderPane bpaneShellDiscente;
    @FXML private VBox vboxMenu;

    public DiscenteShellView(DiscenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnSair)){
            controller.voltar();
        }
    }

    @FXML 
    public void OnProtocolosButtonClick(ActionEvent event){
        if (selecionarBotaoMenu(btnProtocolos)) {
            controller.acessarProtocolos();
        }
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHome)) {
            controller.irParaHome();
        }
    }

    @FXML
    public void OnBoletimButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnBoletim)) {
            controller.acessarBoletim();
        }
    }

    @FXML
    public void OnHorariosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHorarios)) {
             controller.acessarHorarios();
        }
    }

    @FXML
    public void OnHistoricoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHistorico)) {
            controller.acessarHistorico();
        }
    }

    @FXML
    public void OnMatriculaButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnMatricula)) {
            controller.acessarMatricula();
        }
    }

    @FXML 
    public void OnPerfilButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnPerfil)){
            controller.acessarPerfil();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDiscente, List.of(btnHome, btnBoletim, btnHorarios, btnHistorico, btnMatricula, btnProtocolos, btnSair, btnPerfil));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
        vboxMenu.prefWidthProperty().bind(bpaneShellDiscente.widthProperty().multiply(0.26));
    }
}
```

### ./src/main/java/com/ssqm/portal/view/views/discente/HistoricoView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.HistoricoController;

public class HistoricoView {
    private final HistoricoController controller;

    public HistoricoView(HistoricoController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/HorariosView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.HorariosController;

public class HorariosView {
    private final HorariosController controller;

    public HorariosView(HorariosController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/MatriculaView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.MatriculaController;

public class MatriculaView {
    private final MatriculaController controller;

    public MatriculaView(MatriculaController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/NovoProtocoloView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.NovoProtocoloController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.TipoProtocoloNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class NovoProtocoloView implements ViewControllerParametrizado<TipoProtocoloNav> {
    private final NovoProtocoloController controller;

    public NovoProtocoloView(NovoProtocoloController controller) {
        this.controller = controller;
    }

    @Override
    public NovoProtocoloController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/PerfilDiscenteView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.PerfilDiscenteController;

public class PerfilDiscenteView {
    private final PerfilDiscenteController controller;

    public PerfilDiscenteView(PerfilDiscenteController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/discente/ProtocoloDiscenteView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.ProtocoloDiscenteController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class ProtocoloDiscenteView {
    private final ProtocoloDiscenteController controller;

    public ProtocoloDiscenteView(ProtocoloDiscenteController controller) {
        this.controller = controller;
    }

    @FXML
    private final ComboBox<String> cbTipoRequerimento = new ComboBox<>();

    @FXML 
    public void initialize() {
        ObservableList<String> opcoes = FXCollections.observableArrayList(
            "Trancamento de Disciplina",
            "Revisão de Nota / Prova",
            "Segunda Chamada de Avaliação",
            "Declaração de Vínculo",
            "Histórico Escolar Atualizado",
            "Aproveitamento de Estudos / Equivalência",
            "Isenção de Disciplina",
            "Revisão de Faltas",
            "Outros Assuntos / Requerimento Geral"
        );

        cbTipoRequerimento.setItems(opcoes);
    }

    @FXML
    public void OnNovoProtocoloButtonClick() {
        controller.criarNovoProtocolo();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/AvisoView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.AvisoController;

public class AvisoView {
    private final AvisoController controller;

    public AvisoView(AvisoController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/ConteudoView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.ConteudoController;

public class ConteudoView {
    private final ConteudoController controller;

    public ConteudoView(ConteudoController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/DetalheTurmaView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.DetalheTurmaController;
import com.ssqm.portal.controller.navigation.parameters.DetalheTurmaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class DetalheTurmaView implements ViewControllerParametrizado<DetalheTurmaNav> {
    private final DetalheTurmaController controller;

    public DetalheTurmaView(DetalheTurmaController controller) {
        this.controller = controller;
    }

    @Override
    public DetalheTurmaController controladorParametrizado() {
        return controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/DocenteHomeView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.DocenteHomeController;

public class DocenteHomeView {
    private final DocenteHomeController controller;

    public DocenteHomeView(DocenteHomeController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/DocenteShellView.java
```java
package com.ssqm.portal.view.views.docente;

import java.util.List;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;

    @FXML private Button btnHome, btnConteudo, btnLancamentoFreq, btnLancamentoNotas,btnAvisos,btnPerfil;
    // @FXML
    // private Button avisos;
    @FXML private Button btnTurmas, btnSair;
    @FXML private BorderPane bpaneShellDocente;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }
    @FXML 
    public void OnPerfilButtonClick(ActionEvent event){
        if(selecionarBotaoMenu(btnPerfil)){
            controller.irParaPerfilDocente();
        }
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnSair)) {
            controller.voltar();
        }
    }

    @FXML
    public void OnHomeButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnHome)) {
            controller.irParaHome();
        }
    }

    @FXML
    public void OnTurmasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnTurmas)) {
            controller.irParaTurmas();
        }
    }

    @FXML
    public void OnLancamentoNotasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnLancamentoNotas)) {
            controller.abrirLancamentoNotas();
        }
    }

    @FXML
    public void OnLancamentoFreqButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnLancamentoFreq)) {
            controller.abrirLancamentoFreq();
        }
    }

    @FXML
    public void OnConteudoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnConteudo)) {
            controller.irParaConteudo();
        }
    }
    @FXML
    public void OnAvisosButtonClick(ActionEvent event){
        if(selecionarBotaoMenu(btnAvisos)){
            controller.irParaAvisos();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDocente,
                List.of(btnHome, btnTurmas, btnLancamentoNotas, btnLancamentoFreq, btnConteudo,btnAvisos ,btnSair));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }

}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/LancamentoFrequenciaView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoFrequenciaController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.LancamentoFrequenciaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class LancamentoFrequenciaView implements ViewControllerParametrizado<LancamentoFrequenciaNav> {
    private final LancamentoFrequenciaController controller;

    public LancamentoFrequenciaView(LancamentoFrequenciaController controller) {
        this.controller = controller;
    }

    @Override
    public LancamentoFrequenciaController controladorParametrizado() {
        return controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/LancamentoNotasView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoNotasController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.LancamentoNotasNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.StringConverter;
import javafx.util.Callback;
import javafx.event.EventHandler;
import javafx.beans.value.ObservableValue;
import javafx.util.converter.DefaultStringConverter;
import javafx.util.converter.DoubleStringConverter;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasView implements ViewControllerParametrizado<LancamentoNotasNav> {
    private final LancamentoNotasController controller;

    @FXML private Button btnCancelar;
    @FXML private Button btnLancar1, btnLancar2, btnLancar3;

    @FXML private TableView<Object[]> tblNotas1, tblNotas2, tblNotas3;

    @FXML private TableColumn<Object[], String> col1Aluno;
    @FXML private TableColumn<Object[], Double> col1Nota1, col1Nota2, col1Nota3;

    public LancamentoNotasView(LancamentoNotasController controller) {
        this.controller = controller;
    }

    @FXML
    public void OnCancelarButtonClick() {
        controller.avisarErroPapel();
    }

    @FXML
    public void OnLancarButtonClick() {
        if (temAlteracao()) {
            controller.avisarDesvioFuncao();
        } else {
            controller.avisarDocenteAusenciaPreenchimento();
        }
    }

    @FXML
    public void initialize() {
        col1Aluno.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Object[], String> celula) {
                return new SimpleStringProperty((String) celula.getValue()[0]);
            }
        });
        col1Nota1.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[1]);
            }
        });
        col1Nota2.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[2]);
            }
        });
        col1Nota3.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Object[], Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Object[], Double> celula) {
                return new SimpleObjectProperty<Double>((Double) celula.getValue()[3]);
            }
        });

        tornarColunaEditavel(col1Aluno, 0, new DefaultStringConverter());
        tornarColunaEditavel(col1Nota1, 1, new DoubleStringConverter());
        tornarColunaEditavel(col1Nota2, 2, new DoubleStringConverter());
        tornarColunaEditavel(col1Nota3, 3, new DoubleStringConverter());

        ObservableList<Object[]> dadosObservados = FXCollections.observableArrayList(controller.getRelacaoNotas());
        tblNotas1.setItems(dadosObservados);
    }

    private boolean temAlteracao() {
        List<Object[]> atual = tblNotas1.getItems(), original = controller.getRelacaoNotas();

        if (atual.size() != original.size()) {
            return true;
        }

        for (int i = 0; i < atual.size(); i++) {
            if (!Arrays.deepEquals(atual.get(i), original.get(i))) {
                return true;
            }
        }

        return false;
    }

    private <T> void tornarColunaEditavel(TableColumn<Object[], T> coluna, int indice, StringConverter<T> conversor) {
        coluna.setCellFactory(TextFieldTableCell.forTableColumn(conversor));

        coluna.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Object[], T>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Object[], T> evento) {
                Object[] linha = evento.getRowValue();
                linha[indice] = evento.getNewValue();
            }
        });
    }

    @Override
    public LancamentoNotasController controladorParametrizado() {
        return controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/PerfilDocenteView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.PerfilDocenteController;

public class PerfilDocenteView {
    private final PerfilDocenteController controller;

    public PerfilDocenteView(PerfilDocenteController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/docente/TurmasView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.TurmasController;

public class TurmasView {
    private final TurmasController controller;

    public TurmasView(TurmasController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/LoginView.java
```java
package com.ssqm.portal.view.views;

import org.kordamp.ikonli.javafx.FontIcon;

import com.ssqm.portal.controller.controllers.LoginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginView {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtSenhaOculta;
    @FXML
    private TextField txtSenhaVisivel;
    @FXML
    private FontIcon iconeOlhoSenha;

    private boolean senhaVisivel = false;

    @FXML
    public void initialize() {
        txtSenhaVisivel.textProperty().bindBidirectional(txtSenhaOculta.textProperty());
    }

    @FXML
    private void onAlternarSenhaClick(ActionEvent event) {
        senhaVisivel = !senhaVisivel;

        txtSenhaVisivel.setVisible(senhaVisivel);
        txtSenhaVisivel.setManaged(senhaVisivel);

        txtSenhaOculta.setVisible(!senhaVisivel);
        txtSenhaOculta.setManaged(!senhaVisivel);

        if (senhaVisivel) {
            iconeOlhoSenha.setIconLiteral("fas-eye-slash");
            txtSenhaVisivel.requestFocus();
            txtSenhaVisivel.positionCaret(txtSenhaVisivel.getText().length());
        } else {
            iconeOlhoSenha.setIconLiteral("fas-eye");
            txtSenhaOculta.requestFocus();
            txtSenhaOculta.positionCaret(txtSenhaOculta.getText().length());
        }
    }

    private final LoginController controller;

    @FXML
    private Label welcomeText;

    public LoginView(LoginController controller) {
        this.controller = controller;
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.fazerLogin();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/RecuperarSenhaView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.RecuperarSenhaController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;

public class RecuperarSenhaView {

    private final RecuperarSenhaController controller;

    @FXML private PasswordField pwfNovaSenha;
    @FXML private PasswordField pwfConfirmacaoSenha;

    public RecuperarSenhaView(RecuperarSenhaController controller) {
        this.controller = controller;
    }

    @FXML
    void OnSalvarButtonClick(ActionEvent event) {
        char[] novaSenha = pwfNovaSenha.getText().toCharArray();
        char[] confirmacao = pwfConfirmacaoSenha.getText().toCharArray();
        controller.redefinirSenhaObrigatoria(novaSenha, confirmacao);
        pwfNovaSenha.clear();
        pwfConfirmacaoSenha.clear();
    }

    @FXML
    void OnCancelarButtonClick(ActionEvent event) {
        controller.cancelar();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/SelecionarPerfilView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.List;

public class SelecionarPerfilView {

    public enum TipoPerfil {
        DISCENTE("Discente", "fas-user-graduate"),
        DOCENTE("Docente", "fas-chalkboard-teacher"),
        TAE("TAE", "far-address-card");

        private final String rotulo;
        private final String iconLiteral;

        TipoPerfil(String rotulo, String iconLiteral) {
            this.rotulo = rotulo;
            this.iconLiteral = iconLiteral;
        }

        public String getRotulo() {
            return rotulo;
        }

        public String getIconLiteral() {
            return iconLiteral;
        }
    }

    private final SelecionarPerfilController controller;

    private Button perfilClicado = null;
    private TipoPerfil tipoSelecionado = null;

    @FXML
    private HBox containerPerfis;

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    public void carregarPerfis(List<TipoPerfil> perfisDisponiveis) {
        containerPerfis.getChildren().clear();
        perfilClicado = null;
        tipoSelecionado = null;

        for (TipoPerfil tipo : perfisDisponiveis) {
            Button botao = criarBotaoPerfil(tipo);
            containerPerfis.getChildren().add(botao);
        }
    }

    private Button criarBotaoPerfil(TipoPerfil tipo) {
        Button btn = new Button(tipo.getRotulo());
        btn.setAlignment(Pos.BOTTOM_CENTER);
        btn.setContentDisplay(ContentDisplay.TOP);
        btn.setPrefSize(100.0, 92.0);
        btn.setMinSize(Button.USE_PREF_SIZE, Button.USE_PREF_SIZE);
        btn.setFont(Font.font("Yu Gothic UI Regular", 12.0));
        btn.setCursor(Cursor.HAND);
        HBox.setHgrow(btn, Priority.NEVER);

        FontIcon icon = new FontIcon(tipo.getIconLiteral());
        icon.setIconSize(45);
        btn.setGraphic(icon);

        DropShadow sombra = new DropShadow();
        sombra.setOffsetY(4.0);
        sombra.setColor(Color.color(0.725, 0.725, 0.725));
        btn.setEffect(sombra);

        aplicarEstilo(btn, false);

        btn.setOnAction(event -> selecionarPerfil(btn, tipo));
        return btn;
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    public void initialize() {
        carregarPerfis(controller.getPerfisDisponiveis());
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        if (tipoSelecionado == null) {
            controller.alertarAusenciaPreenchimento();
            return;
        }

        switch (tipoSelecionado) {
            case DISCENTE -> controller.entrarDiscente();
            case DOCENTE -> controller.entrarDocente();
            case TAE -> controller.entrarTAE();
        }
    }
    private void selecionarPerfil(Button botao, TipoPerfil tipo) {
        if (perfilClicado == botao) {
            aplicarEstilo(botao, false);
            perfilClicado = null;
            tipoSelecionado = null;
            return;
        }
        if (perfilClicado != null) {
            aplicarEstilo(perfilClicado, false);
        }

        aplicarEstilo(botao, true);
        perfilClicado = botao;
        tipoSelecionado = tipo;
    }

    private void aplicarEstilo(Button botao, boolean selecionado) {
        String corFundo = selecionado ? "#555555" : "#f0f0eb";
        String corTextoEIcone = selecionado ? "dodgerblue" : "#000000";

        botao.setStyle(String.format(
                "-fx-background-color: %s; -fx-text-fill: %s; -fx-background-radius: 8;",
                corFundo, corTextoEIcone));

        if (botao.getGraphic() instanceof FontIcon iconeGraphic) {
            iconeGraphic.setIconColor(Color.web(corTextoEIcone));
        }
    }
}
```

### ./src/main/java/com/ssqm/portal/view/views/ShellView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.util.List;

import org.kordamp.ikonli.javafx.FontIcon;

public abstract class ShellView {
    private final RegistradorBorderPaneSubTelas registrador; 
    private List <Button> botoesMenu;

    private Button botaoAtivo;

    protected ShellView(RegistradorBorderPaneSubTelas registrador){
        this.registrador = registrador;
    }

    protected void configurarShell(BorderPane borderPaneCentral, List<Button> botoesMenu) {
        registrador.registrarBorderPane(borderPaneCentral);
        this.botoesMenu = botoesMenu;
    }

    protected boolean selecionarBotaoMenu(Button botaoClicado) {
        if (botaoClicado == null || botaoClicado == botaoAtivo) {
            return false;
        }

        String estiloBase = "-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;";
        if (botoesMenu != null) {
            // Para desmarcar todos os botões da lista:
            for (Button btn : botoesMenu) {

                btn.setStyle(estiloBase + "-fx-text-fill: #f0f0eb;");

                if (btn.getParent() instanceof HBox hbox && hbox.getChildren().getFirst() instanceof FontIcon icone) {
                    icone.setIconColor(Color.web("#f0f0eb"));
                }
            }
        }

        // Para destacar o texto e o ícone do botão selecionado em azul:
        botaoClicado.setStyle(estiloBase + "-fx-text-fill: dodgerblue;");
        if (botaoClicado.getParent() instanceof HBox hbox && hbox.getChildren().getFirst() instanceof FontIcon icone) {
            icone.setIconColor(Color.DODGERBLUE);
        }

        this.botaoAtivo = botaoClicado;
        return true;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CadastroDiscenteView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroDiscenteView implements ViewControllerParametrizado<EditarDiscenteNav> {
    private final CadastroDiscenteController controller;

    public CadastroDiscenteView(CadastroDiscenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDiscenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CadastroDisciplinaView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDisciplinaController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.EditarDisciplinaNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroDisciplinaView implements ViewControllerParametrizado<EditarDisciplinaNav> {
    private final CadastroDisciplinaController controller;

    public CadastroDisciplinaView(CadastroDisciplinaController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDisciplinaController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CadastroDocenteView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDocenteController;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroDocenteView implements ViewControllerParametrizado<EditarDocenteNav> {
    private final CadastroDocenteController controller;

    public CadastroDocenteView(CadastroDocenteController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroDocenteController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CadastroTAEView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroTAEController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class CadastroTAEView implements ViewControllerParametrizado<EditarTAENav> {
    private final CadastroTAEController controller;

    public CadastroTAEView(CadastroTAEController controller) {
        this.controller = controller;
    }

    @Override
    public CadastroTAEController controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CalendarioAcademicoView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CalendarioAcademicoController;

public class CalendarioAcademicoView {
    private final CalendarioAcademicoController controller;

    public CalendarioAcademicoView(CalendarioAcademicoController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/CriarTurmaView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CriarTurmaController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class CriarTurmaView {
    private final CriarTurmaController controller;

    @FXML private Label lblVerificacao;
    @FXML private TextField txtDesmatricular;

    public CriarTurmaView(CriarTurmaController controller) {
        this.controller = controller;
    }

    @FXML
    void OnDesmatricularButtonClick(ActionEvent event) {
        if (txtDesmatricular.getText() == null || txtDesmatricular.getText().isBlank()) {
            controller.avisarAusenciaPreenchimento();
            return;
        }

        if (controller.validarDesmatricula(txtDesmatricular.getText())) {
            lblVerificacao.setText("DESMATRICULADA COM SUCESSO!!");
            lblVerificacao.setTextFill(Color.web("#28A745"));
            txtDesmatricular.setStyle("-fx-border-color: #28A745");
        } else {
            lblVerificacao.setText("Tente novamente, sei que consegue...");
            lblVerificacao.setTextFill(Color.web("#DC3545"));
            txtDesmatricular.setStyle("-fx-border-color: #DC3545");
        }
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/GestaoCursosView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoCursosController;

public class GestaoCursosView {
    private final GestaoCursosController controller;

    public GestaoCursosView(GestaoCursosController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/GestaoDiscentesView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController;

public class GestaoDiscentesView {
    private final GestaoDiscentesController controller;

    public GestaoDiscentesView(GestaoDiscentesController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/GestaoDocentesView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController;

public class GestaoDocentesView {
    private final GestaoDocentesController controller;

    public GestaoDocentesView(GestaoDocentesController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/GestaoTAEsView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.GestaoTAEsController;

public class GestaoTAEsView {
    private final GestaoTAEsController controller;

    public GestaoTAEsView(GestaoTAEsController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/MatrizCurricularView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.MatrizCurricularController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.MatrizCurricularNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;
import javafx.fxml.FXML;

public class MatrizCurricularView implements ViewControllerParametrizado<MatrizCurricularNav> {
    private final MatrizCurricularController controller;

    public MatrizCurricularView(MatrizCurricularController controller) {
        this.controller = controller;
    }

    @Override
    public ControllerParametrizado<MatrizCurricularNav> controladorParametrizado() {
        return controller;
    }

    @FXML
    public void initialize() {
        controller.redefinirEstado();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/OfertaTurmasView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController;

public class OfertaTurmasView {
    private final OfertaTurmasController controller;

    public OfertaTurmasView(OfertaTurmasController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/PerfilTAEView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.PerfilTAEController;

public class PerfilTAEView {
    private final PerfilTAEController controller;

    public PerfilTAEView(PerfilTAEController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/ProtocoloView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.ProtocoloController;

public class ProtocoloView {
    private final ProtocoloController controller;

    public ProtocoloView(ProtocoloController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/RelatoriosView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.RelatoriosController;

public class RelatoriosView {
    private final RelatoriosController controller;

    public RelatoriosView(RelatoriosController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/TAEHomeView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.TAEHomeController;

public class TAEHomeView {
    private final TAEHomeController controller;

    public TAEHomeView(TAEHomeController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/tae/TAEShellView.java
```java
package com.ssqm.portal.view.views.tae;

import java.util.List;

import com.ssqm.portal.controller.controllers.tae.TAEShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class TAEShellView extends ShellView {

    private final TAEShellController controller;

    @FXML
    private BorderPane bpaneShellTAE;

    @FXML
    private VBox vboxMenu;

    @FXML
    private TextField txtBuscarMenu;

    @FXML
    private Button btnPerfil;

    @FXML
    private Button btnCalendarioAcademico;

    @FXML
    private Button btnGestaoCursos;

    @FXML
    private Button btnGestaoDiscentes;

    @FXML
    private Button btnGestaoDocentes;

    @FXML
    private Button btnGestaoTAEs;

    @FXML
    private Button btnOfertaTurmas;

    @FXML
    private Button btnProtocolos;

    @FXML
    private Button btnRelatorios;

    @FXML
    private Button btnSair;

    public TAEShellView(TAEShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        configurarShell(bpaneShellTAE, List.of(
                btnPerfil,
                btnCalendarioAcademico,
                btnGestaoCursos,
                btnGestaoDiscentes,
                btnGestaoDocentes,
                btnGestaoTAEs,
                btnOfertaTurmas,
                btnProtocolos,
                btnRelatorios,
                btnSair
        ));

        vboxMenu.prefWidthProperty().bind(bpaneShellTAE.widthProperty().multiply(0.26));
        selecionarBotaoMenu(btnPerfil);
        controller.telaInicial();
    }

    @FXML
    void OnPerfilButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnPerfil)) {
            controller.acessarPerfil();
        }
    }

    @FXML
    void OnCalendarioAcademicoButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnCalendarioAcademico)) {
            controller.acessarCalendarioAcademico();
        }
    }

    @FXML
    void OnGestaoCursosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoCursos)) {
            controller.acessarGestaoCursos();
        }
    }

    @FXML
    void OnGestaoDiscentesButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoDiscentes)) {
            controller.acessarGestaoDiscentes();
        }
    }

    @FXML
    void OnGestaoDocentesButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoDocentes)) {
            controller.acessarGestaoDocentes();
        }
    }

    @FXML
    void OnGestaoTAEsButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnGestaoTAEs)) {
            controller.acessarGestaoTAEs();
        }
    }

    @FXML
    void OnOfertaTurmasButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnOfertaTurmas)) {
            controller.acessarOfertaTurmas();
        }
    }

    @FXML
    void OnProtocolosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnProtocolos)) {
            controller.acessarProtocolos();
        }
    }

    @FXML
    void OnRelatoriosButtonClick(ActionEvent event) {
        if (selecionarBotaoMenu(btnRelatorios)) {
            controller.acessarRelatorios();
        }
    }

    @FXML
    void OnSairButtonClick(ActionEvent event) {
        controller.voltar();
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/TrocaSenhaObrigatoriaView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.TrocaSenhaObrigatoriaController;

public class TrocaSenhaObrigatoriaView {
    private final TrocaSenhaObrigatoriaController controller;

    public TrocaSenhaObrigatoriaView(TrocaSenhaObrigatoriaController controller) {
        this.controller = controller;
    }
}

```

### ./src/main/java/com/ssqm/portal/view/views/VisualizadorDocView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.VisualizadorDocController;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.parameters.VisualizarDocNav;
import com.ssqm.portal.view.navigation.loaders.ViewControllerParametrizado;

public class VisualizadorDocView implements ViewControllerParametrizado<VisualizarDocNav> {
    private final VisualizadorDocController controller;

    public VisualizadorDocView(VisualizadorDocController controller) {
        this.controller = controller;
    }

    @Override
    public VisualizadorDocController controladorParametrizado() {
        return controller;
    }
}

```

### ./src/main/java/module-info.java
```java
module com.ssqm.portal {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires com.calendarfx.view;
    requires javafx.base;
    requires javafx.graphics;

    exports com.ssqm.portal to javafx.graphics;

    opens com.ssqm.portal.view.views to javafx.fxml;
    opens com.ssqm.portal.view.views.discente to javafx.fxml;
    opens com.ssqm.portal.view.views.docente to javafx.fxml;
    opens com.ssqm.portal.view.views.tae to javafx.fxml;
}
```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/boletim.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.BoletimView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Boletim Acadêmico" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox alignment="CENTER_LEFT" prefHeight="0.0" spacing="20.0" VBox.vgrow="NEVER">
         <padding>
            <Insets left="28.0" top="10.0" />
         </padding>
         <children>
            <FontIcon iconColor="#1c1c1c" iconLiteral="far-user-circle" iconSize="55" />
            <VBox alignment="CENTER_LEFT" spacing="4.0">
               <children>
                  <Label fx:id="lblNomeAluno" text="Discente: [Nome do Aluno]" textFill="#1c1c1c">
                     <font>
                        <Font name="Tahoma Bold" size="15.0" />
                     </font>
                  </Label>
                  <Label fx:id="lblInfoCurso" text="Matrícula: [000000]  |  Curso: [Curso]  |  Semestre: 2026.2" textFill="#4a4a4a">
                     <font>
                        <Font name="Tahoma" size="13.0" />
                     </font>
                  </Label>
               </children>
            </VBox>
         </children>
      </HBox>
      <TableView fx:id="tblBoletim" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn fx:id="colCodigo" prefWidth="91.0" text="Código" />
          <TableColumn fx:id="colDisciplina" minWidth="80.0" prefWidth="202.0" text="Disciplina" />
          <TableColumn fx:id="colCargaHoraria" prefWidth="95.0" text="C.H." />
          <TableColumn fx:id="colCreditos" prefWidth="108.0" text="CRD" />
          <TableColumn fx:id="colMedia" prefWidth="107.0" text="Média" />
          <TableColumn fx:id="colConceito" prefWidth="134.0" text="Conceito" />
          <TableColumn fx:id="colResultado" prefWidth="132.0" text="Resultado" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/discente-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import com.calendarfx.view.YearMonthView?>
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<ScrollPane fitToWidth="true" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="680.0" style="-fx-background-color: #F0F0EB;" vbarPolicy="ALWAYS" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.DiscenteHomeView">
   <content>
      <VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="1500.0" spacing="20.0" style="-fx-background-color: #F0F0EB;">
         <children>
            <HBox alignment="CENTER_LEFT" fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="86.0" spacing="10.0" VBox.vgrow="NEVER">
               <children>
                  <FontIcon iconColor="#1c1c1c" iconLiteral="fas-home" iconSize="55" text="" wrappingWidth="74.0" />
                  <Label alignment="BOTTOM_LEFT" prefHeight="75.0" text="Início" textFill="#1c1c1c">
                     <font>
                        <Font name="SansSerif Bold" size="54.0" />
                     </font>
                  </Label>
               </children>
               <opaqueInsets>
                  <Insets />
               </opaqueInsets>
               <VBox.margin>
                  <Insets left="31.0" />
               </VBox.margin>
            </HBox>
            <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="0.0" text="Olá, [Usuário]!    -   [Curso]     |     Semestre 2026.2" textFill="#1e90ff" wrapText="true">
               <font>
                  <Font name="Tahoma Bold" size="22.0" />
               </font>
               <VBox.margin>
                  <Insets left="110.0" right="20.0" />
               </VBox.margin>
            </Label>
            <HBox maxWidth="1.7976931348623157E308" prefHeight="110.0" spacing="40.0" stylesheets="@../../styles/style.css" VBox.vgrow="NEVER">
               <children>
                  <TabPane fx:id="tabPaneScore" prefHeight="150.0" prefWidth="185.0" tabClosingPolicy="UNAVAILABLE">
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma;" text="Score">
                           <content>
                              <HBox fx:id="hBoxScore" maxWidth="1.7976931348623157E308" prefHeight="124.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
                  <TabPane fx:id="tabPaneMaterias" layoutX="60.0" layoutY="10.0" prefHeight="150.0" prefWidth="185.0" tabClosingPolicy="UNAVAILABLE">
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma;" text="Matérias">
                           <content>
                              <HBox fx:id="hBoxMaterias" prefHeight="124.0" prefWidth="167.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="50.0" />
               </VBox.margin>
               <padding>
                  <Insets left="60.0" />
               </padding>
            </HBox>
            <HBox fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="305.0">
               <children>
                  <TabPane fx:id="tabPaneRecados" prefHeight="326.0" prefWidth="257.0" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE">
                     <HBox.margin>
                        <Insets left="100.0" />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma; -fx-background-radius: 15;" text="Meus Recados">
                           <content>
                              <VBox fx:id="vBoxRecados" prefHeight="276.0" prefWidth="298.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="39.0" prefWidth="255.0" text="0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="39.0" />
                                       </font>
                                       <VBox.margin>
                                          <Insets top="100.0" />
                                       </VBox.margin>
                                    </Label>
                                    <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="49.0" prefWidth="255.0" text="mensagens para você" textFill="#1c1c1c">
                                       <padding>
                                          <Insets bottom="30.0" />
                                       </padding>
                                       <font>
                                          <Font name="Arial Bold" size="10.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </VBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="10.0" />
               </VBox.margin>
            </HBox>
            <HBox fillHeight="false" layoutX="10.0" layoutY="606.0" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css">
               <children>
                  <VBox alignment="TOP_CENTER" HBox.hgrow="ALWAYS">
                     <children>
                        <TabPane fx:id="tabPaneCalendario" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                           <tabs>
                              <Tab fx:id="TabCalendario" style="-fx-background-radius: 15; -fx-font-family: Tahoma;" text="Calendário Acadêmico">
                                 <content>
                                    <VBox fx:id="vBoxCalendario" alignment="CENTER_RIGHT" spacing="8.0" style="-fx-border-color: #dcdcdc;">
                                       <children>
                                          <YearMonthView availabilityFill="#2021321a" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" />
                                       </children>
                                    </VBox>
                                 </content>
                              </Tab>
                           </tabs>
                        </TabPane>
                        <ListView minWidth="0.0" style="-fx-background-color: #f0f0eb; -fx-border-color: #e4e4e4;" VBox.vgrow="ALWAYS">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                        </ListView>
                     </children>
                     <HBox.margin>
                        <Insets left="70.0" />
                     </HBox.margin>
                  </VBox>
               </children>
            </HBox>
            <VBox prefHeight="234.0" prefWidth="720.0" />
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </content>
</ScrollPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/discente-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellDiscente" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.DiscenteShellView">
   <left>
      <VBox fx:id="vboxMenu" maxWidth="300.0" minWidth="250.0" spacing="40.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" fillHeight="false" spacing="10.0">
               <children>
                  <StackPane prefHeight="149.0" prefWidth="170.0" stylesheets="@../../styles/style.css" HBox.hgrow="NEVER">
                     <children>
                        <Region fx:id="logoVazadaCelina" prefHeight="131.0" prefWidth="112.0" />
                        <Region fx:id="logoCelina" prefHeight="117.0" prefWidth="98.0" />
                     </children>
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                  </StackPane>
                  <Label minWidth="0.0" prefHeight="75.0" prefWidth="139.0" style="-fx-text-fill: #1e90ff;" text="Celina Discentes" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="19.0" />
                     </font>
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="12.0" VBox.vgrow="ALWAYS">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                     <VBox.margin>
                        <Insets />
                     </VBox.margin>
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField minWidth="0.0" prefHeight="28.0" promptText="Buscar Item de Menu" style="-fx-border-color: #f0f0eb;" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-home" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHome" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHomeButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Início" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-newspaper" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnBoletim" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnBoletimButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Boletim" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clock" iconSize="20" text="" wrappingWidth="25.0" />
                        <Button fx:id="btnHorarios" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHorariosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Horários" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-book" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHistorico" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHistoricoButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Histórico" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-folder-open" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnMatricula" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnMatriculaButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Matrícula" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" layoutX="10.0" layoutY="378.0" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clipboard" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnProtocolos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnProtocolosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Protocolos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/historico.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.HistoricoView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Histórico Acadêmico" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox alignment="CENTER_LEFT" prefHeight="0.0" spacing="20.0" VBox.vgrow="NEVER">
         <padding>
            <Insets left="28.0" top="10.0" />
         </padding>
         <children>
            <FontIcon iconColor="#1c1c1c" iconLiteral="far-user-circle" iconSize="55" />
            <VBox alignment="CENTER_LEFT" spacing="4.0">
               <children>
                  <Label fx:id="lblNomeAluno" text="Discente: [Nome do Aluno]" textFill="#1c1c1c">
                     <font>
                        <Font name="Tahoma Bold" size="15.0" />
                     </font>
                  </Label>
                  <Label fx:id="lblInfoCurso" text="Matrícula: [000000]  |  Curso: [Curso]  |  Semestre: 2026.2" textFill="#4a4a4a">
                     <font>
                        <Font name="Tahoma" size="13.0" />
                     </font>
                  </Label>
               </children>
            </VBox>
         </children>
      </HBox>
      <TableView fx:id="tblBoletim" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn fx:id="colCodigo" prefWidth="91.0" text="Código" />
          <TableColumn fx:id="colDisciplina" minWidth="80.0" prefWidth="202.0" text="Disciplina" />
          <TableColumn fx:id="colCargaHoraria" prefWidth="95.0" text="C.H." />
          <TableColumn fx:id="colCreditos" prefWidth="108.0" text="CRD" />
          <TableColumn fx:id="colMedia" prefWidth="107.0" text="Média" />
          <TableColumn fx:id="colConceito" prefWidth="134.0" text="Conceito" />
          <TableColumn fx:id="colResultado" prefWidth="132.0" text="Resultado" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/horarios.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="35.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.HorariosView">
   <children>
      <HBox alignment="CENTER" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Meus Horários" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </HBox>
      <GridPane gridLinesVisible="true" maxWidth="1.7976931348623157E308">
        <columnConstraints>
          <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
          <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
        </columnConstraints>
        <rowConstraints>
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
            <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
        </rowConstraints>
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="MATUTINO" wrapText="true">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Seg" wrapText="true" GridPane.columnIndex="1">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Ter" wrapText="true" GridPane.columnIndex="2">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="300.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Qua" wrapText="true" GridPane.columnIndex="3">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="445.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Qui" wrapText="true" GridPane.columnIndex="4">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="590.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Sex" wrapText="true" GridPane.columnIndex="5">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="7:30 - 9:10" wrapText="true" GridPane.rowIndex="1">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="72.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="9:10 - 11:00" wrapText="true" GridPane.rowIndex="2">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="119.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="11:00 - 12:40" wrapText="true" GridPane.rowIndex="3">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="72.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #EB4C59;" text="Lógica" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="1">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="57.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #FFD738;" text="APII" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="2">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="104.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #60FF38;" text="Física" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="3">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
         </children>
      </GridPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/matricula.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.MatriculaView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Matrícula" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Disciplinas disponíveis para efetuar a matrícula:" wrapText="true">
         <font>
            <Font name="Tahoma Bold" size="13.0" />
         </font>
      </Label>
      <ScrollPane fitToWidth="true" hbarPolicy="NEVER" style="-fx-background-color: transparent; -fx-background: #f0f0eb;" VBox.vgrow="ALWAYS">
         <content>
            <VBox>
               <children>
                  <TitledPane expanded="false" maxWidth="1.7976931348623157E308" text="Algoritmos e Programação II (60h) (3crd)" VBox.vgrow="NEVER">
                    <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="MAÍSA SOARES" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="MAÍSA SOARES" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
                  <TitledPane layoutX="15.0" layoutY="15.0" maxWidth="1.7976931348623157E308" text="Cálculo II (60h) (3crd)">
                     <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="FLAULLES BOONE" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="CLÊNIA ANDRADE" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                     </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
                  <TitledPane expanded="false" layoutX="15.0" layoutY="283.0" maxWidth="1.7976931348623157E308" text="Matemática Discreta (60h) (3crd)">
                     <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Alzira Ferreira" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Roque Mendes" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                     </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
               <padding>
                  <Insets bottom="5.0" left="5.0" right="8.0" top="5.0" />
               </padding>
            </VBox>
         </content>
      </ScrollPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/novo-protocolo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="300.0" prefWidth="450.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER_LEFT" prefHeight="56.0" prefWidth="670.0">
         <children>
            <Label text="Nova solicitação de Protocolo">
               <font>
                  <Font name="Tahoma Bold" size="19.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <VBox prefHeight="142.0" prefWidth="420.0" spacing="20.0">
         <children>
            <VBox prefHeight="55.0" prefWidth="670.0" spacing="5.0">
               <children>
                  <Label text="Tipo de Requerimento:">
                     <font>
                        <Font name="SansSerif Regular" size="13.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbTipoRequerimento" prefHeight="39.0" prefWidth="223.0" promptText="Selecione o tipo de serviço" style="-fx-background-color: #ffffff; -fx-border-color: #d0d0c8; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 6 10 6 10;">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </ComboBox>
               </children>
            </VBox>
            <VBox prefHeight="59.0" prefWidth="670.0">
               <children>
                  <Label prefWidth="133.0" text="Justificativa:">
                     <font>
                        <Font name="SansSerif Regular" size="13.0" />
                     </font>
                  </Label>
                  <TextArea prefHeight="200.0" prefWidth="200.0" />
               </children>
            </VBox>
         </children>
      </VBox>
      <HBox alignment="BOTTOM_RIGHT" prefHeight="46.0" prefWidth="420.0" spacing="10.0">
         <children>
            <Button mnemonicParsing="false" style="-fx-background-color: #c0c0c0;" text="Cancelar">
               <font>
                  <Font name="SansSerif Bold" size="11.0" />
               </font>
            </Button>
            <Button layoutX="363.0" layoutY="30.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b;" text="Confirmar">
               <font>
                  <Font name="SansSerif Bold" size="11.0" />
               </font>
            </Button>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/perfil-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Perfil Acadêmico" textFill="#1c1c1c" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TabPane fx:id="tabPanePessoais" prefHeight="352.0" prefWidth="705.0" style="-fx-background-color: transparent;" tabClosingPolicy="UNAVAILABLE" VBox.vgrow="ALWAYS">
        <tabs>
          <Tab text="Dados Pessoais">
            <content>
                  <GridPane fx:id="gridDadosPessoais">
                    <columnConstraints>
                      <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                      <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                    </columnConstraints>
                    <rowConstraints>
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                    </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
            </content>
          </Tab>
            <Tab text="Contato">
               <content>
                  <GridPane fx:id="gridDadosPessoais1">
                     <columnConstraints>
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                     </columnConstraints>
                     <rowConstraints>
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                     </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
               </content>
            </Tab>
            <Tab text="Endereço">
               <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0" spacing="20.0">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Logradouro: [endereço]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CEP: [00000-000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Imóvel: [000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Complemento: [complemento]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Bairro: [bairro]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF: [XX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="64.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Cidade: [cidade]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                     <padding>
                        <Insets bottom="20.0" left="20.0" right="20.0" top="20.0" />
                     </padding>
                  </VBox>
               </content>
            </Tab>
            <Tab text="Documentos">
               <content>
                  <GridPane fx:id="gridDadosPessoais11">
                     <columnConstraints>
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                     </columnConstraints>
                     <rowConstraints>
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                     </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
               </content>
            </Tab>
            <Tab text="Dados Acadêmicos">
               <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0" spacing="20.0">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Situação: [situação]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Ingresso: [ingresso]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Conclusão: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="10.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Matriz curricular id: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Período Saída: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Atividades Extras: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                     <padding>
                        <Insets bottom="20.0" left="20.0" right="20.0" top="20.0" />
                     </padding>
                  </VBox>
               </content>
            </Tab>
        </tabs>
      </TabPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/discente/protocolo-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.ProtocoloDiscenteView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Meus Protocolos" textFill="#1c1c1c" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TableView maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn prefWidth="75.0" text="Nº Protocolo" />
          <TableColumn prefWidth="75.0" text="Tipo de Serviço" />
            <TableColumn prefWidth="75.0" text="Data de Abertura" />
            <TableColumn prefWidth="75.0" text="Status" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
      <HBox alignment="BOTTOM_RIGHT" prefHeight="107.0" prefWidth="705.0">
         <children>
            <Button fx:id="btnNovoProtocolo" mnemonicParsing="false" onAction="#OnNovoProtocoloButtonClick" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Novo Protocolo">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
               </padding>
            </Button>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/avisos.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vBoxAvisos" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Avisos" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <VBox prefHeight="297.0" prefWidth="705.0" spacing="10.0" style="-fx-border-color: #c0c0c0;">
         <children>
            <Label prefHeight="15.0" prefWidth="270.0" style="-fx-font-family: tahoma; -fx-font-size: 15;" text="Novo Comunicado" textFill="#1c1c1c">
               <VBox.margin>
                  <Insets left="15.0" top="10.0" />
               </VBox.margin>
               <font>
                  <Font name="Tahoma Bold" size="47.0" />
               </font>
            </Label>
            <VBox prefHeight="64.0" prefWidth="703.0" spacing="10.0">
               <children>
                  <Label text="Turma/Disciplina:">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <ComboBox fx:id="cbxTurma" prefWidth="150.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </ComboBox>
               </children>
            </VBox>
            <VBox layoutX="11.0" layoutY="50.0" prefHeight="64.0" prefWidth="637.0" spacing="10.0">
               <children>
                  <Label text="Título">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <HBox prefHeight="23.0" prefWidth="501.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                     <children>
                        <TextField fx:id="txtTitulo" prefHeight="23.0" prefWidth="305.0" />
                     </children>
                  </HBox>
               </children>
            </VBox>
            <VBox layoutX="11.0" layoutY="124.0" prefHeight="64.0" prefWidth="637.0" spacing="10.0">
               <children>
                  <Label text="Mensagem">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <HBox fillHeight="false" prefHeight="23.0" prefWidth="501.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                     <children>
                        <TextArea fx:id="txaMensagem" prefHeight="37.0" prefWidth="304.0" />
                     </children>
                  </HBox>
               </children>
            </VBox>
            <HBox alignment="BOTTOM_RIGHT" fillHeight="false" prefHeight="35.0" prefWidth="703.0">
               <children>
                  <Button fx:id="btnAviso" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Adicionar aviso">
                     <HBox.margin>
                        <Insets bottom="5.0" right="15.0" />
                     </HBox.margin>
                  </Button>
               </children>
            </HBox>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </VBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/conteudo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxConteudos" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Conteúdos" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox fillHeight="false">
         <children>
            <VBox>
               <children>
                  <TitledPane animated="false" prefHeight="287.0" prefWidth="598.0" text="Algoritmos e Programação II 2026.2" VBox.vgrow="NEVER">
                    <content>
                      <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="279.0" prefWidth="596.0">
                           <children>
                              <TableView fx:id="tblConteudos" layoutX="9.0" layoutY="21.0" prefHeight="200.0" prefWidth="576.0">
                                <columns>
                                  <TableColumn prefWidth="75.0" text="Nº" />
                                    <TableColumn prefWidth="75.0" text="Situação" />
                                  <TableColumn prefWidth="75.0" text="Data" />
                                    <TableColumn prefWidth="75.0" text="Assunto" />
                                </columns>
                                 <columnResizePolicy>
                                    <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                                 </columnResizePolicy>
                              </TableView>
                              <Button fx:id="btnConteudo" layoutX="459.0" layoutY="226.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-border-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Adicionar conteúdo" />
                           </children>
                        </AnchorPane>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
            </VBox>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/detalhe-turma.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/docente-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import com.calendarfx.view.YearMonthView?>
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<ScrollPane fitToWidth="true" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="680.0" style="-fx-background-color: #F0F0EB;" vbarPolicy="ALWAYS" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <content>
      <VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="1500.0" spacing="20.0" style="-fx-background-color: #F0F0EB;">
         <children>
            <HBox alignment="CENTER_LEFT" fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="86.0" spacing="10.0" VBox.vgrow="NEVER">
               <children>
                  <FontIcon iconColor="#1c1c1c" iconLiteral="fas-home" iconSize="55" text="" wrappingWidth="74.0" />
                  <Label alignment="BOTTOM_CENTER" prefHeight="75.0" prefWidth="146.0" text="Início" textFill="#1c1c1c">
                     <font>
                        <Font name="SansSerif Bold" size="54.0" />
                     </font>
                  </Label>
               </children>
               <opaqueInsets>
                  <Insets />
               </opaqueInsets>
               <VBox.margin>
                  <Insets left="31.0" />
               </VBox.margin>
            </HBox>
            <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="0.0" text="Olá, [Usuário]!    -   [Dep]        |     Semestre 2026.2" textFill="#1e90ff" wrapText="true">
               <font>
                  <Font name="Tahoma Bold" size="22.0" />
               </font>
               <VBox.margin>
                  <Insets left="110.0" right="20.0" />
               </VBox.margin>
            </Label>
            <HBox maxWidth="1.7976931348623157E308" prefHeight="110.0" spacing="40.0" stylesheets="@../../styles/style.css" VBox.vgrow="NEVER">
               <children>
                  <TabPane fx:id="tabPaneMaterias" layoutX="60.0" layoutY="10.0" prefHeight="150.0" prefWidth="185.0">
                     <tabs>
                        <Tab style="-fx-font-family: Tahona;" text="Matérias">
                           <content>
                              <HBox fx:id="hBoxMaterias" prefHeight="124.0" prefWidth="167.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="50.0" />
               </VBox.margin>
               <padding>
                  <Insets left="60.0" />
               </padding>
            </HBox>
            <HBox fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="305.0">
               <children>
                  <TabPane fx:id="tabPaneRecados" prefHeight="326.0" prefWidth="257.0" stylesheets="@../../styles/style.css">
                     <HBox.margin>
                        <Insets left="100.0" />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahona; -fx-background-radius: 15;" text="Meus Recados">
                           <content>
                              <VBox fx:id="vBoxRecados" prefHeight="276.0" prefWidth="298.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="39.0" prefWidth="255.0" text="0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="39.0" />
                                       </font>
                                       <VBox.margin>
                                          <Insets top="100.0" />
                                       </VBox.margin>
                                    </Label>
                                    <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="49.0" prefWidth="255.0" text="mensagens para você" textFill="#1c1c1c">
                                       <padding>
                                          <Insets bottom="30.0" />
                                       </padding>
                                       <font>
                                          <Font name="Arial Bold" size="10.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </VBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="10.0" />
               </VBox.margin>
            </HBox>
            <HBox fillHeight="false" layoutX="10.0" layoutY="606.0" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css">
               <children>
                  <VBox alignment="TOP_CENTER" prefHeight="407.0" prefWidth="671.0">
                     <children>
                        <TabPane fx:id="tabPaneCalendario" prefHeight="301.0" prefWidth="631.0" stylesheets="@../../styles/style.css">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                           <tabs>
                              <Tab fx:id="TabCalendario" style="-fx-background-radius: 15; -fx-font-family: Tahoma;" text="Calendário Acadêmico">
                                 <content>
                                    <VBox fx:id="vBoxCalendario" alignment="CENTER_RIGHT" prefHeight="229.0" prefWidth="430.0" spacing="8.0" style="-fx-border-color: #dcdcdc;;">
                                       <children>
                                          <YearMonthView availabilityFill="#2021321a" prefHeight="265.0" prefWidth="428.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" />
                                       </children>
                                    </VBox>
                                 </content>
                              </Tab>
                           </tabs>
                        </TabPane>
                        <ListView prefHeight="107.0" prefWidth="698.0" style="-fx-background-color: #f0f0eb; -fx-border-color: #e4e4e4;" VBox.vgrow="ALWAYS">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                        </ListView>
                     </children>
                     <HBox.margin>
                        <Insets left="70.0" />
                     </HBox.margin>
                  </VBox>
               </children>
            </HBox>
            <VBox prefHeight="234.0" prefWidth="720.0" />
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </content>
</ScrollPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/docente-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellDocente" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.docente.DocenteShellView">
   <left>
      <VBox prefWidth="289.0" spacing="40.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" fillHeight="false" spacing="10.0">
               <children>
                  <StackPane prefHeight="164.0" prefWidth="189.0" stylesheets="@../../styles/style.css" HBox.hgrow="NEVER">
                     <children>
                        <Region fx:id="logoVazadaCelina" prefHeight="131.0" prefWidth="112.0" />
                        <Region fx:id="logoCelina" prefHeight="129.0" prefWidth="148.0" />
                     </children>
                  </StackPane>
                  <Label minWidth="0.0" prefHeight="75.0" prefWidth="139.0" style="-fx-text-fill: #1e90ff;" text="Celina Docentes" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="19.0" />
                     </font>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="12.0">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField prefHeight="28.0" promptText="Buscar Item de Menu" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-home" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHome" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHomeButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 15; -fx-font-weight: bold; -fx-border-color: transparent;" text="Início" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-book-reader" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnTurmas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnTurmasButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Turmas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-scroll" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnLancamentoNotas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnLancamentoNotasButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 15; -fx-font-weight: bold; -fx-border-color: transparent;" text="Lançamento de Notas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-book" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnLancamentoFreq" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnLancamentoFreqButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Lançamento de Frequência" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-pen" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnConteudo" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnConteudoButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Conteúdo" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" layoutX="10.0" layoutY="378.0" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-exclamation-triangle" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnAvisos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnAvisosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Avisos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/lancamento-frequencia.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxLancamentoFreq" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="650.0" prefWidth="1024.0" spacing="25.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox fillHeight="false" prefHeight="100.0" prefWidth="200.0">
         <children>
            <Label prefHeight="100.0" prefWidth="335.0" text="Lançamento de Frequência:">
               <font>
                  <Font name="Arial Black" size="21.0" />
               </font>
            </Label>
         </children>
         <VBox.margin>
            <Insets left="18.0" />
         </VBox.margin>
      </HBox>
      <HBox fillHeight="false">
         <VBox.margin>
            <Insets left="25.0" />
         </VBox.margin>
         <children>
            <VBox prefHeight="75.0" prefWidth="1159.0">
               <children>
                  <Label contentDisplay="CENTER" prefHeight="226.0" prefWidth="241.0" text="Disciplina:">
                     <font>
                        <Font name="SansSerif Regular" size="15.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbxDisciplina" prefHeight="25.0" prefWidth="271.0" />
               </children>
            </VBox>
            <VBox layoutX="10.0" layoutY="10.0" prefHeight="75.0" prefWidth="1024.0">
               <children>
                  <Label contentDisplay="CENTER" prefHeight="226.0" prefWidth="241.0" text="Mês de Referência:">
                     <font>
                        <Font name="SansSerif Regular" size="15.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbxMes" prefHeight="25.0" prefWidth="271.0" />
               </children>
            </VBox>
         </children>
      </HBox>
      <HBox fillHeight="false" prefHeight="314.0" prefWidth="1024.0">
         <children>
            <TableView fx:id="tblFrequencia" prefHeight="306.0" prefWidth="1024.0" stylesheets="@../../styles/style.css">
              <columns>
                <TableColumn prefWidth="75.0" text="Matrícula" />
                <TableColumn prefWidth="75.0" text="Aluno" />
                  <TableColumn prefWidth="75.0" text="07/12" />
                  <TableColumn prefWidth="75.0" text="08/12" />
                  <TableColumn prefWidth="75.0" text="Subtotal" />
              </columns>
               <columnResizePolicy>
                  <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
               </columnResizePolicy>
               <HBox.margin>
                  <Insets left="10.0" right="10.0" />
               </HBox.margin>
            </TableView>
         </children>
      </HBox>
      <HBox alignment="BOTTOM_RIGHT" fillHeight="false" prefHeight="100.0" prefWidth="200.0">
         <children>
            <Button fx:id="btnCancelar" alignment="BOTTOM_LEFT" contentDisplay="BOTTOM" mnemonicParsing="false" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Cancelar">
               <HBox.margin>
                  <Insets bottom="20.0" right="20.0" />
               </HBox.margin>
            </Button>
            <Button fx:id="btnLancar" alignment="BOTTOM_LEFT" contentDisplay="BOTTOM" layoutX="962.0" layoutY="77.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-text-fill: #f0f0eb; -fx-border-radius: 20;" text="Lançar">
               <HBox.margin>
                  <Insets bottom="20.0" right="20.0" />
               </HBox.margin>
            </Button>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </HBox>
   </children>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/lancamento-notas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<TabPane fx:id="tabPaneNotas" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="650.0" prefWidth="1024.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.docente.LancamentoNotasView">
   <tabs>
      <Tab text="Unidade I">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas2" prefHeight="640.0" prefWidth="570.0" VBox.vgrow="NEVER">
                           <columns>
                              <TableColumn prefWidth="510.0" text="Aluno" />
                              <TableColumn minWidth="0.0" prefWidth="122.13336181640625" text="Nota 1" />
                              <TableColumn prefWidth="89.60003662109375" text="Nota 2" />
                              <TableColumn prefWidth="88.0" text="Nota 3" />
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar2" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
      <Tab text="Unidade II">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas3" prefHeight="640.0" prefWidth="570.0">
                           <columns>
                              <TableColumn prefWidth="510.0" text="Aluno" />
                              <TableColumn minWidth="0.0" prefWidth="122.13336181640625" text="Nota 1" />
                              <TableColumn prefWidth="89.60003662109375" text="Nota 2" />
                              <TableColumn prefWidth="88.0" text="Nota 3" />
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-background-radius: 20; -fx-text-fill: #f0f0eb;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar3" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
      <Tab text="Unidade III">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas1" editable="true" prefHeight="640.0" prefWidth="570.0" VBox.vgrow="NEVER">
                           <columns>
                              <TableColumn fx:id="col1Aluno" prefWidth="510.0">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Aluno" />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota1" minWidth="0.0" prefWidth="122.13336181640625">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 1 " />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota2" prefWidth="89.60003662109375">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 2" />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota3" prefWidth="88.0">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 3" />
                                 </graphic>
                              </TableColumn>
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar1" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar1" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
   </tabs>
</TabPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/perfil-docente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="-Infinity" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Perfil Acadêmico" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TabPane fx:id="tabPanePessoais" prefHeight="352.0" prefWidth="705.0" style="-fx-background-color: transparent;" tabClosingPolicy="UNAVAILABLE" VBox.vgrow="NEVER">
        <tabs>
          <Tab text="Dados Pessoais">
            <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="600.0" style="-fx-border-color: #c2c0c0;">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nome: [Nome do Aluno]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Pai: [Nome do Pai]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Mãe: [Nome da mãe]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="10.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CPF: [000.000.000-00]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Orgão emissor: [XXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF de emissão: [XX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="64.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Título de eleitor: [000000000000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data da Expedição do Título: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Documento Militar: [XXXXXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="118.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Tipo Documento: [XXXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Órgão Expedidor: [XXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data da Expedição: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="172.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Sexo: [X]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nascimento: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nacionalidade: [nome país]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="226.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Estado civil: [estado]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Naturalidade: [naturalidade]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label layoutX="10.0" layoutY="10.0" prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Telefone: [00 0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                  </VBox>
            </content>
          </Tab>
            <Tab text="Dados Acadêmicos">
               <content>
                  <ScrollPane fitToWidth="true" hbarPolicy="NEVER" prefHeight="151.0" prefWidth="682.0" style="-fx-background-color: transparent; -fx-border-color: #c2c0c0;" vbarPolicy="ALWAYS">
                     <content>
                        <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0">
                           <children>
                              <HBox>
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Situação: [situação]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Ttulação: [titulação]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Vínculo: [vinculo]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="10.0" layoutY="10.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Departamento id: [id]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Habilitações: [habilitações]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data de Início de Vínculo:[00/00/00]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                        </VBox>
                     </content>
                  </ScrollPane>
               </content>
            </Tab>
            <Tab text="Endereço">
               <content>
                  <ScrollPane fitToWidth="true" hbarPolicy="NEVER" prefHeight="151.0" prefWidth="682.0" style="-fx-background-color: transparent; -fx-border-color: #c2c0c0;" vbarPolicy="ALWAYS">
                     <content>
                        <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0">
                           <children>
                              <HBox>
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Logradouro: [endereço]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CEP: [00000-000]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Imóvel: [000]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="25.0" layoutY="10.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Complemento: [complemento]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Bairro: [bairro]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF: [XX]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="25.0" layoutY="64.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Cidade: [cidade]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                        </VBox>
                     </content>
                  </ScrollPane>
               </content>
            </Tab>
        </tabs>
      </TabPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/docente/turmas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxTurmas" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="-Infinity" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Suas Turmas" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox prefHeight="19.0" prefWidth="870.0">
         <children>
            <Label text="Turmas disponíveis:">
               <font>
                  <Font name="Tahoma Bold" size="13.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox>
         <children>
            <VBox>
               <children>
                  <TitledPane animated="false" prefHeight="174.0" prefWidth="598.0" text="Algoritmos e Programação II (60h) (3crd)" VBox.vgrow="NEVER">
                    <content>
                      <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0">
                           <children>
                              <Label alignment="TOP_LEFT" layoutX="-2.0" layoutY="-11.0" prefHeight="201.0" prefWidth="880.0" text="Período: 2026.2  " textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutY="14.0" prefHeight="186.0" prefWidth="888.0" text="Total de Alunos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutY="39.0" prefHeight="171.0" prefWidth="898.0" text="Ativos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutX="-1.0" layoutY="66.0" prefHeight="154.0" prefWidth="909.0" text="Inativos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                           </children>
                        </AnchorPane>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
            </VBox>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/login.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Hyperlink?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<HBox alignment="CENTER" prefHeight="680.0" prefWidth="1024.0" style="-fx-background-color: #1C1C1C;" stylesheets="@../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.LoginView">
   <children>
      <VBox alignment="CENTER" style="-fx-background-color: #1C1C1C;" HBox.hgrow="ALWAYS">
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
         <children>
            <StackPane maxHeight="-Infinity" maxWidth="-Infinity" prefHeight="404.0" prefWidth="404.0">
               <children>
                  <Region fx:id="logoVazadaCelinaLogin" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="440.0" prefWidth="450.0" />
                  <Region fx:id="logoCelina" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="425.0" prefWidth="447.0" />
               </children>
               <VBox.margin>
                  <Insets />
               </VBox.margin>
            </StackPane>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="98.0" layoutY="445.0" prefHeight="206.0" prefWidth="463.0" style="-fx-font-family: Helvetica; -fx-font-size: 85;" text="PORTAL CELINA" textAlignment="CENTER" textFill="#f0f0eb" wrapText="true">
               <font>
                  <Font name="Arial Rounded MT Bold" size="18.0" />
               </font>
            </Label>
         </children>
      </VBox>
      <VBox alignment="CENTER" prefHeight="430.0" prefWidth="355.0" spacing="20.0" style="-fx-background-color: #F0F0EB;" HBox.hgrow="ALWAYS">
         <children>
            <VBox alignment="CENTER" maxHeight="-Infinity" maxWidth="-Infinity" prefWidth="360.0" spacing="20.0" VBox.vgrow="NEVER">
               <children>
                  <VBox alignment="CENTER" prefHeight="83.0" prefWidth="360.0">
                     <children>
                        <Label text="Bem-vindo(a) de volta!" textFill="#1c1c1c">
                           <font>
                              <Font name="Segoe UI Black" size="25.0" />
                           </font>
                        </Label>
                     </children>
                  </VBox>
                  <TextField fx:id="txtUsuario" blendMode="SRC_ATOP" promptText="Usuário" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB;" />
                  <VBox>
                     <children>
                        <StackPane alignment="CENTER_RIGHT">
                           <children>
                              <TextField fx:id="txtSenhaVisivel" managed="false" promptText="Senha" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB; -fx-padding: 5 35 5 8;" visible="false" />
                              <PasswordField fx:id="txtSenhaOculta" promptText="Senha" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB; -fx-padding: 5 35 5 8;" />
                              <Button mnemonicParsing="false" onAction="#onAlternarSenhaClick" style="-fx-background-color: transparent; -fx-border-color: transparent;">
                                 <graphic>
                                    <FontIcon fx:id="iconeOlhoSenha" iconColor="#555555" iconLiteral="fas-eye" iconSize="15" />
                                 </graphic>
                                 <cursor>
                                    <Cursor fx:constant="HAND" />
                                 </cursor>
                                 <StackPane.margin>
                                    <Insets right="4.0" />
                                 </StackPane.margin>
                              </Button>
                           </children>
                        </StackPane>
                        <HBox alignment="CENTER_LEFT">
                           <children>
                              <Hyperlink maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Esqueci minha senha" textFill="#ababab" HBox.hgrow="ALWAYS" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
                  <Button mnemonicParsing="false" onAction="#OnEntrarButtonClick" style="-fx-background-color: #1C1C1C;" text="Entrar" textFill="#f0f0eb">
                     <font>
                        <Font name="Segoe UI Black" size="12.0" />
                     </font>
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="40.0" left="40.0" right="40.0" top="40.0" />
         </padding>
         <HBox.margin>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </HBox.margin>
      </VBox>
   </children>
</HBox>

```

### ./src/main/resources/com/ssqm/portal/fxmls/recuperar-senha.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.text.Font?>

<VBox alignment="CENTER" prefHeight="320.0" prefWidth="420.0" spacing="16.0"
      style="-fx-background-color: #ffffff; -fx-padding: 30;"
      xmlns="http://javafx.com/javafx/21"
      xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="com.ssqm.portal.view.views.RecuperarSenhaView">

    <Label text="Recuperar Senha">
        <font>
            <Font name="System Bold" size="20.0" />
        </font>
    </Label>

    <Label text="Informe o seu e-mail institucional ou matrícula para receber as instruções de redefinição."
           textAlignment="CENTER" wrapText="true" style="-fx-text-fill: #555555;" />

    <VBox spacing="6.0" maxWidth="320.0">
        <Label text="E-mail ou Matrícula:" style="-fx-font-weight: bold;" />
        <TextField fx:id="txtIdentificador" promptText="ex: aluno@ssqm.edu.br ou 2026001" />
    </VBox>

    <Label fx:id="lblFeedback" visible="false" wrapText="true" textAlignment="CENTER" />

    <HBox alignment="CENTER" spacing="12.0">
        <VBox.margin>
            <Insets top="8.0" />
        </VBox.margin>
        <Button fx:id="btnVoltar" text="Cancelar" onAction="#onVoltarClick" prefWidth="110.0" />
        <Button fx:id="btnEnviar" text="Enviar" onAction="#onEnviarClick" prefWidth="140.0"
                style="-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold;" />
    </HBox>

</VBox>
```

### ./src/main/resources/com/ssqm/portal/fxmls/selecionar-perfil.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308"
      minHeight="-Infinity" minWidth="-Infinity" prefHeight="300.0" prefWidth="450.0" spacing="15.0"
      style="-fx-background-color: #F0F0EB;"
      xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="com.ssqm.portal.view.views.SelecionarPerfilView">
   <children>
      <Label text="Selecione o seu tipo de perfil" textFill="#181818">
         <font>
            <Font name="Roboto Medium" size="25.0" />
         </font>
         <VBox.margin>
            <Insets top="20.0" />
         </VBox.margin>
      </Label>

      <ScrollPane fitToHeight="true" minHeight="-Infinity" minWidth="-Infinity" prefHeight="140.0" prefWidth="420.0"
                  style="-fx-background-color: #F0F0EB; -fx-background: #F0F0EB;" vbarPolicy="NEVER" VBox.vgrow="ALWAYS">
         <content>
            <HBox fx:id="containerPerfis" alignment="CENTER" minWidth="-Infinity" prefHeight="120.0" prefWidth="418.0"
                  spacing="20.0" style="-fx-background-color: #F0F0EB;">
               <padding>
                  <Insets bottom="10.0" left="15.0" right="15.0" top="10.0" />
               </padding>
            </HBox>
         </content>
      </ScrollPane>

      <HBox alignment="BOTTOM_RIGHT" minHeight="-Infinity" minWidth="-Infinity" prefHeight="35.0" prefWidth="100.0" spacing="10.0">
         <children>
            <Button mnemonicParsing="false" onAction="#onCancelarButtonClick"
                    style="-fx-background-radius: 20; -fx-border-radius: 20; -fx-background-color: #F0F0EB; -fx-border-color: #979696;"
                    text="Cancelar" textFill="#1f2937">
               <font>
                  <Font name="Yu Gothic UI Regular" size="14.0" />
               </font>
               <cursor>
                  <Cursor fx:constant="HAND" />
               </cursor>
            </Button>
            <Button fx:id="btnEntrar" mnemonicParsing="false" onAction="#OnEntrarButtonClick"
                    style="-fx-background-radius: 20; -fx-border-radius: 20; -fx-background-color: #E0EBFF; -fx-border-color: #3174FF;"
                    text="Entrar" textFill="#1f2937">
               <font>
                  <Font name="Yu Gothic UI Regular" size="14.0" />
               </font>
               <cursor>
                  <Cursor fx:constant="HAND" />
               </cursor>
            </Button>
         </children>
         <VBox.margin>
            <Insets top="10.0" />
         </VBox.margin>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/cadastro-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDiscenteView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Discentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtMatricula" prefWidth="130.0" promptText="Matrícula" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDiscentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colMatricula" prefWidth="140.0" text="Matrícula" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/cadastro-disciplina.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDisciplinaView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Disciplinas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtCodigo" prefWidth="140.0" promptText="Código (ex: MAT001)" />
                  <TextField fx:id="txtNome" promptText="Nome da Disciplina" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtCargaHoraria" prefWidth="150.0" promptText="Carga Horária (h)" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDisciplinas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigo" prefWidth="140.0" text="Código" />
            <TableColumn fx:id="colNome" prefWidth="360.0" text="Nome da Disciplina" />
            <TableColumn fx:id="colCargaHoraria" prefWidth="160.0" text="Carga Horária (h)" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/cadastro-docente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDocenteView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Docentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtSiape" prefWidth="130.0" promptText="SIAPE" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDocentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="140.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/cadastro-tae.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroTAEView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de TAEs" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtSiape" prefWidth="130.0" promptText="SIAPE" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTAEs" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="140.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/calendario-academico.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/criar-turma.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CriarTurmaView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Criar Turmas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <ComboBox fx:id="cbCodigoDisciplina" prefWidth="180.0" promptText="Cód. Disciplina" />
                  <TextField fx:id="txtCodigoTurma" prefWidth="120.0" promptText="Cód. Turma (ex: T01)" />
                  <TextField fx:id="txtSemestre" prefWidth="110.0" promptText="Semestre (2026.2)" />
                  <TextField fx:id="txtHorario" promptText="Horário (ex: SEG/QUA 08:00)" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtVagas" prefWidth="80.0" promptText="Vagas" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <Label fx:id="lblNomeDisciplina" style="-fx-text-fill: #555555; -fx-font-style: italic;" text="Selecione o código de uma disciplina cadastrada." />
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTurmas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigoTurma" prefWidth="130.0" text="Código Turma" />
            <TableColumn fx:id="colCodigoDisciplina" prefWidth="150.0" text="Cód. Disciplina" />
            <TableColumn fx:id="colSemestre" prefWidth="120.0" text="Semestre" />
            <TableColumn fx:id="colHorario" prefWidth="180.0" text="Horário" />
            <TableColumn fx:id="colVagas" prefWidth="100.0" text="Vagas" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/gestao-cursos.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoCursosView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Cursos — Disciplinas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDisciplina" mnemonicParsing="false" onAction="#onCadastrarDisciplinaClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Disciplina">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaDisciplina" prefHeight="36.0" promptText="Buscar por código ou nome da disciplina..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDisciplinas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigo" prefWidth="140.0" text="Código" />
            <TableColumn fx:id="colNome" prefWidth="360.0" text="Nome da Disciplina" />
            <TableColumn fx:id="colCargaHoraria" prefWidth="160.0" text="Carga Horária (h)" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/gestao-discentes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoDiscentesView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Discentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDiscente" mnemonicParsing="false" onAction="#onCadastrarDiscenteClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Discente">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <!-- Barra de Consulta por Matrícula -->
            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaMatricula" prefHeight="36.0" promptText="Digite a matrícula do discente..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDiscentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colMatricula" prefWidth="150.0" text="Matrícula" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/gestao-docentes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoDocentesView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Docentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDocente" mnemonicParsing="false" onAction="#onCadastrarDocenteClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Docente">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaSiape" prefHeight="36.0" promptText="Digite o SIAPE / Matrícula do docente..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDocentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="150.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/gestao-taes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoTAEsView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de TAEs" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarTAE" mnemonicParsing="false" onAction="#onCadastrarTAEClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar TAE">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaSiape" prefHeight="36.0" promptText="Digite o SIAPE / Matrícula do TAE..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTAEs" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="150.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/matriz-curricular.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/oferta-turmas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.OfertaTurmasView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Oferta de Turmas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCriarTurmas" mnemonicParsing="false" onAction="#onCriarTurmasClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Criar Turmas">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaTurma" prefHeight="36.0" promptText="Buscar por código da turma ou código da disciplina..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTurmas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigoTurma" prefWidth="130.0" text="Código Turma" />
            <TableColumn fx:id="colCodigoDisciplina" prefWidth="150.0" text="Cód. Disciplina" />
            <TableColumn fx:id="colSemestre" prefWidth="120.0" text="Semestre" />
            <TableColumn fx:id="colHorario" prefWidth="180.0" text="Horário" />
            <TableColumn fx:id="colVagas" prefWidth="100.0" text="Vagas" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/perfil-tae.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.ssqm.portal.view.views.tae.PerfilTAEView"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/protocolo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/relatorios.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/tae-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./src/main/resources/com/ssqm/portal/fxmls/tae/tae-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.shape.Arc?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellTAE" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.tae.TAEShellView">
   <left>
      <VBox fx:id="vboxMenu" maxWidth="300.0" minWidth="250.0" spacing="25.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" spacing="10.0">
               <children>
                  <Arc fill="#1e90ff" length="270.0" radiusX="20.0" radiusY="18.0" startAngle="45.0" stroke="BLACK" strokeType="INSIDE" type="ROUND" />
                  <Label minWidth="0.0" style="-fx-text-fill: #f0f0eb;" text="Portal TAE" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="27.0" />
                     </font>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="6.0" VBox.vgrow="ALWAYS">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField fx:id="txtBuscarMenu" minWidth="0.0" prefHeight="28.0" promptText="Buscar Item de Menu" style="-fx-border-color: #f0f0eb;" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-calendar-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnCalendarioAcademico" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnCalendarioAcademicoButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Calendário Acadêmico" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-graduation-cap" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoCursos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoCursosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de Cursos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-user-graduate" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoDiscentes" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoDiscentesButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Gestão de Discentes" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-chalkboard-teacher" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoDocentes" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoDocentesButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de Docentes" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-card" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoTAEs" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoTAEsButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de TAEs" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-layer-group" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnOfertaTurmas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnOfertaTurmasButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Oferta de Turmas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clipboard" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnProtocolos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnProtocolosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Protocolos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-chart-bar" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnRelatorios" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnRelatoriosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Relatórios" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>
```

### ./src/main/resources/com/ssqm/portal/fxmls/troca_senha_obrigatoria.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./src/main/resources/com/ssqm/portal/fxmls/visualizador-doc.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.web.WebView?>

<BorderPane prefHeight="600.0" prefWidth="800.0"
            xmlns="http://javafx.com/javafx/21"
            xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.gui.views.comum.VisualizadorDocView">

    <!-- Barra Superior -->
    <top>
        <HBox alignment="CENTER_LEFT" spacing="15.0" style="-fx-padding: 12; -fx-background-color: #f4f4f4;">
            <Label fx:id="lblTituloDoc" text="Documento" style="-fx-font-weight: bold; -fx-font-size: 16px;" />
            <Pane HBox.hgrow="ALWAYS" />
            <Button fx:id="btnBaixar" text="Baixar" onAction="#onBaixarClick" />
            <Button fx:id="btnFechar" text="Fechar" onAction="#onFecharClick" />
        </HBox>
    </top>

    <!-- Área de Visualização -->
    <center>
        <StackPane fx:id="containerVisualizacao">
            <WebView fx:id="webViewDocumento" />
        </StackPane>
    </center>

</BorderPane>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/boletim.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.BoletimView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Boletim Acadêmico" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox alignment="CENTER_LEFT" prefHeight="0.0" spacing="20.0" VBox.vgrow="NEVER">
         <padding>
            <Insets left="28.0" top="10.0" />
         </padding>
         <children>
            <FontIcon iconColor="#1c1c1c" iconLiteral="far-user-circle" iconSize="55" />
            <VBox alignment="CENTER_LEFT" spacing="4.0">
               <children>
                  <Label fx:id="lblNomeAluno" text="Discente: [Nome do Aluno]" textFill="#1c1c1c">
                     <font>
                        <Font name="Tahoma Bold" size="15.0" />
                     </font>
                  </Label>
                  <Label fx:id="lblInfoCurso" text="Matrícula: [000000]  |  Curso: [Curso]  |  Semestre: 2026.2" textFill="#4a4a4a">
                     <font>
                        <Font name="Tahoma" size="13.0" />
                     </font>
                  </Label>
               </children>
            </VBox>
         </children>
      </HBox>
      <TableView fx:id="tblBoletim" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn fx:id="colCodigo" prefWidth="91.0" text="Código" />
          <TableColumn fx:id="colDisciplina" minWidth="80.0" prefWidth="202.0" text="Disciplina" />
          <TableColumn fx:id="colCargaHoraria" prefWidth="95.0" text="C.H." />
          <TableColumn fx:id="colCreditos" prefWidth="108.0" text="CRD" />
          <TableColumn fx:id="colMedia" prefWidth="107.0" text="Média" />
          <TableColumn fx:id="colConceito" prefWidth="134.0" text="Conceito" />
          <TableColumn fx:id="colResultado" prefWidth="132.0" text="Resultado" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/discente-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import com.calendarfx.view.YearMonthView?>
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<ScrollPane fitToWidth="true" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="680.0" style="-fx-background-color: #F0F0EB;" vbarPolicy="ALWAYS" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.DiscenteHomeView">
   <content>
      <VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="1500.0" spacing="20.0" style="-fx-background-color: #F0F0EB;">
         <children>
            <HBox alignment="CENTER_LEFT" fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="86.0" spacing="10.0" VBox.vgrow="NEVER">
               <children>
                  <FontIcon iconColor="#1c1c1c" iconLiteral="fas-home" iconSize="55" text="" wrappingWidth="74.0" />
                  <Label alignment="BOTTOM_LEFT" prefHeight="75.0" text="Início" textFill="#1c1c1c">
                     <font>
                        <Font name="SansSerif Bold" size="54.0" />
                     </font>
                  </Label>
               </children>
               <opaqueInsets>
                  <Insets />
               </opaqueInsets>
               <VBox.margin>
                  <Insets left="31.0" />
               </VBox.margin>
            </HBox>
            <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="0.0" text="Olá, [Usuário]!    -   [Curso]     |     Semestre 2026.2" textFill="#1e90ff" wrapText="true">
               <font>
                  <Font name="Tahoma Bold" size="22.0" />
               </font>
               <VBox.margin>
                  <Insets left="110.0" right="20.0" />
               </VBox.margin>
            </Label>
            <HBox maxWidth="1.7976931348623157E308" prefHeight="110.0" spacing="40.0" stylesheets="@../../styles/style.css" VBox.vgrow="NEVER">
               <children>
                  <TabPane fx:id="tabPaneScore" prefHeight="150.0" prefWidth="185.0" tabClosingPolicy="UNAVAILABLE">
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma;" text="Score">
                           <content>
                              <HBox fx:id="hBoxScore" maxWidth="1.7976931348623157E308" prefHeight="124.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
                  <TabPane fx:id="tabPaneMaterias" layoutX="60.0" layoutY="10.0" prefHeight="150.0" prefWidth="185.0" tabClosingPolicy="UNAVAILABLE">
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma;" text="Matérias">
                           <content>
                              <HBox fx:id="hBoxMaterias" prefHeight="124.0" prefWidth="167.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="50.0" />
               </VBox.margin>
               <padding>
                  <Insets left="60.0" />
               </padding>
            </HBox>
            <HBox fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="305.0">
               <children>
                  <TabPane fx:id="tabPaneRecados" prefHeight="326.0" prefWidth="257.0" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE">
                     <HBox.margin>
                        <Insets left="100.0" />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahoma; -fx-background-radius: 15;" text="Meus Recados">
                           <content>
                              <VBox fx:id="vBoxRecados" prefHeight="276.0" prefWidth="298.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="39.0" prefWidth="255.0" text="0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="39.0" />
                                       </font>
                                       <VBox.margin>
                                          <Insets top="100.0" />
                                       </VBox.margin>
                                    </Label>
                                    <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="49.0" prefWidth="255.0" text="mensagens para você" textFill="#1c1c1c">
                                       <padding>
                                          <Insets bottom="30.0" />
                                       </padding>
                                       <font>
                                          <Font name="Arial Bold" size="10.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </VBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="10.0" />
               </VBox.margin>
            </HBox>
            <HBox fillHeight="false" layoutX="10.0" layoutY="606.0" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css">
               <children>
                  <VBox alignment="TOP_CENTER" HBox.hgrow="ALWAYS">
                     <children>
                        <TabPane fx:id="tabPaneCalendario" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                           <tabs>
                              <Tab fx:id="TabCalendario" style="-fx-background-radius: 15; -fx-font-family: Tahoma;" text="Calendário Acadêmico">
                                 <content>
                                    <VBox fx:id="vBoxCalendario" alignment="CENTER_RIGHT" spacing="8.0" style="-fx-border-color: #dcdcdc;">
                                       <children>
                                          <YearMonthView availabilityFill="#2021321a" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" />
                                       </children>
                                    </VBox>
                                 </content>
                              </Tab>
                           </tabs>
                        </TabPane>
                        <ListView minWidth="0.0" style="-fx-background-color: #f0f0eb; -fx-border-color: #e4e4e4;" VBox.vgrow="ALWAYS">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                        </ListView>
                     </children>
                     <HBox.margin>
                        <Insets left="70.0" />
                     </HBox.margin>
                  </VBox>
               </children>
            </HBox>
            <VBox prefHeight="234.0" prefWidth="720.0" />
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </content>
</ScrollPane>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/discente-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellDiscente" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.DiscenteShellView">
   <left>
      <VBox fx:id="vboxMenu" maxWidth="300.0" minWidth="250.0" spacing="40.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" fillHeight="false" spacing="10.0">
               <children>
                  <StackPane prefHeight="149.0" prefWidth="170.0" stylesheets="@../../styles/style.css" HBox.hgrow="NEVER">
                     <children>
                        <Region fx:id="logoVazadaCelina" prefHeight="131.0" prefWidth="112.0" />
                        <Region fx:id="logoCelina" prefHeight="117.0" prefWidth="98.0" />
                     </children>
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                  </StackPane>
                  <Label minWidth="0.0" prefHeight="75.0" prefWidth="139.0" style="-fx-text-fill: #1e90ff;" text="Celina Discentes" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="19.0" />
                     </font>
                     <HBox.margin>
                        <Insets />
                     </HBox.margin>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="12.0" VBox.vgrow="ALWAYS">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                     <VBox.margin>
                        <Insets />
                     </VBox.margin>
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField minWidth="0.0" prefHeight="28.0" promptText="Buscar Item de Menu" style="-fx-border-color: #f0f0eb;" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-home" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHome" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHomeButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Início" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-newspaper" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnBoletim" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnBoletimButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Boletim" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clock" iconSize="20" text="" wrappingWidth="25.0" />
                        <Button fx:id="btnHorarios" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHorariosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Horários" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-book" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHistorico" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHistoricoButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Histórico" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-folder-open" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnMatricula" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnMatriculaButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Matrícula" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" layoutX="10.0" layoutY="378.0" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clipboard" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnProtocolos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnProtocolosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Protocolos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor></Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/historico.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.HistoricoView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Histórico Acadêmico" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox alignment="CENTER_LEFT" prefHeight="0.0" spacing="20.0" VBox.vgrow="NEVER">
         <padding>
            <Insets left="28.0" top="10.0" />
         </padding>
         <children>
            <FontIcon iconColor="#1c1c1c" iconLiteral="far-user-circle" iconSize="55" />
            <VBox alignment="CENTER_LEFT" spacing="4.0">
               <children>
                  <Label fx:id="lblNomeAluno" text="Discente: [Nome do Aluno]" textFill="#1c1c1c">
                     <font>
                        <Font name="Tahoma Bold" size="15.0" />
                     </font>
                  </Label>
                  <Label fx:id="lblInfoCurso" text="Matrícula: [000000]  |  Curso: [Curso]  |  Semestre: 2026.2" textFill="#4a4a4a">
                     <font>
                        <Font name="Tahoma" size="13.0" />
                     </font>
                  </Label>
               </children>
            </VBox>
         </children>
      </HBox>
      <TableView fx:id="tblBoletim" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn fx:id="colCodigo" prefWidth="91.0" text="Código" />
          <TableColumn fx:id="colDisciplina" minWidth="80.0" prefWidth="202.0" text="Disciplina" />
          <TableColumn fx:id="colCargaHoraria" prefWidth="95.0" text="C.H." />
          <TableColumn fx:id="colCreditos" prefWidth="108.0" text="CRD" />
          <TableColumn fx:id="colMedia" prefWidth="107.0" text="Média" />
          <TableColumn fx:id="colConceito" prefWidth="134.0" text="Conceito" />
          <TableColumn fx:id="colResultado" prefWidth="132.0" text="Resultado" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/horarios.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="35.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.HorariosView">
   <children>
      <HBox alignment="CENTER" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Meus Horários" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </HBox>
      <GridPane gridLinesVisible="true" maxWidth="1.7976931348623157E308">
        <columnConstraints>
          <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
          <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
            <ColumnConstraints hgrow="SOMETIMES" minWidth="10.0" prefWidth="100.0" />
        </columnConstraints>
        <rowConstraints>
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
          <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
            <RowConstraints minHeight="40.0" vgrow="SOMETIMES" />
        </rowConstraints>
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="MATUTINO" wrapText="true">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Seg" wrapText="true" GridPane.columnIndex="1">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Ter" wrapText="true" GridPane.columnIndex="2">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="300.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Qua" wrapText="true" GridPane.columnIndex="3">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="445.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Qui" wrapText="true" GridPane.columnIndex="4">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="590.0" layoutY="25.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Sex" wrapText="true" GridPane.columnIndex="5">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding>
            </Label>
            <Label alignment="CENTER" contentDisplay="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="7:30 - 9:10" wrapText="true" GridPane.rowIndex="1">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="72.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="9:10 - 11:00" wrapText="true" GridPane.rowIndex="2">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="119.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="11:00 - 12:40" wrapText="true" GridPane.rowIndex="3">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="10.0" layoutY="72.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #EB4C59;" text="Lógica" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="1">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="57.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #FFD738;" text="APII" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="2">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="155.0" layoutY="104.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #60FF38;" text="Física" wrapText="true" GridPane.columnIndex="1" GridPane.rowIndex="3">
               <padding>
                  <Insets bottom="8.0" left="8.0" right="8.0" top="8.0" />
               </padding></Label>
         </children>
      </GridPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/matricula.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.MatriculaView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Matrícula" textFill="#1c1c1c" wrapText="true" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Disciplinas disponíveis para efetuar a matrícula:" wrapText="true">
         <font>
            <Font name="Tahoma Bold" size="13.0" />
         </font>
      </Label>
      <ScrollPane fitToWidth="true" hbarPolicy="NEVER" style="-fx-background-color: transparent; -fx-background: #f0f0eb;" VBox.vgrow="ALWAYS">
         <content>
            <VBox>
               <children>
                  <TitledPane expanded="false" maxWidth="1.7976931348623157E308" text="Algoritmos e Programação II (60h) (3crd)" VBox.vgrow="NEVER">
                    <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="MAÍSA SOARES" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="MAÍSA SOARES" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
                  <TitledPane layoutX="15.0" layoutY="15.0" maxWidth="1.7976931348623157E308" text="Cálculo II (60h) (3crd)">
                     <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="FLAULLES BOONE" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="CLÊNIA ANDRADE" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                     </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
                  <TitledPane expanded="false" layoutX="15.0" layoutY="283.0" maxWidth="1.7976931348623157E308" text="Matemática Discreta (60h) (3crd)">
                     <content>
                        <VBox spacing="6.0">
                           <children>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Pré Requisito: [Código]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="TEÓRICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Alzira Ferreira" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="PRÁTICA" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets top="8.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="Roque Mendes" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <Label alignment="TOP_LEFT" maxWidth="1.7976931348623157E308" minHeight="-Infinity" text="[dia e horário]" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="14.0" />
                                 </font>
                                 <VBox.margin>
                                    <Insets left="35.0" />
                                 </VBox.margin>
                              </Label>
                              <HBox alignment="CENTER_RIGHT">
                                 <children>
                                    <Button maxWidth="1.7976931348623157E308" minHeight="-Infinity" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Efetuar Matrícula">
                                       <cursor>
                                          <Cursor fx:constant="HAND" />
                                       </cursor>
                                       <padding>
                                          <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
                                       </padding>
                                    </Button>
                                 </children>
                                 <VBox.margin>
                                    <Insets top="10.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                           <padding>
                              <Insets bottom="12.0" left="15.0" right="15.0" top="12.0" />
                           </padding>
                        </VBox>
                     </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
               <padding>
                  <Insets bottom="5.0" left="5.0" right="8.0" top="5.0" />
               </padding>
            </VBox>
         </content>
      </ScrollPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/novo-protocolo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="300.0" prefWidth="450.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER_LEFT" prefHeight="56.0" prefWidth="670.0">
         <children>
            <Label text="Nova solicitação de Protocolo">
               <font>
                  <Font name="Tahoma Bold" size="19.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <VBox prefHeight="142.0" prefWidth="420.0" spacing="20.0">
         <children>
            <VBox prefHeight="55.0" prefWidth="670.0" spacing="5.0">
               <children>
                  <Label text="Tipo de Requerimento:">
                     <font>
                        <Font name="SansSerif Regular" size="13.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbTipoRequerimento" prefHeight="39.0" prefWidth="223.0" promptText="Selecione o tipo de serviço" style="-fx-background-color: #ffffff; -fx-border-color: #d0d0c8; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 6 10 6 10;">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </ComboBox>
               </children>
            </VBox>
            <VBox prefHeight="59.0" prefWidth="670.0">
               <children>
                  <Label prefWidth="133.0" text="Justificativa:">
                     <font>
                        <Font name="SansSerif Regular" size="13.0" />
                     </font>
                  </Label>
                  <TextArea prefHeight="200.0" prefWidth="200.0" />
               </children>
            </VBox>
         </children>
      </VBox>
      <HBox alignment="BOTTOM_RIGHT" prefHeight="46.0" prefWidth="420.0" spacing="10.0">
         <children>
            <Button mnemonicParsing="false" style="-fx-background-color: #c0c0c0;" text="Cancelar">
               <font>
                  <Font name="SansSerif Bold" size="11.0" />
               </font>
            </Button>
            <Button layoutX="363.0" layoutY="30.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b;" text="Confirmar">
               <font>
                  <Font name="SansSerif Bold" size="11.0" />
               </font>
            </Button>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/perfil-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Perfil Acadêmico" textFill="#1c1c1c" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TabPane fx:id="tabPanePessoais" prefHeight="352.0" prefWidth="705.0" style="-fx-background-color: transparent;" tabClosingPolicy="UNAVAILABLE" VBox.vgrow="ALWAYS">
        <tabs>
          <Tab text="Dados Pessoais">
            <content>
                  <GridPane fx:id="gridDadosPessoais">
                    <columnConstraints>
                      <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                      <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                    </columnConstraints>
                    <rowConstraints>
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                      <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                    </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="linha-cinza" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
            </content>
          </Tab>
            <Tab text="Contato">
               <content>
                  <GridPane fx:id="gridDadosPessoais1">
                     <columnConstraints>
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                     </columnConstraints>
                     <rowConstraints>
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                     </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
               </content>
            </Tab>
            <Tab text="Endereço">
               <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0" spacing="20.0">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Logradouro: [endereço]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CEP: [00000-000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Imóvel: [000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Complemento: [complemento]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Bairro: [bairro]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF: [XX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="64.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Cidade: [cidade]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                     <padding>
                        <Insets bottom="20.0" left="20.0" right="20.0" top="20.0" />
                     </padding>
                  </VBox>
               </content>
            </Tab>
            <Tab text="Documentos">
               <content>
                  <GridPane fx:id="gridDadosPessoais11">
                     <columnConstraints>
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="20.0" />
                        <ColumnConstraints hgrow="SOMETIMES" percentWidth="30.0" />
                     </columnConstraints>
                     <rowConstraints>
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                        <RowConstraints minHeight="10.0" prefHeight="30.0" vgrow="SOMETIMES" />
                     </rowConstraints>
                     <children>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome Completo">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedro de Alcântara Francisco António João Carlos Xavier de Paula Miguel Rafael Joaquim José " wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3">
                           <GridPane.margin>
                              <Insets />
                           </GridPane.margin>
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="CPF" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="166.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="4002-8922" GridPane.columnIndex="1" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="RG" GridPane.columnIndex="2" GridPane.rowIndex="1">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="3141592" GridPane.columnIndex="3" GridPane.rowIndex="1">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Órgão emissor" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="SSP" GridPane.columnIndex="1" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="10.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="UF de emissão" GridPane.columnIndex="2" GridPane.rowIndex="2">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="BA" GridPane.columnIndex="3" GridPane.rowIndex="2">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Sexo" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Data de nascimento" wrapText="true" GridPane.columnIndex="2" GridPane.rowIndex="3">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="71.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="M" GridPane.columnIndex="1" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="01/04/2050" GridPane.columnIndex="3" GridPane.rowIndex="3">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Naturalidade" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Pedrinhas" GridPane.columnIndex="1" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nacionalidade" GridPane.columnIndex="2" GridPane.rowIndex="4">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="503.0" layoutY="101.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="Porto-riquenha" GridPane.columnIndex="3" GridPane.rowIndex="4">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="40.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome do pai" GridPane.rowIndex="6">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="132.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" styleClass="linha-cinza" text="João e o pé de feijão" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="6">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Nome da mãe" GridPane.rowIndex="5">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="162.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Maria maria" wrapText="true" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="5">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                        <Label alignment="CENTER_RIGHT" layoutX="10.0" layoutY="192.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-font-size: 12; -fx-font-family: SansSerif; -fx-font-weight: bold;" styleClass="ficha-label" text="Estado civil" GridPane.rowIndex="7">
                           <font>
                              <Font name="SansSerif Regular" size="17.0" />
                           </font>
                           <padding>
                              <Insets right="15.0" />
                           </padding>
                        </Label>
                        <Label layoutX="151.0" layoutY="180.0" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Disponível" GridPane.columnIndex="1" GridPane.columnSpan="3" GridPane.rowIndex="7">
                           <padding>
                              <Insets left="15.0" />
                           </padding>
                        </Label>
                     </children>
                  </GridPane>
               </content>
            </Tab>
            <Tab text="Dados Acadêmicos">
               <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0" spacing="20.0">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Situação: [situação]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Ingresso: [ingresso]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Conclusão: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="10.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Matriz curricular id: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Período Saída: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Atividades Extras: [0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                     <padding>
                        <Insets bottom="20.0" left="20.0" right="20.0" top="20.0" />
                     </padding>
                  </VBox>
               </content>
            </Tab>
        </tabs>
      </TabPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/discente/protocolo-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.discente.ProtocoloDiscenteView">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Meus Protocolos" textFill="#1c1c1c" HBox.hgrow="ALWAYS">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TableView maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css" VBox.vgrow="ALWAYS">
        <columns>
          <TableColumn prefWidth="75.0" text="Nº Protocolo" />
          <TableColumn prefWidth="75.0" text="Tipo de Serviço" />
            <TableColumn prefWidth="75.0" text="Data de Abertura" />
            <TableColumn prefWidth="75.0" text="Status" />
        </columns>
         <columnResizePolicy>
            <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
         </columnResizePolicy>
      </TableView>
      <HBox alignment="BOTTOM_RIGHT" prefHeight="107.0" prefWidth="705.0">
         <children>
            <Button fx:id="btnNovoProtocolo" mnemonicParsing="false" onAction="#OnNovoProtocoloButtonClick" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-border-radius: 20; -fx-background-radius: 20;" text="Novo Protocolo">
               <font>
                  <Font name="SansSerif Bold" size="13.0" />
               </font>
               <padding>
                  <Insets bottom="6.0" left="16.0" right="16.0" top="6.0" />
               </padding>
            </Button>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/avisos.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vBoxAvisos" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Avisos" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <VBox prefHeight="297.0" prefWidth="705.0" spacing="10.0" style="-fx-border-color: #c0c0c0;">
         <children>
            <Label prefHeight="15.0" prefWidth="270.0" style="-fx-font-family: tahoma; -fx-font-size: 15;" text="Novo Comunicado" textFill="#1c1c1c">
               <VBox.margin>
                  <Insets left="15.0" top="10.0" />
               </VBox.margin>
               <font>
                  <Font name="Tahoma Bold" size="47.0" />
               </font>
            </Label>
            <VBox prefHeight="64.0" prefWidth="703.0" spacing="10.0">
               <children>
                  <Label text="Turma/Disciplina:">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <ComboBox fx:id="cbxTurma" prefWidth="150.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </ComboBox>
               </children>
            </VBox>
            <VBox layoutX="11.0" layoutY="50.0" prefHeight="64.0" prefWidth="637.0" spacing="10.0">
               <children>
                  <Label text="Título">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <HBox prefHeight="23.0" prefWidth="501.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                     <children>
                        <TextField fx:id="txtTitulo" prefHeight="23.0" prefWidth="305.0" />
                     </children>
                  </HBox>
               </children>
            </VBox>
            <VBox layoutX="11.0" layoutY="124.0" prefHeight="64.0" prefWidth="637.0" spacing="10.0">
               <children>
                  <Label text="Mensagem">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                  </Label>
                  <HBox fillHeight="false" prefHeight="23.0" prefWidth="501.0">
                     <VBox.margin>
                        <Insets left="15.0" />
                     </VBox.margin>
                     <children>
                        <TextArea fx:id="txaMensagem" prefHeight="37.0" prefWidth="304.0" />
                     </children>
                  </HBox>
               </children>
            </VBox>
            <HBox alignment="BOTTOM_RIGHT" fillHeight="false" prefHeight="35.0" prefWidth="703.0">
               <children>
                  <Button fx:id="btnAviso" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Adicionar aviso">
                     <HBox.margin>
                        <Insets bottom="5.0" right="15.0" />
                     </HBox.margin>
                  </Button>
               </children>
            </HBox>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </VBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/conteudo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxConteudos" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Conteúdos" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox fillHeight="false">
         <children>
            <VBox>
               <children>
                  <TitledPane animated="false" prefHeight="287.0" prefWidth="598.0" text="Algoritmos e Programação II 2026.2" VBox.vgrow="NEVER">
                    <content>
                      <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="279.0" prefWidth="596.0">
                           <children>
                              <TableView fx:id="tblConteudos" layoutX="9.0" layoutY="21.0" prefHeight="200.0" prefWidth="576.0">
                                <columns>
                                  <TableColumn prefWidth="75.0" text="Nº" />
                                    <TableColumn prefWidth="75.0" text="Situação" />
                                  <TableColumn prefWidth="75.0" text="Data" />
                                    <TableColumn prefWidth="75.0" text="Assunto" />
                                </columns>
                                 <columnResizePolicy>
                                    <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                                 </columnResizePolicy>
                              </TableView>
                              <Button fx:id="btnConteudo" layoutX="459.0" layoutY="226.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-border-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Adicionar conteúdo" />
                           </children>
                        </AnchorPane>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
            </VBox>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/detalhe-turma.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/docente-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import com.calendarfx.view.YearMonthView?>
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<ScrollPane fitToWidth="true" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="680.0" style="-fx-background-color: #F0F0EB;" vbarPolicy="ALWAYS" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <content>
      <VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="1500.0" spacing="20.0" style="-fx-background-color: #F0F0EB;">
         <children>
            <HBox alignment="CENTER_LEFT" fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="86.0" spacing="10.0" VBox.vgrow="NEVER">
               <children>
                  <FontIcon iconColor="#1c1c1c" iconLiteral="fas-home" iconSize="55" text="" wrappingWidth="74.0" />
                  <Label alignment="BOTTOM_CENTER" prefHeight="75.0" prefWidth="146.0" text="Início" textFill="#1c1c1c">
                     <font>
                        <Font name="SansSerif Bold" size="54.0" />
                     </font>
                  </Label>
               </children>
               <opaqueInsets>
                  <Insets />
               </opaqueInsets>
               <VBox.margin>
                  <Insets left="31.0" />
               </VBox.margin>
            </HBox>
            <Label maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="0.0" text="Olá, [Usuário]!    -   [Dep]        |     Semestre 2026.2" textFill="#1e90ff" wrapText="true">
               <font>
                  <Font name="Tahoma Bold" size="22.0" />
               </font>
               <VBox.margin>
                  <Insets left="110.0" right="20.0" />
               </VBox.margin>
            </Label>
            <HBox maxWidth="1.7976931348623157E308" prefHeight="110.0" spacing="40.0" stylesheets="@../../styles/style.css" VBox.vgrow="NEVER">
               <children>
                  <TabPane fx:id="tabPaneMaterias" layoutX="60.0" layoutY="10.0" prefHeight="150.0" prefWidth="185.0">
                     <tabs>
                        <Tab style="-fx-font-family: Tahona;" text="Matérias">
                           <content>
                              <HBox fx:id="hBoxMaterias" prefHeight="124.0" prefWidth="167.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="94.0" prefWidth="183.0" text="0.0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="33.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </HBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="50.0" />
               </VBox.margin>
               <padding>
                  <Insets left="60.0" />
               </padding>
            </HBox>
            <HBox fillHeight="false" maxWidth="1.7976931348623157E308" prefHeight="305.0">
               <children>
                  <TabPane fx:id="tabPaneRecados" prefHeight="326.0" prefWidth="257.0" stylesheets="@../../styles/style.css">
                     <HBox.margin>
                        <Insets left="100.0" />
                     </HBox.margin>
                     <tabs>
                        <Tab style="-fx-font-family: Tahona; -fx-background-radius: 15;" text="Meus Recados">
                           <content>
                              <VBox fx:id="vBoxRecados" prefHeight="276.0" prefWidth="298.0" style="-fx-border-color: #dcdcdc;">
                                 <children>
                                    <Label alignment="CENTER" prefHeight="39.0" prefWidth="255.0" text="0" textFill="DODGERBLUE">
                                       <font>
                                          <Font name="Arial Bold" size="39.0" />
                                       </font>
                                       <VBox.margin>
                                          <Insets top="100.0" />
                                       </VBox.margin>
                                    </Label>
                                    <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="49.0" prefWidth="255.0" text="mensagens para você" textFill="#1c1c1c">
                                       <padding>
                                          <Insets bottom="30.0" />
                                       </padding>
                                       <font>
                                          <Font name="Arial Bold" size="10.0" />
                                       </font>
                                    </Label>
                                 </children>
                              </VBox>
                           </content>
                        </Tab>
                     </tabs>
                  </TabPane>
               </children>
               <VBox.margin>
                  <Insets left="10.0" />
               </VBox.margin>
            </HBox>
            <HBox fillHeight="false" layoutX="10.0" layoutY="606.0" maxWidth="1.7976931348623157E308" stylesheets="@../../styles/style.css">
               <children>
                  <VBox alignment="TOP_CENTER" prefHeight="407.0" prefWidth="671.0">
                     <children>
                        <TabPane fx:id="tabPaneCalendario" prefHeight="301.0" prefWidth="631.0" stylesheets="@../../styles/style.css">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                           <tabs>
                              <Tab fx:id="TabCalendario" style="-fx-background-radius: 15; -fx-font-family: Tahoma;" text="Calendário Acadêmico">
                                 <content>
                                    <VBox fx:id="vBoxCalendario" alignment="CENTER_RIGHT" prefHeight="229.0" prefWidth="430.0" spacing="8.0" style="-fx-border-color: #dcdcdc;;">
                                       <children>
                                          <YearMonthView availabilityFill="#2021321a" prefHeight="265.0" prefWidth="428.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" />
                                       </children>
                                    </VBox>
                                 </content>
                              </Tab>
                           </tabs>
                        </TabPane>
                        <ListView prefHeight="107.0" prefWidth="698.0" style="-fx-background-color: #f0f0eb; -fx-border-color: #e4e4e4;" VBox.vgrow="ALWAYS">
                           <VBox.margin>
                              <Insets left="40.0" />
                           </VBox.margin>
                        </ListView>
                     </children>
                     <HBox.margin>
                        <Insets left="70.0" />
                     </HBox.margin>
                  </VBox>
               </children>
            </HBox>
            <VBox prefHeight="234.0" prefWidth="720.0" />
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </content>
</ScrollPane>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/docente-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellDocente" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.docente.DocenteShellView">
   <left>
      <VBox prefWidth="289.0" spacing="40.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" fillHeight="false" spacing="10.0">
               <children>
                  <StackPane prefHeight="164.0" prefWidth="189.0" stylesheets="@../../styles/style.css" HBox.hgrow="NEVER">
                     <children>
                        <Region fx:id="logoVazadaCelina" prefHeight="131.0" prefWidth="112.0" />
                        <Region fx:id="logoCelina" prefHeight="129.0" prefWidth="148.0" />
                     </children>
                  </StackPane>
                  <Label minWidth="0.0" prefHeight="75.0" prefWidth="139.0" style="-fx-text-fill: #1e90ff;" text="Celina Docentes" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="19.0" />
                     </font>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="12.0">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField prefHeight="28.0" promptText="Buscar Item de Menu" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-home" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnHome" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnHomeButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 15; -fx-font-weight: bold; -fx-border-color: transparent;" text="Início" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-book-reader" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnTurmas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnTurmasButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Turmas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-scroll" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnLancamentoNotas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnLancamentoNotasButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-font-size: 15; -fx-font-weight: bold; -fx-border-color: transparent;" text="Lançamento de Notas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-book" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnLancamentoFreq" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnLancamentoFreqButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Lançamento de Frequência" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-pen" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnConteudo" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnConteudoButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Conteúdo" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" layoutX="10.0" layoutY="378.0" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-exclamation-triangle" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnAvisos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnAvisosButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Avisos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="45.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 15; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/lancamento-frequencia.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxLancamentoFreq" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="650.0" prefWidth="1024.0" spacing="25.0" style="-fx-background-color: #f0f0eb;" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox fillHeight="false" prefHeight="100.0" prefWidth="200.0">
         <children>
            <Label prefHeight="100.0" prefWidth="335.0" text="Lançamento de Frequência:">
               <font>
                  <Font name="Arial Black" size="21.0" />
               </font>
            </Label>
         </children>
         <VBox.margin>
            <Insets left="18.0" />
         </VBox.margin>
      </HBox>
      <HBox fillHeight="false">
         <VBox.margin>
            <Insets left="25.0" />
         </VBox.margin>
         <children>
            <VBox prefHeight="75.0" prefWidth="1159.0">
               <children>
                  <Label contentDisplay="CENTER" prefHeight="226.0" prefWidth="241.0" text="Disciplina:">
                     <font>
                        <Font name="SansSerif Regular" size="15.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbxDisciplina" prefHeight="25.0" prefWidth="271.0" />
               </children>
            </VBox>
            <VBox layoutX="10.0" layoutY="10.0" prefHeight="75.0" prefWidth="1024.0">
               <children>
                  <Label contentDisplay="CENTER" prefHeight="226.0" prefWidth="241.0" text="Mês de Referência:">
                     <font>
                        <Font name="SansSerif Regular" size="15.0" />
                     </font>
                  </Label>
                  <ComboBox fx:id="cbxMes" prefHeight="25.0" prefWidth="271.0" />
               </children>
            </VBox>
         </children>
      </HBox>
      <HBox fillHeight="false" prefHeight="314.0" prefWidth="1024.0">
         <children>
            <TableView fx:id="tblFrequencia" prefHeight="306.0" prefWidth="1024.0" stylesheets="@../../styles/style.css">
              <columns>
                <TableColumn prefWidth="75.0" text="Matrícula" />
                <TableColumn prefWidth="75.0" text="Aluno" />
                  <TableColumn prefWidth="75.0" text="07/12" />
                  <TableColumn prefWidth="75.0" text="08/12" />
                  <TableColumn prefWidth="75.0" text="Subtotal" />
              </columns>
               <columnResizePolicy>
                  <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
               </columnResizePolicy>
               <HBox.margin>
                  <Insets left="10.0" right="10.0" />
               </HBox.margin>
            </TableView>
         </children>
      </HBox>
      <HBox alignment="BOTTOM_RIGHT" fillHeight="false" prefHeight="100.0" prefWidth="200.0">
         <children>
            <Button fx:id="btnCancelar" alignment="BOTTOM_LEFT" contentDisplay="BOTTOM" mnemonicParsing="false" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Cancelar">
               <HBox.margin>
                  <Insets bottom="20.0" right="20.0" />
               </HBox.margin>
            </Button>
            <Button fx:id="btnLancar" alignment="BOTTOM_LEFT" contentDisplay="BOTTOM" layoutX="962.0" layoutY="77.0" mnemonicParsing="false" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-text-fill: #f0f0eb; -fx-border-radius: 20;" text="Lançar">
               <HBox.margin>
                  <Insets bottom="20.0" right="20.0" />
               </HBox.margin>
            </Button>
         </children>
         <VBox.margin>
            <Insets />
         </VBox.margin>
      </HBox>
   </children>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/lancamento-notas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<TabPane fx:id="tabPaneNotas" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="0.0" minWidth="0.0" prefHeight="650.0" prefWidth="1024.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" tabClosingPolicy="UNAVAILABLE" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.docente.LancamentoNotasView">
   <tabs>
      <Tab text="Unidade I">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas2" prefHeight="640.0" prefWidth="570.0" VBox.vgrow="NEVER">
                           <columns>
                              <TableColumn prefWidth="510.0" text="Aluno" />
                              <TableColumn minWidth="0.0" prefWidth="122.13336181640625" text="Nota 1" />
                              <TableColumn prefWidth="89.60003662109375" text="Nota 2" />
                              <TableColumn prefWidth="88.0" text="Nota 3" />
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar2" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
      <Tab text="Unidade II">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas3" prefHeight="640.0" prefWidth="570.0">
                           <columns>
                              <TableColumn prefWidth="510.0" text="Aluno" />
                              <TableColumn minWidth="0.0" prefWidth="122.13336181640625" text="Nota 1" />
                              <TableColumn prefWidth="89.60003662109375" text="Nota 2" />
                              <TableColumn prefWidth="88.0" text="Nota 3" />
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-background-radius: 20; -fx-text-fill: #f0f0eb;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar3" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-background-radius: 20; -fx-border-radius: 20; -fx-text-fill: #f0f0eb;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
      <Tab text="Unidade III">
         <content>
            <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0" style="-fx-background-color: #FDFBF7;">
               <children>
                  <VBox layoutX="250.0" layoutY="86.0" prefHeight="200.0" prefWidth="100.0" AnchorPane.bottomAnchor="0.0" AnchorPane.leftAnchor="0.0" AnchorPane.rightAnchor="0.0" AnchorPane.topAnchor="0.0">
                     <children>
                        <TableView fx:id="tblNotas1" editable="true" prefHeight="640.0" prefWidth="570.0" VBox.vgrow="NEVER">
                           <columns>
                              <TableColumn fx:id="col1Aluno" prefWidth="510.0">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Aluno" />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota1" minWidth="0.0" prefWidth="122.13336181640625">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 1 " />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota2" prefWidth="89.60003662109375">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 2" />
                                 </graphic>
                              </TableColumn>
                              <TableColumn fx:id="col1Nota3" prefWidth="88.0">
                                 <graphic>
                                    <Label maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Nota 3" />
                                 </graphic>
                              </TableColumn>
                           </columns>
                           <columnResizePolicy>
                              <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                           </columnResizePolicy>
                        </TableView>
                        <HBox alignment="CENTER_RIGHT" prefHeight="152.0" prefWidth="570.0" spacing="15.0">
                           <VBox.margin>
                              <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
                           </VBox.margin>
                           <children>
                              <Button fx:id="btnCancelar1" alignment="CENTER_RIGHT" mnemonicParsing="false" onAction="#OnCancelarButtonClick" style="-fx-background-color: #c2c2c2; -fx-text-fill: #f0f0eb; -fx-background-radius: 20;" text="Cancelar" textFill="#6e5d4f" />
                              <Button fx:id="btnLancar1" alignment="CENTER_RIGHT" layoutX="499.0" layoutY="12.0" mnemonicParsing="false" onAction="#OnLancarButtonClick" style="-fx-background-color: #5caf5b; -fx-text-fill: #f0f0eb; -fx-background-radius: 20; -fx-border-radius: 20;" text="Lançar" textFill="#3b2d1f" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
               </children>
               <padding>
                  <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
               </padding>
            </AnchorPane>
         </content>
      </Tab>
   </tabs>
</TabPane>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/perfil-docente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="-Infinity" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" fillHeight="false" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;" VBox.vgrow="NEVER">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" text="Perfil Acadêmico" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <TabPane fx:id="tabPanePessoais" prefHeight="352.0" prefWidth="705.0" style="-fx-background-color: transparent;" tabClosingPolicy="UNAVAILABLE" VBox.vgrow="NEVER">
        <tabs>
          <Tab text="Dados Pessoais">
            <content>
                  <VBox maxHeight="1.7976931348623157E308" prefHeight="600.0" style="-fx-border-color: #c2c0c0;">
                     <children>
                        <HBox>
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nome: [Nome do Aluno]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Pai: [Nome do Pai]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Mãe: [Nome da mãe]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="10.0" layoutY="10.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CPF: [000.000.000-00]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Orgão emissor: [XXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF de emissão: [XX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="64.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Título de eleitor: [000000000000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data da Expedição do Título: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Documento Militar: [XXXXXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="118.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Tipo Documento: [XXXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Órgão Expedidor: [XXX]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data da Expedição: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="172.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Sexo: [X]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nascimento: 00/00/0000">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nacionalidade: [nome país]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                        <HBox layoutX="25.0" layoutY="226.0">
                           <children>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Estado civil: [estado]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Naturalidade: [naturalidade]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                              <Label layoutX="10.0" layoutY="10.0" prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Telefone: [00 0000]">
                                 <font>
                                    <Font name="SansSerif Regular" size="17.0" />
                                 </font>
                              </Label>
                           </children>
                           <VBox.margin>
                              <Insets left="15.0" />
                           </VBox.margin>
                        </HBox>
                     </children>
                  </VBox>
            </content>
          </Tab>
            <Tab text="Dados Acadêmicos">
               <content>
                  <ScrollPane fitToWidth="true" hbarPolicy="NEVER" prefHeight="151.0" prefWidth="682.0" style="-fx-background-color: transparent; -fx-border-color: #c2c0c0;" vbarPolicy="ALWAYS">
                     <content>
                        <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0">
                           <children>
                              <HBox>
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Situação: [situação]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Ttulação: [titulação]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Vínculo: [vinculo]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="10.0" layoutY="10.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Departamento id: [id]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Habilitações: [habilitações]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Data de Início de Vínculo:[00/00/00]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                        </VBox>
                     </content>
                  </ScrollPane>
               </content>
            </Tab>
            <Tab text="Endereço">
               <content>
                  <ScrollPane fitToWidth="true" hbarPolicy="NEVER" prefHeight="151.0" prefWidth="682.0" style="-fx-background-color: transparent; -fx-border-color: #c2c0c0;" vbarPolicy="ALWAYS">
                     <content>
                        <VBox maxHeight="1.7976931348623157E308" prefHeight="170.0">
                           <children>
                              <HBox>
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Logradouro: [endereço]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="CEP: [00000-000]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Nº Imóvel: [000]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="25.0" layoutY="10.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Complemento: [complemento]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Bairro: [bairro]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="UF: [XX]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                              <HBox layoutX="25.0" layoutY="64.0">
                                 <children>
                                    <Label prefHeight="54.0" prefWidth="684.0" style="-fx-font-size: 12; -fx-font-family: SansSerif;" text="Cidade: [cidade]">
                                       <font>
                                          <Font name="SansSerif Regular" size="17.0" />
                                       </font>
                                    </Label>
                                 </children>
                                 <VBox.margin>
                                    <Insets left="15.0" />
                                 </VBox.margin>
                              </HBox>
                           </children>
                        </VBox>
                     </content>
                  </ScrollPane>
               </content>
            </Tab>
        </tabs>
      </TabPane>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/docente/turmas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TitledPane?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox fx:id="vboxTurmas" alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" minHeight="-Infinity" minWidth="-Infinity" prefHeight="680.0" prefWidth="735.0" spacing="20.0" style="-fx-background-color: #f0f0eb;" stylesheets="@../../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
   <children>
      <HBox alignment="CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="60.0" style="-fx-background-color: #c0c0c0;">
         <children>
            <Label alignment="CENTER" contentDisplay="CENTER" prefHeight="60.0" text="Suas Turmas" textFill="#1c1c1c">
               <font>
                  <Font name="Tahoma Bold" size="21.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox prefHeight="19.0" prefWidth="870.0">
         <children>
            <Label text="Turmas disponíveis:">
               <font>
                  <Font name="Tahoma Bold" size="13.0" />
               </font>
            </Label>
         </children>
      </HBox>
      <HBox>
         <children>
            <VBox>
               <children>
                  <TitledPane animated="false" prefHeight="174.0" prefWidth="598.0" text="Algoritmos e Programação II (60h) (3crd)" VBox.vgrow="NEVER">
                    <content>
                      <AnchorPane minHeight="0.0" minWidth="0.0" prefHeight="180.0" prefWidth="200.0">
                           <children>
                              <Label alignment="TOP_LEFT" layoutX="-2.0" layoutY="-11.0" prefHeight="201.0" prefWidth="880.0" text="Período: 2026.2  " textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutY="14.0" prefHeight="186.0" prefWidth="888.0" text="Total de Alunos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutY="39.0" prefHeight="171.0" prefWidth="898.0" text="Ativos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                              <Label alignment="TOP_LEFT" layoutX="-1.0" layoutY="66.0" prefHeight="154.0" prefWidth="909.0" text="Inativos:" textFill="#4a4a4a">
                                 <font>
                                    <Font name="SansSerif Regular" size="12.0" />
                                 </font>
                                 <padding>
                                    <Insets left="10.0" top="20.0" />
                                 </padding>
                              </Label>
                           </children>
                        </AnchorPane>
                    </content>
                     <font>
                        <Font name="SansSerif Bold" size="11.0" />
                     </font>
                  </TitledPane>
               </children>
            </VBox>
         </children>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>

```

### ./target/classes/com/ssqm/portal/fxmls/login.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Hyperlink?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<HBox alignment="CENTER" prefHeight="680.0" prefWidth="1024.0" style="-fx-background-color: #1C1C1C;" stylesheets="@../styles/style.css" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.LoginView">
   <children>
      <VBox alignment="CENTER" style="-fx-background-color: #1C1C1C;" HBox.hgrow="ALWAYS">
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
         <children>
            <StackPane maxHeight="-Infinity" maxWidth="-Infinity" prefHeight="404.0" prefWidth="404.0">
               <children>
                  <Region fx:id="logoVazadaCelinaLogin" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="440.0" prefWidth="450.0" />
                  <Region fx:id="logoCelina" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" prefHeight="425.0" prefWidth="447.0" />
               </children>
               <VBox.margin>
                  <Insets />
               </VBox.margin>
            </StackPane>
            <Label alignment="CENTER" contentDisplay="CENTER" layoutX="98.0" layoutY="445.0" prefHeight="206.0" prefWidth="463.0" style="-fx-font-family: Helvetica; -fx-font-size: 85;" text="PORTAL CELINA" textAlignment="CENTER" textFill="#f0f0eb" wrapText="true">
               <font>
                  <Font name="Arial Rounded MT Bold" size="18.0" />
               </font>
            </Label>
         </children>
      </VBox>
      <VBox alignment="CENTER" prefHeight="430.0" prefWidth="355.0" spacing="20.0" style="-fx-background-color: #F0F0EB;" HBox.hgrow="ALWAYS">
         <children>
            <VBox alignment="CENTER" maxHeight="-Infinity" maxWidth="-Infinity" prefWidth="360.0" spacing="20.0" VBox.vgrow="NEVER">
               <children>
                  <VBox alignment="CENTER" prefHeight="83.0" prefWidth="360.0">
                     <children>
                        <Label text="Bem-vindo(a) de volta!" textFill="#1c1c1c">
                           <font>
                              <Font name="Segoe UI Black" size="25.0" />
                           </font>
                        </Label>
                     </children>
                  </VBox>
                  <TextField fx:id="txtUsuario" blendMode="SRC_ATOP" promptText="Usuário" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB;" />
                  <VBox>
                     <children>
                        <StackPane alignment="CENTER_RIGHT">
                           <children>
                              <TextField fx:id="txtSenhaVisivel" managed="false" promptText="Senha" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB; -fx-padding: 5 35 5 8;" visible="false" />
                              <PasswordField fx:id="txtSenhaOculta" promptText="Senha" style="-fx-background-color: #F0F0EB; -fx-border-color: #ABABAB; -fx-padding: 5 35 5 8;" />
                              <Button mnemonicParsing="false" onAction="#onAlternarSenhaClick" style="-fx-background-color: transparent; -fx-border-color: transparent;">
                                 <graphic>
                                    <FontIcon fx:id="iconeOlhoSenha" iconColor="#555555" iconLiteral="fas-eye" iconSize="15" />
                                 </graphic>
                                 <cursor>
                                    <Cursor fx:constant="HAND" />
                                 </cursor>
                                 <StackPane.margin>
                                    <Insets right="4.0" />
                                 </StackPane.margin>
                              </Button>
                           </children>
                        </StackPane>
                        <HBox alignment="CENTER_LEFT">
                           <children>
                              <Hyperlink maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" text="Esqueci minha senha" textFill="#ababab" HBox.hgrow="ALWAYS" />
                           </children>
                        </HBox>
                     </children>
                  </VBox>
                  <Button mnemonicParsing="false" onAction="#OnEntrarButtonClick" style="-fx-background-color: #1C1C1C;" text="Entrar" textFill="#f0f0eb">
                     <font>
                        <Font name="Segoe UI Black" size="12.0" />
                     </font>
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="40.0" left="40.0" right="40.0" top="40.0" />
         </padding>
         <HBox.margin>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </HBox.margin>
      </VBox>
   </children>
</HBox>

```

### ./target/classes/com/ssqm/portal/fxmls/recuperar-senha.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.text.Font?>

<VBox alignment="CENTER" prefHeight="320.0" prefWidth="420.0" spacing="16.0"
      style="-fx-background-color: #ffffff; -fx-padding: 30;"
      xmlns="http://javafx.com/javafx/21"
      xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="com.ssqm.portal.view.views.RecuperarSenhaView">

    <Label text="Recuperar Senha">
        <font>
            <Font name="System Bold" size="20.0" />
        </font>
    </Label>

    <Label text="Informe o seu e-mail institucional ou matrícula para receber as instruções de redefinição."
           textAlignment="CENTER" wrapText="true" style="-fx-text-fill: #555555;" />

    <VBox spacing="6.0" maxWidth="320.0">
        <Label text="E-mail ou Matrícula:" style="-fx-font-weight: bold;" />
        <TextField fx:id="txtIdentificador" promptText="ex: aluno@ssqm.edu.br ou 2026001" />
    </VBox>

    <Label fx:id="lblFeedback" visible="false" wrapText="true" textAlignment="CENTER" />

    <HBox alignment="CENTER" spacing="12.0">
        <VBox.margin>
            <Insets top="8.0" />
        </VBox.margin>
        <Button fx:id="btnVoltar" text="Cancelar" onAction="#onVoltarClick" prefWidth="110.0" />
        <Button fx:id="btnEnviar" text="Enviar" onAction="#onEnviarClick" prefWidth="140.0"
                style="-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold;" />
    </HBox>

</VBox>
```

### ./target/classes/com/ssqm/portal/fxmls/selecionar-perfil.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<VBox alignment="TOP_CENTER" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308"
      minHeight="-Infinity" minWidth="-Infinity" prefHeight="300.0" prefWidth="450.0" spacing="15.0"
      style="-fx-background-color: #F0F0EB;"
      xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="com.ssqm.portal.view.views.SelecionarPerfilView">
   <children>
      <Label text="Selecione o seu tipo de perfil" textFill="#181818">
         <font>
            <Font name="Roboto Medium" size="25.0" />
         </font>
         <VBox.margin>
            <Insets top="20.0" />
         </VBox.margin>
      </Label>

      <ScrollPane fitToHeight="true" minHeight="-Infinity" minWidth="-Infinity" prefHeight="140.0" prefWidth="420.0"
                  style="-fx-background-color: #F0F0EB; -fx-background: #F0F0EB;" vbarPolicy="NEVER" VBox.vgrow="ALWAYS">
         <content>
            <HBox fx:id="containerPerfis" alignment="CENTER" minWidth="-Infinity" prefHeight="120.0" prefWidth="418.0"
                  spacing="20.0" style="-fx-background-color: #F0F0EB;">
               <padding>
                  <Insets bottom="10.0" left="15.0" right="15.0" top="10.0" />
               </padding>
            </HBox>
         </content>
      </ScrollPane>

      <HBox alignment="BOTTOM_RIGHT" minHeight="-Infinity" minWidth="-Infinity" prefHeight="35.0" prefWidth="100.0" spacing="10.0">
         <children>
            <Button mnemonicParsing="false" onAction="#onCancelarButtonClick"
                    style="-fx-background-radius: 20; -fx-border-radius: 20; -fx-background-color: #F0F0EB; -fx-border-color: #979696;"
                    text="Cancelar" textFill="#1f2937">
               <font>
                  <Font name="Yu Gothic UI Regular" size="14.0" />
               </font>
               <cursor>
                  <Cursor fx:constant="HAND" />
               </cursor>
            </Button>
            <Button fx:id="btnEntrar" mnemonicParsing="false" onAction="#OnEntrarButtonClick"
                    style="-fx-background-radius: 20; -fx-border-radius: 20; -fx-background-color: #E0EBFF; -fx-border-color: #3174FF;"
                    text="Entrar" textFill="#1f2937">
               <font>
                  <Font name="Yu Gothic UI Regular" size="14.0" />
               </font>
               <cursor>
                  <Cursor fx:constant="HAND" />
               </cursor>
            </Button>
         </children>
         <VBox.margin>
            <Insets top="10.0" />
         </VBox.margin>
      </HBox>
   </children>
   <padding>
      <Insets bottom="15.0" left="15.0" right="15.0" top="15.0" />
   </padding>
</VBox>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/cadastro-discente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDiscenteView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Discentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtMatricula" prefWidth="130.0" promptText="Matrícula" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDiscentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colMatricula" prefWidth="140.0" text="Matrícula" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/cadastro-disciplina.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDisciplinaView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Disciplinas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtCodigo" prefWidth="140.0" promptText="Código (ex: MAT001)" />
                  <TextField fx:id="txtNome" promptText="Nome da Disciplina" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtCargaHoraria" prefWidth="150.0" promptText="Carga Horária (h)" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDisciplinas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigo" prefWidth="140.0" text="Código" />
            <TableColumn fx:id="colNome" prefWidth="360.0" text="Nome da Disciplina" />
            <TableColumn fx:id="colCargaHoraria" prefWidth="160.0" text="Carga Horária (h)" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/cadastro-docente.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroDocenteView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de Docentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtSiape" prefWidth="130.0" promptText="SIAPE" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDocentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="140.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/cadastro-tae.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CadastroTAEView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Cadastro de TAEs" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtSiape" prefWidth="130.0" promptText="SIAPE" />
                  <TextField fx:id="txtNome" promptText="Nome Completo" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtEmail" prefWidth="200.0" promptText="E-mail" />
                  <PasswordField fx:id="txtSenha" prefWidth="140.0" promptText="Senha" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTAEs" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="140.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="280.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="240.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/calendario-academico.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./target/classes/com/ssqm/portal/fxmls/tae/criar-turma.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.CriarTurmaView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Criar Turmas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnVoltar" mnemonicParsing="false" onAction="#onVoltarClick"
                          prefHeight="34.0"
                          style="-fx-background-color: #6c757d; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Voltar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <ComboBox fx:id="cbCodigoDisciplina" prefWidth="180.0" promptText="Cód. Disciplina" />
                  <TextField fx:id="txtCodigoTurma" prefWidth="120.0" promptText="Cód. Turma (ex: T01)" />
                  <TextField fx:id="txtSemestre" prefWidth="110.0" promptText="Semestre (2026.2)" />
                  <TextField fx:id="txtHorario" promptText="Horário (ex: SEG/QUA 08:00)" HBox.hgrow="ALWAYS" />
                  <TextField fx:id="txtVagas" prefWidth="80.0" promptText="Vagas" />
                  <Button fx:id="btnCadastrar" mnemonicParsing="false" onAction="#onCadastrarClick"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Cadastrar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <Label fx:id="lblNomeDisciplina" style="-fx-text-fill: #555555; -fx-font-style: italic;" text="Selecione o código de uma disciplina cadastrada." />
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTurmas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigoTurma" prefWidth="130.0" text="Código Turma" />
            <TableColumn fx:id="colCodigoDisciplina" prefWidth="150.0" text="Cód. Disciplina" />
            <TableColumn fx:id="colSemestre" prefWidth="120.0" text="Semestre" />
            <TableColumn fx:id="colHorario" prefWidth="180.0" text="Horário" />
            <TableColumn fx:id="colVagas" prefWidth="100.0" text="Vagas" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>

```

### ./target/classes/com/ssqm/portal/fxmls/tae/gestao-cursos.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoCursosView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Cursos — Disciplinas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDisciplina" mnemonicParsing="false" onAction="#onCadastrarDisciplinaClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Disciplina">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaDisciplina" prefHeight="36.0" promptText="Buscar por código ou nome da disciplina..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDisciplinas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigo" prefWidth="140.0" text="Código" />
            <TableColumn fx:id="colNome" prefWidth="360.0" text="Nome da Disciplina" />
            <TableColumn fx:id="colCargaHoraria" prefWidth="160.0" text="Carga Horária (h)" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/gestao-discentes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoDiscentesView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Discentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDiscente" mnemonicParsing="false" onAction="#onCadastrarDiscenteClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Discente">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <!-- Barra de Consulta por Matrícula -->
            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaMatricula" prefHeight="36.0" promptText="Digite a matrícula do discente..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDiscentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colMatricula" prefWidth="150.0" text="Matrícula" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/gestao-docentes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoDocentesView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de Docentes" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarDocente" mnemonicParsing="false" onAction="#onCadastrarDocenteClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar Docente">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaSiape" prefHeight="36.0" promptText="Digite o SIAPE / Matrícula do docente..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaDocentes" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="150.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/gestao-taes.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.GestaoTAEsView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Gestão de TAEs" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCadastrarTAE" mnemonicParsing="false" onAction="#onCadastrarTAEClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Cadastrar TAE">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaSiape" prefHeight="36.0" promptText="Digite o SIAPE / Matrícula do TAE..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTAEs" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colSiape" prefWidth="150.0" text="SIAPE" />
            <TableColumn fx:id="colNome" prefWidth="300.0" text="Nome" />
            <TableColumn fx:id="colEmail" prefWidth="250.0" text="E-mail" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/matriz-curricular.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./target/classes/com/ssqm/portal/fxmls/tae/oferta-turmas.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.view.views.tae.OfertaTurmasView">
   <top>
      <VBox spacing="15.0" BorderPane.alignment="CENTER">
         <padding>
            <Insets bottom="15.0" left="25.0" right="25.0" top="25.0" />
         </padding>
         <children>
            <HBox alignment="CENTER_LEFT" spacing="15.0">
               <children>
                  <Label maxWidth="1.7976931348623157E308" text="Oferta de Turmas" HBox.hgrow="ALWAYS">
                     <font>
                        <Font name="Tahoma Bold" size="22.0" />
                     </font>
                  </Label>
                  <Button fx:id="btnCriarTurmas" mnemonicParsing="false" onAction="#onCriarTurmasClick"
                          prefHeight="36.0"
                          style="-fx-background-color: #1e90ff; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="+ Criar Turmas">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>

            <HBox alignment="CENTER_LEFT" spacing="10.0">
               <children>
                  <TextField fx:id="txtBuscaTurma" prefHeight="36.0" promptText="Buscar por código da turma ou código da disciplina..." HBox.hgrow="ALWAYS" />
                  <Button fx:id="btnBuscar" mnemonicParsing="false" onAction="#onBuscarClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #1C1C1C; -fx-text-fill: #f0f0eb; -fx-font-weight: bold;"
                          text="Buscar">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
                  <Button fx:id="btnRemover" mnemonicParsing="false" onAction="#onRemoverClick"
                          prefHeight="36.0" prefWidth="110.0"
                          style="-fx-background-color: #d9534f; -fx-text-fill: white; -fx-font-weight: bold;"
                          text="Remover">
                     <cursor>
                        <Cursor fx:constant="HAND" />
                     </cursor>
                  </Button>
               </children>
            </HBox>
         </children>
      </VBox>
   </top>

   <center>
      <TableView fx:id="tabelaTurmas" BorderPane.alignment="CENTER">
         <columns>
            <TableColumn fx:id="colCodigoTurma" prefWidth="130.0" text="Código Turma" />
            <TableColumn fx:id="colCodigoDisciplina" prefWidth="150.0" text="Cód. Disciplina" />
            <TableColumn fx:id="colSemestre" prefWidth="120.0" text="Semestre" />
            <TableColumn fx:id="colHorario" prefWidth="180.0" text="Horário" />
            <TableColumn fx:id="colVagas" prefWidth="100.0" text="Vagas" />
         </columns>
         <BorderPane.margin>
            <Insets bottom="25.0" left="25.0" right="25.0" />
         </BorderPane.margin>
      </TableView>
   </center>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/tae/perfil-tae.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.ssqm.portal.view.views.tae.PerfilTAEView"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./target/classes/com/ssqm/portal/fxmls/tae/protocolo.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./target/classes/com/ssqm/portal/fxmls/tae/relatorios.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./target/classes/com/ssqm/portal/fxmls/tae/tae-home.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.layout.VBox?>


<VBox maxHeight="-Infinity" maxWidth="-Infinity" minHeight="-Infinity" minWidth="-Infinity" prefHeight="400.0" prefWidth="600.0" xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" />

```

### ./target/classes/com/ssqm/portal/fxmls/tae/tae-shell.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.Cursor?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.shape.Arc?>
<?import javafx.scene.text.Font?>
<?import org.kordamp.ikonli.javafx.FontIcon?>

<BorderPane fx:id="bpaneShellTAE" maxHeight="1.7976931348623157E308" maxWidth="1.7976931348623157E308" style="-fx-background-color: #F5F2EB;" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.ssqm.portal.view.views.tae.TAEShellView">
   <left>
      <VBox fx:id="vboxMenu" maxWidth="300.0" minWidth="250.0" spacing="25.0" style="-fx-background-color: #1C1C1C;" BorderPane.alignment="CENTER">
         <children>
            <HBox alignment="CENTER" spacing="10.0">
               <children>
                  <Arc fill="#1e90ff" length="270.0" radiusX="20.0" radiusY="18.0" startAngle="45.0" stroke="BLACK" strokeType="INSIDE" type="ROUND" />
                  <Label minWidth="0.0" style="-fx-text-fill: #f0f0eb;" text="Portal TAE" textFill="RED" wrapText="true">
                     <font>
                        <Font name="Tahoma Bold" size="27.0" />
                     </font>
                  </Label>
               </children>
               <VBox.margin>
                  <Insets top="15.0" />
               </VBox.margin>
            </HBox>
            <VBox alignment="TOP_LEFT" spacing="6.0" VBox.vgrow="ALWAYS">
               <children>
                  <HBox alignment="CENTER_LEFT" prefWidth="80.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="20.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-user-circle" iconSize="35" />
                        <Button fx:id="btnPerfil" alignment="CENTER_LEFT" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnPerfilButtonClick" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Usuário" textFill="#f0f0eb">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" spacing="10.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="15.0" right="15.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-search" iconSize="15" />
                        <TextField fx:id="txtBuscarMenu" minWidth="0.0" prefHeight="28.0" promptText="Buscar Item de Menu" style="-fx-border-color: #f0f0eb;" HBox.hgrow="ALWAYS" />
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-calendar-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnCalendarioAcademico" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnCalendarioAcademicoButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Calendário Acadêmico" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-graduation-cap" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoCursos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoCursosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de Cursos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-user-graduate" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoDiscentes" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoDiscentesButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: transparent;" text="Gestão de Discentes" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-chalkboard-teacher" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoDocentes" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoDocentesButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de Docentes" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-address-card" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnGestaoTAEs" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnGestaoTAEsButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Gestão de TAEs" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-layer-group" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnOfertaTurmas" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnOfertaTurmasButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Oferta de Turmas" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="far-clipboard" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnProtocolos" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnProtocolosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Protocolos" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-chart-bar" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnRelatorios" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnRelatoriosButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Relatórios" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
                  <HBox alignment="CENTER_LEFT" minWidth="0.0" spacing="12.0" VBox.vgrow="ALWAYS">
                     <padding>
                        <Insets left="25.0" />
                     </padding>
                     <children>
                        <FontIcon iconColor="#f0f0eb" iconLiteral="fas-sign-out-alt" iconSize="20" wrappingWidth="25.0" />
                        <Button fx:id="btnSair" alignment="CENTER_LEFT" maxWidth="1.7976931348623157E308" minWidth="-Infinity" mnemonicParsing="false" onAction="#OnSairButtonClick" prefHeight="40.0" style="-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 16; -fx-font-weight: bold;" text="Sair" textFill="#f0f0eb" HBox.hgrow="ALWAYS">
                           <cursor>
                              <Cursor fx:constant="HAND" />
                           </cursor>
                        </Button>
                     </children>
                  </HBox>
               </children>
            </VBox>
         </children>
         <padding>
            <Insets bottom="10.0" left="10.0" right="10.0" top="10.0" />
         </padding>
      </VBox>
   </left>
</BorderPane>
```

### ./target/classes/com/ssqm/portal/fxmls/troca_senha_obrigatoria.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import java.lang.*?>
<?import java.util.*?>
<?import javafx.scene.*?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<AnchorPane xmlns="http://javafx.com/javafx"
            xmlns:fx="http://javafx.com/fxml"
            fx:controller="CONTROLLER_NAME"
            prefHeight="400.0" prefWidth="600.0">

</AnchorPane>

```

### ./target/classes/com/ssqm/portal/fxmls/visualizador-doc.fxml
```fxml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.web.WebView?>

<BorderPane prefHeight="600.0" prefWidth="800.0"
            xmlns="http://javafx.com/javafx/21"
            xmlns:fx="http://javafx.com/fxml/1"
            fx:controller="com.ssqm.portal.gui.views.comum.VisualizadorDocView">

    <!-- Barra Superior -->
    <top>
        <HBox alignment="CENTER_LEFT" spacing="15.0" style="-fx-padding: 12; -fx-background-color: #f4f4f4;">
            <Label fx:id="lblTituloDoc" text="Documento" style="-fx-font-weight: bold; -fx-font-size: 16px;" />
            <Pane HBox.hgrow="ALWAYS" />
            <Button fx:id="btnBaixar" text="Baixar" onAction="#onBaixarClick" />
            <Button fx:id="btnFechar" text="Fechar" onAction="#onFecharClick" />
        </HBox>
    </top>

    <!-- Área de Visualização -->
    <center>
        <StackPane fx:id="containerVisualizacao">
            <WebView fx:id="webViewDocumento" />
        </StackPane>
    </center>

</BorderPane>

```

