
## Arquivo: src\main\java\com\ssqm\portal\util\CsvUtils.java
```java
package com.ssqm.portal.util;

import java.util.ArrayList;
import java.util.List;

public final class CsvUtils {

    private CsvUtils() {
    }

    public static String montarLinha(String[] colunas) {
        if (colunas == null || colunas.length == 0) {
            return "";
        }

        StringBuilder linha = new StringBuilder();

        for (int i = 0; i < colunas.length; i++) {
            if (i > 0) {
                linha.append(';');
            }

            String valor = colunas[i] == null ? "" : colunas[i];
            boolean precisaDeAspas = valor.contains(";") || valor.contains("\"") || valor.contains("\n") || valor.contains("\r");

            if (precisaDeAspas) {
                linha.append('"');
                for (int j = 0; j < valor.length(); j++) {
                    char caractere = valor.charAt(j);
                    if (caractere == '"') {
                        linha.append("\"\"");
                    } else {
                        linha.append(caractere);
                    }
                }
                linha.append('"');
            } else {
                linha.append(valor);
            }
        }

        return linha.toString();
    }

    public static String[] separarLinha(String linha) {
        if (linha == null) {
            return new String[0];
        }

        List<String> colunas = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean dentroDeAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);

            if (caractere == '"') {
                if (dentroDeAspas && i + 1 < linha.length() && linha.charAt(i + 1) == '"') {
                    campo.append('"');
                    i++;
                } else {
                    dentroDeAspas = !dentroDeAspas;
                }
            } else if (caractere == ';' && !dentroDeAspas) {
                colunas.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        colunas.add(campo.toString());
        return colunas.toArray(new String[0]);
    }

    public static String juntarCamposInternos(String[] campos) {
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                resultado.append('|');
            }

            String valor = campos[i] == null ? "" : campos[i];
            for (int j = 0; j < valor.length(); j++) {
                char caractere = valor.charAt(j);
                if (caractere == '\\' || caractere == '|') {
                    resultado.append('\\');
                }
                resultado.append(caractere);
            }
        }

        return resultado.toString();
    }

    public static String[] separarCamposInternos(String texto) {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escape = false;

        if (texto == null || texto.isEmpty()) {
            return new String[0];
        }

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (escape) {
                campo.append(caractere);
                escape = false;
            } else if (caractere == '\\') {
                escape = true;
            } else if (caractere == '|') {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caractere);
            }
        }

        if (escape) {
            campo.append('\\');
        }
        campos.add(campo.toString());
        return campos.toArray(new String[0]);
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

    private PathUtils() {
    }

    public static Path getPastaDados() {
        Path pastaLocal = Paths.get(System.getProperty("user.dir"), PASTA_DADOS).toAbsolutePath().normalize();
        if (prepararPasta(pastaLocal)) {
            return pastaLocal;
        }

        Path pastaAlternativa = obterPastaDoUsuario();
        if (prepararPasta(pastaAlternativa)) {
            return pastaAlternativa;
        }

        throw new IllegalStateException("Não foi possível criar uma pasta de dados que se possa gravar para o Portal CELINA.");
    }

    public static Path getCaminhoArquivo(String nomeArquivo) {
        if (nomeArquivo == null || nomeArquivo.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do arquivo não pode ser vazio.");
        }

        Path caminhoArquivo = getPastaDados().resolve(nomeArquivo.trim()).normalize(); // há formas de não juntar o diretório da pasta com o do arquivo.
        if (caminhoArquivo.startsWith(getPastaDados())) {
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
        Path diretorioPai = destinoNormalizado.getParent();

        if (diretorioPai == null) { // Verifica se é a raiz do disco
            throw new IllegalArgumentException("O arquivo deve possuir um diretório pai");
        }

        Path arqTemp = null;
        try {
            Files.createDirectories(diretorioPai);

            String nomeArqTemp = destinoNormalizado.getFileName().toString();
            arqTemp = Files.createTempFile(diretorioPai, nomeArqTemp, ".temp");

            Files.write(arqTemp, linhas, StandardCharsets.UTF_8, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);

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
                    System.err.println("Arquivo " + arqTemp + " temporário não existe.");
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

        return Paths.get(home, ".ssqm", PASTA_DADOS);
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

    private static final SecureRandom GERADOR_ALEATORIO = new SecureRandom();

    private SecurityUtil() {
    }

    public static String gerarHash(String senha) {
        if (senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("A senha não pode ser nula ou vazia.");
        }

        byte[] salt = new byte[TAMANHO_SALT];
        GERADOR_ALEATORIO.nextBytes(salt);

        try {
            byte[] hash = calcularHash(senha, salt);

            String saltTexto = Base64.getEncoder().encodeToString(salt);
            String hashTexto = Base64.getEncoder().encodeToString(hash);

            return ALGORITMO + "$" + ITERACOES + "$" + saltTexto + "$" + hashTexto;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível gerar o hash da senha.", e);
        }
    }

    public static boolean verificarSenha(String senha, String hashArmazenado) {
        if (senha == null || senha.isEmpty() || hashArmazenado == null) {
            return false;
        }

        String[] partes = hashArmazenado.split("\\$", -1);
        if (partes.length != 4) {
            return false;
        }

        if (!ALGORITMO.equals(partes[0])) {
            return false;
        }

        int iteracoesArmazenadas;
        try {
            iteracoesArmazenadas = Integer.parseInt(partes[1]);
        } catch (NumberFormatException e) {
            return false;
        }

        if (iteracoesArmazenadas != ITERACOES) {
            return false;
        }

        try {
            byte[] salt = Base64.getDecoder().decode(partes[2]);
            byte[] hashOriginal = Base64.getDecoder().decode(partes[3]);

            if (salt.length != TAMANHO_SALT || hashOriginal.length != TAMANHO_HASH / 8) {
                return false;
            }

            byte[] hashInformado = calcularHash(senha, salt);
            return MessageDigest.isEqual(hashOriginal, hashInformado);
        } catch (IllegalArgumentException e) {
            return false;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível verificar a senha.", e);
        }
    }

    private static byte[] calcularHash(String senha, byte[] salt) throws GeneralSecurityException {
        char[] caracteresSenha = senha.toCharArray();
        PBEKeySpec especificacao = new PBEKeySpec(caracteresSenha, salt, ITERACOES, TAMANHO_HASH);

        try {
            SecretKeyFactory fabrica = SecretKeyFactory.getInstance(ALGORITMO);
            return fabrica.generateSecret(especificacao).getEncoded();
        } finally {
            especificacao.clearPassword();
            Arrays.fill(caracteresSenha, '\0');
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\util\TimeUtils.java
```java
package com.ssqm.portal.util;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public final class TimeUtils {

    private static final ZoneOffset FUSO_UTC_MENOS_3 = ZoneOffset.ofHours(-3);
    private static final Clock CLOCK = Clock.system(FUSO_UTC_MENOS_3);

    private TimeUtils() {
    }

    public static Clock getClock() {
        return CLOCK;
    }

    public static LocalDate hoje() {
        return LocalDate.now(CLOCK);
    }

    public static LocalDateTime agora() {
        return LocalDateTime.now(CLOCK);
    }

    public static Instant instanteAtual() {
        return CLOCK.instant();
    }
}

```
