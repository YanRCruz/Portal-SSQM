
## Arquivo: src\main\java\com\ssqm\portal\controller\session\EstadoSessao.java
```java
package com.ssqm.portal.controller.session;

public enum EstadoSessao {
    DESLOGADO, AGUARDANDO_SELECAO_PERFIL, ATIVA
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\session\SessaoUsuario.java
```java
package com.ssqm.portal.controller.session;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

import java.util.List;
import java.util.Optional;

public class SessaoUsuario {
    private volatile SnapshotSessao snapshotSessao = SnapshotSessao.deslogado();

    public synchronized void iniciarSessaoAutenticada(CPF usuarioCpf, String nomeUsuario, List<ContextoAcessoDTO> contextos) {
        if (usuarioCpf == null) {
            throw new IllegalArgumentException("O CPF deve ser válido.");
        }

        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário deve ser válido.");
        }

        if (contextos == null) throw new IllegalArgumentException("A lista de contextos deve ser válida.");
        if (contextos.isEmpty()) throw new IllegalArgumentException("A lista de contextos deve conter ao menos um vínculo.");
        List<ContextoAcessoDTO> contextosImutaveis = List.copyOf(contextos);


        if (contextosImutaveis.size() == 1) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                    usuarioCpf, nomeUsuario.trim(),
                    contextosImutaveis, contextosImutaveis.getFirst()
            );
        } else {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                    usuarioCpf, nomeUsuario.trim(),
                    contextosImutaveis, null
            );
        }
    }

    public synchronized void selecionarContexto(ContextoAcessoDTO escolhido) {
        if (escolhido == null) {
            throw new IllegalArgumentException("O contexto disponível não pode ser null.");
        }

        SnapshotSessao atual = this.snapshotSessao;

        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("O usuário dessa sessão está deslogado.");
        }

        if (!atual.contextosDisponiveis().contains(escolhido)) {
            throw new SecurityException("Contexto não pertence ao usuário da sessão.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                atual.usuarioCpf(), atual.nomeUsuario(),
                atual.contextosDisponiveis(),
                escolhido
        );
    }

    public synchronized void reabrirSelecaoContexto() {
        SnapshotSessao atual = this.snapshotSessao;
        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("Não há usuário ativo na sessão.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                atual.usuarioCpf(), atual.nomeUsuario(),
                atual.contextosDisponiveis(), null
        );
    }

    public synchronized void encerrar() {
        this.snapshotSessao = SnapshotSessao.deslogado();
    }

    public SnapshotSessao getSnapshotSessao() {
        return this.snapshotSessao;
    }

    public EstadoSessao getEstadoSessao() {
        return this.snapshotSessao.estado();
    }

    public Optional<ContextoAcessoDTO> getContextoAtivo() {
        return Optional.ofNullable(this.snapshotSessao.contextoAtivo());
    }

    public boolean isAtiva() {
        return this.snapshotSessao.estado() == EstadoSessao.ATIVA;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\session\SnapshotSessao.java
```java
package com.ssqm.portal.controller.session;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

import java.util.List;

public record SnapshotSessao(
        EstadoSessao estado, CPF usuarioCpf,
        String nomeUsuario,
        List<ContextoAcessoDTO> contextosDisponiveis,
        ContextoAcessoDTO contextoAtivo) {

    public SnapshotSessao {
        if (estado == null) {
            throw new IllegalArgumentException("O estado da sessão é obrigatório.");
        }

        contextosDisponiveis = (contextosDisponiveis == null) ? List.of() : List.copyOf(contextosDisponiveis);
    }

    public static SnapshotSessao deslogado() {
        return new SnapshotSessao(EstadoSessao.DESLOGADO, null, null, null, null);
    }
}

```
