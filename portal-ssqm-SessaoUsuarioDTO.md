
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
