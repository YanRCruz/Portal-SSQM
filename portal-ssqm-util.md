
## Arquivo: src\main\java\com\ssqm\portal\util\CsvUtils.java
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

## Arquivo: src\main\java\com\ssqm\portal\util\PathUtils.java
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

## Arquivo: src\main\java\com\ssqm\portal\util\SecurityUtil.java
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

## Arquivo: src\main\java\com\ssqm\portal\util\TimeUtils.java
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

    public static LocalDateTime agora() {
        return LocalDateTime.now(CLOCK);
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

## Arquivo: src\main\java\com\ssqm\portal\util\ValidadorSenhaUtil.java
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
