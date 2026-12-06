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
