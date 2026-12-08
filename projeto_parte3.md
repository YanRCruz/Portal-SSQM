## `./src/main/java/com/ssqm/portal/controller/controllers/discente/BoletimController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.parameters.BoletimPeriodoNav;

public class BoletimController implements ControllerRedefinivel<BoletimPeriodoNav> {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    private String discenteId;
    private String periodoLetivo;

    public BoletimController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }

    public void alertarImpossibilidadeOperacao(IllegalStateException e) {
        exibidor.exibirErro("Erro ao tentar realizar uma operação!", "Contate o suporte.", e);
    }

    @Override
    public void redefinirEstado() {
        discenteId = null;
        periodoLetivo = null;
    }

    @Override
    public Class<BoletimPeriodoNav> tipoParametro() {
        return BoletimPeriodoNav.class;
    }

    @Override
    public void aoReceberParametro(BoletimPeriodoNav parametro) {
        redefinirEstado();
        discenteId = parametro.discenteId();
        periodoLetivo = parametro.periodoLetivo();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/DiscenteHomeController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class DiscenteHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public DiscenteHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/DiscenteShellController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaDiscenteDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class DiscenteShellController extends ShellController {
    private final NavegadorSubTelas navegadorSubTelas;

    public DiscenteShellController(NavegadorTelas navegador, NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.navegadorSubTelas = navegadorSubTelas;
    }
    public void acessarBoletim() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.BOLETIM);
    }

    public void irParaHome() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.DISCENTE_HOME);
    }

    public void telaInicial() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.DISCENTE_HOME);
    }
    
    public void acessarHistorico(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HISTORICO);
    }
    public void acessarHorarios(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HORARIOS);
    }
    public void acessarMatricula(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.MATRICULA);
    }
    public void acessarPerfil(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.PERFIL_DISCENTE);
    }

    public void acessarProtocolos(){
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.PROTOCOLO_DISCENTE);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/HistoricoController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class HistoricoController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public HistoricoController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/HorariosController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class HorariosController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public HorariosController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/MatriculaController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class MatriculaController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public MatriculaController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/NovoProtocoloController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.TipoProtocoloNav;
import com.ssqm.portal.model.enums.TipoSolicitacaoProtocolo;

public class NovoProtocoloController implements ControllerRedefinivel<TipoProtocoloNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private TipoSolicitacaoProtocolo tipoSolicitacao;
    private String turmaId;

    public NovoProtocoloController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        tipoSolicitacao = null;
        turmaId = null;
    }

    @Override
    public Class<TipoProtocoloNav> tipoParametro() {
        return TipoProtocoloNav.class;
    }

    @Override
    public void aoReceberParametro(TipoProtocoloNav parametro) {
        redefinirEstado();
        tipoSolicitacao = parametro.tipoSolicitacao();
        turmaId = parametro.turmaId();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/PerfilDiscenteController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class PerfilDiscenteController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public PerfilDiscenteController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/discente/ProtocoloDiscenteController.java`
```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class ProtocoloDiscenteController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public ProtocoloDiscenteController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void criarNovoProtocolo() {
        navegadorJanelas.abrirJanela(JanelaDestino.NOVO_PROTOCOLO, true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/AvisoController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class AvisoController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public AvisoController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/ConteudoController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class ConteudoController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public ConteudoController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/DetalheTurmaController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.parameters.DetalheTurmaNav;

public class DetalheTurmaController implements ControllerParametrizado<DetalheTurmaNav> {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId;

    public DetalheTurmaController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public Class<DetalheTurmaNav> tipoParametro() {
        return DetalheTurmaNav.class;
    }

    @Override
    public void aoReceberParametro(DetalheTurmaNav parametro) {
        turmaId = parametro.turmaId();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/DocenteHomeController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class DocenteHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public DocenteHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/DocenteShellController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaDocenteDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class DocenteShellController extends ShellController {
    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;

    public DocenteShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador,
            NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
    }

    public void telaInicial() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.DOCENTE_HOME);
    }

    public void irParaHome() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.DOCENTE_HOME);
    }

    // public void irParaAvisos(){
    // subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.AVISOS);
    // }
    public void irParaConteudo() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.CONTEUDO);
    }

    public void abrirLancamentoNotas() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_NOTAS, true);
    }

    public void irParaTurmas() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.TURMAS);
    }

    public void abrirLancamentoFreq() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_FREQUENCIA, true);
    }
    public void irParaAvisos(){
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.AVISOS);
    }
    public void irParaPerfilDocente(){
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.PERFIL_DOCENTE);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/LancamentoFrequenciaController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.LancamentoFrequenciaNav;

public class LancamentoFrequenciaController implements ControllerParametrizado<LancamentoFrequenciaNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId, codigoTurma;

    public LancamentoFrequenciaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public Class<LancamentoFrequenciaNav> tipoParametro() {
        return LancamentoFrequenciaNav.class;
    }

    @Override
    public void aoReceberParametro(LancamentoFrequenciaNav parametro) {
        turmaId = parametro.turmaId();
        codigoTurma = parametro.codigoTurma();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/LancamentoNotasController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.LancamentoNotasNav;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasController implements ControllerParametrizado<LancamentoNotasNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String turmaId, codigoTurma;

    public LancamentoNotasController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public List<Object[]> getRelacaoNotas() {
        return Arrays.asList(
                new Object[]{"V", 4.6, 1.23, 9.7},
                new Object[]{"W", 4.7, 5.8, 6.9},
                new Object[]{"X", 10.0, 9.54, 10.0},
                new Object[]{"Y", 4.0, 100.0, -3.0},
                new Object[]{"Z", 0.77, 9.23, -10.0}
        );
    }

    public void avisarErroPapel() {
        exibidor.exibirAviso("Samantha, como que você chegou aqui?", "É só para docentes aqui, sabia decisão em cancelar!!");
        encerrar();
    }

    public void avisarDesvioFuncao() {
        exibidor.exibirAviso("Querida Samantha, isso é um desvio de função!", "Só quem pode lançar notas são docentes, e você não é uma...");
        encerrar();
    }

    public void avisarDocenteAusenciaPreenchimento() {
        exibidor.exibirInfo("Caríssimo(a) docente, deseja mesmo sair sem alterar nada?", "Para isso, basta clicar no botão \"cancelar\" ao lado.");
    }

    private void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.LANCAMENTO_NOTAS);
    }

    @Override
    public Class<LancamentoNotasNav> tipoParametro() {
        return LancamentoNotasNav.class;
    }

    @Override
    public void aoReceberParametro(LancamentoNotasNav parametro) {
        turmaId = parametro.turmaId();
        codigoTurma = parametro.codigoTurma();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/PerfilDocenteController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class PerfilDocenteController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public PerfilDocenteController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/docente/TurmasController.java`
```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class TurmasController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public TurmasController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/LoginController.java`
```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class LoginController {
    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public LoginController(NavegadorTelas navegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void fazerLogin() {
        navegadorJanelas.abrirJanela(JanelaDestino.SELECIONAR_PERFIL, true);
    }

    // Autenticação vai aqui
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/RecuperarSenhaController.java`
```java
package com.ssqm.portal.controller.controllers;

import java.util.Arrays;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.session.EstadoSessao;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.enums.TipoPapel;
import com.ssqm.portal.service.AutenticacaoService;
import com.ssqm.portal.util.SecurityUtil;

public class RecuperarSenhaController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;
    private final AutenticacaoService autenticacaoService;
    private final SessaoUsuario sessaoUsuario;

    public RecuperarSenhaController(
            NavegadorTelas navegador,
            NavegadorJanelas navegadorJanelas,
            ExibidorMensagem exibidor,
            AutenticacaoService autenticacaoService,
            SessaoUsuario sessaoUsuario) {
        if (navegador == null || navegadorJanelas == null || exibidor == null
                || autenticacaoService == null || sessaoUsuario == null) {
            throw new IllegalArgumentException("Os dados necessários para a troca de senha devem ser informados.");
        }
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
        this.autenticacaoService = autenticacaoService;
        this.sessaoUsuario = sessaoUsuario;
    }

    public void redefinirSenhaObrigatoria(char[] novaSenha, char[] confirmacao) {
        if (novaSenha == null || confirmacao == null) {
            exibidor.exibirAviso("Dados incompletos", "Informe e confirme a nova senha.");
            return;
        }

        try {
            if (!Arrays.equals(novaSenha, confirmacao)) {
                exibidor.exibirAviso("Senhas diferentes", "A confirmação deve ser igual à nova senha.");
                return;
            }

            if (sessaoUsuario.getEstadoSessao() != EstadoSessao.AGUARDANDO_TROCA_SENHA) {
                exibidor.exibirAviso("Sessão inválida", "Não há troca obrigatória de senha pendente.");
                return;
            }

            autenticacaoService.redefinirSenhaObrigatoria(
                    sessaoUsuario.getSnapshotSessao().usuarioCpf(), novaSenha);

            if (sessaoUsuario.getEstadoSessao() == EstadoSessao.AGUARDANDO_SELECAO_PERFIL) {
                navegadorJanelas.abrirJanela(JanelaDestino.SELECIONAR_PERFIL, true);
            } else if (sessaoUsuario.getEstadoSessao() == EstadoSessao.ATIVA) {
                abrirPortal(sessaoUsuario.getContextoAtivo().orElse(null));
            }
        } catch (RuntimeException e) {
            exibidor.exibirAviso("Não foi possível alterar a senha", e.getMessage());
        } finally {
            SecurityUtil.limparSenha(novaSenha, confirmacao);
        }
    }

    public void cancelar() {
        autenticacaoService.encerrarSessao();
        navegador.irParaTela(TelaDestino.LOGIN);
    }

    private void abrirPortal(ContextoAcessoDTO contexto) {
        if (contexto == null) {
            exibidor.exibirErro("Sessão inválida", "Não foi possível identificar o perfil ativo.");
            return;
        }

        boolean abriu = false;
        if (contexto.tipoPapel() == TipoPapel.DISCENTE) {
            abriu = navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        } else if (contexto.tipoPapel() == TipoPapel.DOCENTE) {
            abriu = navegador.irParaTela(TelaDestino.DOCENTE_SHELL);
        } else if (contexto.tipoPapel() == TipoPapel.TAE) {
            abriu = navegador.irParaTela(TelaDestino.TAE_SHELL);
        }

        if (!abriu) {
            exibidor.exibirErro("Erro de navegação", "Não foi possível abrir o portal do perfil selecionado.");
        }
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/SelecionarPerfilController.java`
```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.view.views.SelecionarPerfilView.TipoPerfil;

import java.util.List;

public class SelecionarPerfilController {
    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private List<TipoPerfil> perfisDisponiveis = List.of(
            TipoPerfil.DISCENTE,
            TipoPerfil.DOCENTE,
            TipoPerfil.TAE
    );

    public SelecionarPerfilController(NavegadorTelas navegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public List<TipoPerfil> getPerfisDisponiveis() {
        return perfisDisponiveis;
    }

    public void setPerfisDisponiveis(List<TipoPerfil> perfisDisponiveis) {
        this.perfisDisponiveis = perfisDisponiveis;
    }

    public void entrarDiscente() {
        navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        encerrar();
    }

    public void entrarDocente() {
        navegador.irParaTela(TelaDestino.DOCENTE_SHELL);
        encerrar();
    }
    public void entrarTAE(){
        navegador.irParaTela(TelaDestino.TAE_SHELL);
        encerrar();
    }

    public void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Caro usuario, atenção!", "Antes de clicar em entrar, você deve escolher um perfil!");
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/ShellController.java`
```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public abstract class ShellController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public ShellController(NavegadorTelas navegadorTelas, ExibidorMensagem exibidor) {
        this.navegador = navegadorTelas;
        this.exibidor = exibidor;
    }

    public NavegadorTelas getNavegador() {
        return navegador;
    }

    public ExibidorMensagem getExibidor() {
        return exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo sair do portal?",
                "Clique em \"ok\" para confirmar.")) {
            // sessaoUsuario.encerrar aqui
            navegador.reiniciarHistoricoTelas(TelaDestino.LOGIN);
        }
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CadastroDiscenteController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDiscenteNav;

public class CadastroDiscenteController implements ControllerRedefinivel<EditarDiscenteNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String discenteId;
    private boolean somenteLeitura;

    public CadastroDiscenteController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        discenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDiscenteNav> tipoParametro() {
        return EditarDiscenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDiscenteNav parametro) {
        redefinirEstado();
        this.discenteId = parametro.discenteId();
        this.somenteLeitura = parametro.somenteLeitura();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CadastroDisciplinaController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDisciplinaNav;

public class CadastroDisciplinaController implements ControllerRedefinivel<EditarDisciplinaNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String disciplinaId;

    public CadastroDisciplinaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        disciplinaId = null;
    }

    @Override
    public Class<EditarDisciplinaNav> tipoParametro() {
        return EditarDisciplinaNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDisciplinaNav parametro) {
        redefinirEstado();
        disciplinaId = parametro.disciplinaId();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CadastroDocenteController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarDocenteNav;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;

public class CadastroDocenteController implements ControllerRedefinivel<EditarDocenteNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String docenteId;
    private boolean somenteLeitura;

    public CadastroDocenteController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        docenteId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarDocenteNav> tipoParametro() {
        return EditarDocenteNav.class;
    }

    @Override
    public void aoReceberParametro(EditarDocenteNav parametro) {
        redefinirEstado();
        docenteId = parametro.docenteId();
        somenteLeitura = parametro.somenteLeitura();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CadastroTAEController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.EditarTAENav;

public class CadastroTAEController implements ControllerRedefinivel<EditarTAENav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String TAEId;
    private boolean somenteLeitura;

    public CadastroTAEController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        TAEId = null;
        somenteLeitura = false;
    }

    @Override
    public Class<EditarTAENav> tipoParametro() {
        return EditarTAENav.class;
    }

    @Override
    public void aoReceberParametro(EditarTAENav parametro) {
        redefinirEstado();
        TAEId = parametro.TAEId();
        somenteLeitura = parametro.somenteLeitura();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CalendarioAcademicoController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class CalendarioAcademicoController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public CalendarioAcademicoController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/CriarTurmaController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;

public class CriarTurmaController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public CriarTurmaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void avisarAusenciaPreenchimento() {
        exibidor.exibirAviso("Preencha o campo primeiro!", "Isso é necessário para sabermos quem desmatricular...");
    }

    public boolean validarDesmatricula(String texto) {
        if (texto.trim().equalsIgnoreCase("Abano") || texto.trim().equalsIgnoreCase("Aleque")) {
            return true;
        }

        return false;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/GestaoCursosController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoCursosController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public GestaoCursosController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/GestaoDiscentesController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoDiscentesController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public GestaoDiscentesController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/GestaoDocentesController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoDocentesController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public GestaoDocentesController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/GestaoTAEsController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoTAEsController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public GestaoTAEsController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/MatrizCurricularController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ControllerRedefinivel;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.parameters.MatrizCurricularNav;

public class MatrizCurricularController implements ControllerRedefinivel<MatrizCurricularNav> {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    private String cursoId, matrizId;

    public MatrizCurricularController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    @Override
    public void redefinirEstado() {
        cursoId = null;
        matrizId = null;
    }

    @Override
    public Class<MatrizCurricularNav> tipoParametro() {
        return MatrizCurricularNav.class;
    }

    @Override
    public void aoReceberParametro(MatrizCurricularNav parametro) {
        redefinirEstado();
        cursoId = parametro.cursoId();
        matrizId = parametro.matrizId();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/OfertaTurmasController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class OfertaTurmasController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public OfertaTurmasController(NavegadorSubTelas navegadorSubTelas, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/PerfilTAEController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class PerfilTAEController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public PerfilTAEController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/ProtocoloController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class ProtocoloController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public ProtocoloController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/RelatoriosController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class RelatoriosController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public RelatoriosController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/TAEHomeController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class TAEHomeController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public TAEHomeController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/tae/TAEShellController.java`
```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaTAEDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TAEShellController extends ShellController {
    private final NavegadorSubTelas navegadorSubTelas;

    public TAEShellController(NavegadorTelas navegador, NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        super(navegador, exibidor);
        this.navegadorSubTelas = navegadorSubTelas;
    }

    public void telaInicial() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PERFIL_TAE);
    }

    public void acessarPerfil() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PERFIL_TAE);
    }

    public void acessarCalendarioAcademico() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.CALENDARIO_ACADEMICO);
    }

    public void acessarGestaoCursos() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_CURSOS);
    }

    public void acessarGestaoDiscentes() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_DISCENTES);
    }

    public void acessarGestaoDocentes() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_DOCENTES);
    }

    public void acessarGestaoTAEs() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.GESTAO_TAES);
    }

    public void acessarOfertaTurmas() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.OFERTA_TURMAS);
    }

    public void acessarProtocolos() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.PROTOCOLO);
    }

    public void acessarRelatorios() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaTAEDestino.RELATORIOS);
    }
}
```

## `./src/main/java/com/ssqm/portal/controller/controllers/TrocaSenhaObrigatoriaController.java`
```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TrocaSenhaObrigatoriaController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public TrocaSenhaObrigatoriaController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/controllers/VisualizadorDocController.java`
```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.navigation.parameters.VisualizarDocNav;
import com.ssqm.portal.model.enums.TipoDoc;

public class VisualizadorDocController implements ControllerParametrizado<VisualizarDocNav> {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    private TipoDoc tipoDoc;
    private String referenciaId;

    public VisualizadorDocController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }

    @Override
    public Class<VisualizarDocNav> tipoParametro() {
        return VisualizarDocNav.class;
    }

    @Override
    public void aoReceberParametro(VisualizarDocNav parametro) {
        tipoDoc = parametro.tipoDoc();
        referenciaId = parametro.referenciaId();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/ComplexidadeJanela.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum ComplexidadeJanela {
    SIMPLES, INTERMEDIARIO, COMPLEXO
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/IoInterface.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public interface IoInterface {
    String name();
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/JanelaDestino.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum JanelaDestino implements IoInterface {
    SELECIONAR_PERFIL(ComplexidadeJanela.SIMPLES),
    CADASTRO_DISCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_DOCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_TAE(ComplexidadeJanela.INTERMEDIARIO),
    CADASTRO_DISCIPLINA(ComplexidadeJanela.INTERMEDIARIO),
    NOVO_PROTOCOLO(ComplexidadeJanela.INTERMEDIARIO),
    LANCAMENTO_NOTAS(ComplexidadeJanela.COMPLEXO),
    LANCAMENTO_FREQUENCIA(ComplexidadeJanela.COMPLEXO),
    MATRIZ_CURRICULAR(ComplexidadeJanela.COMPLEXO),
    CRIAR_TURMA(ComplexidadeJanela.INTERMEDIARIO);

    private final ComplexidadeJanela dimensao;

    private JanelaDestino(ComplexidadeJanela dimensao) {
        this.dimensao = dimensao;
    }

    public ComplexidadeJanela getComplexidade() {
        return dimensao;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/SubTelaDiscenteDestino.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaDiscenteDestino implements SubTela {
    DISCENTE_HOME, PERFIL_DISCENTE, BOLETIM, HORARIOS, HISTORICO, MATRICULA, PROTOCOLO_DISCENTE;
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/SubTelaDocenteDestino.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaDocenteDestino implements SubTela {
    DOCENTE_HOME, PERFIL_DOCENTE, TURMAS, CONTEUDO, AVISOS, DETALHE_TURMA
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/SubTela.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;


public interface SubTela extends IoInterface {
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/SubTelaTAEDestino.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaTAEDestino implements SubTela {
    TAE_HOME, PERFIL_TAE, GESTAO_DISCENTES, GESTAO_DOCENTES, GESTAO_TAES, GESTAO_CURSOS,
    OFERTA_TURMAS, PROTOCOLO, CALENDARIO_ACADEMICO, RELATORIOS
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/iointerfaces/TelaDestino.java`
```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum TelaDestino implements IoInterface {
    LOGIN, TROCA_SENHA_OBRIGATORIA, RECUPERAR_SENHA, VISUALIZADOR_DOC, DISCENTE_SHELL, DOCENTE_SHELL, TAE_SHELL
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/ControllerParametrizado.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ControllerParametrizado<P extends ParametroNavegacao> {
    Class<P> tipoParametro();

    void aoReceberParametro(P parametro);

    default void receberParametro(ParametroNavegacao parametro) {
        if (!tipoParametro().isInstance(parametro)) {
            String recebido = (parametro == null) ? "null" : parametro.getClass().getSimpleName();
            throw new IllegalArgumentException("Parâmetro do controller " + getClass().getSimpleName() + " inválido! Foi obtido: " + recebido);
        }

        aoReceberParametro(tipoParametro().cast(parametro));
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/ControllerRedefinivel.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ControllerRedefinivel<P extends ParametroNavegacao> extends ControllerParametrizado<P> {
    void redefinirEstado();
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/ExibidorMensagem.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ExibidorMensagem {
    void exibirInfo(String cabecalho, String conteudo);
    void exibirAviso(String cabecalho, String conteudo);
    void exibirErro(String cabecalho, String conteudo);
    void exibirErro(String cabecalho, String conteudo, Throwable excecaoDisparada);
    boolean exibirConfirmacao(String cabecalho, String conteudo);
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/NavegadorJanelas.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;

public interface NavegadorJanelas {
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai);
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro);
    void fecharJanela(JanelaDestino janela);
    void reiniciarHistoricoJanelas();
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/NavegadorSubTelas.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;

public interface NavegadorSubTelas {
    boolean mudarSubTelaCentral(SubTela destino);
    boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro);
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/NavegadorTelas.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;

public interface NavegadorTelas {
    boolean irParaTela(TelaDestino destino);
    boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro);

    boolean voltarTelaAnterior();
    boolean temTelaAnterior();

    void reiniciarHistoricoTelas(TelaDestino destino);
    void reiniciarHistoricoTelas(TelaDestino destino, ParametroNavegacao parametro);
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/navigators/ParametroNavegacao.java`
```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ParametroNavegacao {}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/BoletimPeriodoNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record BoletimPeriodoNav(String discenteId, String periodoLetivo) implements ParametroNavegacao {
    public BoletimPeriodoNav {
        ValidadorParametro.validarString(discenteId, "discente", true);
        ValidadorParametro.validarString(periodoLetivo, "Periodo letivo", false);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/DetalheTurmaNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record DetalheTurmaNav(String turmaId) implements ParametroNavegacao {
    public DetalheTurmaNav {
        ValidadorParametro.validarString(turmaId, "turma", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/EditarDiscenteNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDiscenteNav(String discenteId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarDiscenteNav {
        ValidadorParametro.validarString(discenteId, "discente", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/EditarDisciplinaNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDisciplinaNav(String disciplinaId) implements ParametroNavegacao {
    public EditarDisciplinaNav {
        ValidadorParametro.validarString(disciplinaId, "disciplina", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/EditarDocenteNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDocenteNav(String docenteId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarDocenteNav {
        ValidadorParametro.validarString(docenteId, "docente", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/EditarTAENav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarTAENav(String TAEId, boolean somenteLeitura) implements ParametroNavegacao {
    public EditarTAENav {
        ValidadorParametro.validarString(TAEId, "técnico", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/LancamentoFrequenciaNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record LancamentoFrequenciaNav(String turmaId, String codigoTurma) implements ParametroNavegacao {
    public LancamentoFrequenciaNav {
        ValidadorParametro.validarString(turmaId, "turma", true);
        ValidadorParametro.validarString(codigoTurma, "código da turma", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/LancamentoNotasNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record LancamentoNotasNav(String turmaId, String codigoTurma) implements ParametroNavegacao {
    public LancamentoNotasNav {
        ValidadorParametro.validarString(turmaId, "turma", true);
        ValidadorParametro.validarString(codigoTurma, "código da turma", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/MatrizCurricularNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record MatrizCurricularNav(String cursoId, String matrizId) implements ParametroNavegacao {
    public MatrizCurricularNav {
        ValidadorParametro.validarString(cursoId, "curso", true);
    }

    public boolean isNovaMatriz() { // Aceita id null de matriz para criar uma nova
        return matrizId == null || matrizId.isBlank();
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/TipoProtocoloNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.model.enums.TipoSolicitacaoProtocolo;

public record TipoProtocoloNav(TipoSolicitacaoProtocolo tipoSolicitacao, String turmaId) implements ParametroNavegacao {
    public TipoProtocoloNav {
        if (tipoSolicitacao == null) {
            throw new IllegalArgumentException("Tipo de solicitação não pode ser null");
        }
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/ValidadorParametro.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

public class ValidadorParametro {
    public static void validarString(String id, String nome, boolean isId) throws IllegalArgumentException {
        if (id == null || id.isBlank()) {
            String problema = (id == null) ? "null" : "vazia";
            if (isId) {
                throw new IllegalArgumentException("O id de " + nome + " não deve ser " + problema);
            } else {
                throw new IllegalArgumentException(nome + " não deve ser " + problema);
            }
        }
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/navigation/parameters/VisualizarDocNav.java`
```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.model.enums.TipoDoc;

public record VisualizarDocNav(TipoDoc tipoDoc, String referenciaId) implements ParametroNavegacao {
    public VisualizarDocNav {
        if (tipoDoc == null) {
            throw new IllegalArgumentException("Tipo de documento não pode ser null");
        }
        ValidadorParametro.validarString(referenciaId, "referencia do documento", true);
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/session/EstadoSessao.java`
```java
package com.ssqm.portal.controller.session;

public enum EstadoSessao {
    DESLOGADO, AGUARDANDO_TROCA_SENHA, AGUARDANDO_SELECAO_PERFIL, ATIVA
}

```

## `./src/main/java/com/ssqm/portal/controller/session/SessaoUsuario.java`
```java
package com.ssqm.portal.controller.session;

import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

public class SessaoUsuario {
    private SnapshotSessao snapshotSessao = SnapshotSessao.deslogado();

    public void iniciarSessaoAutenticada(CPF usuarioCpf, String nomeUsuario, List<ContextoAcessoDTO> contextos) {
        iniciarSessaoAutenticada(usuarioCpf, nomeUsuario, false, contextos);
    }

    public void iniciarSessaoAutenticada(CPF usuarioCpf, String nomeUsuario, boolean trocaSenhaPendente, List<ContextoAcessoDTO> contextos) {
        List<ContextoAcessoDTO> contextosImutaveis = (contextos == null) ? List.of() : List.copyOf(contextos);
        String nomeLimpo = (nomeUsuario == null) ? null : nomeUsuario.trim();

        if (trocaSenhaPendente) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_TROCA_SENHA,
                    usuarioCpf, nomeLimpo,
                    true, contextosImutaveis,
                    null);
        } else if (contextosImutaveis.size() == 1) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                    usuarioCpf, nomeLimpo,
                    false, contextosImutaveis,
                    contextosImutaveis.get(0)
            );
        } else {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                    usuarioCpf, nomeLimpo,
                    false, contextosImutaveis,
                    null
            );
        }
    }

    public void concluirTrocaSenhaObrigatoria() {
        SnapshotSessao atual = this.snapshotSessao;
        if (atual.estado() != EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("Sessao não está no modo de troca de senha");
        }

        List<ContextoAcessoDTO> contextos = atual.contextosDisponiveis();
        if (contextos.size() == 1) {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                    atual.usuarioCpf(), atual.nomeUsuario(),
                    false, contextos,
                    contextos.get(0)
            );
        } else {
            this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                    atual.usuarioCpf(), atual.nomeUsuario(),
                    false, contextos,
                    null);
        }
    }

    public void selecionarContexto(ContextoAcessoDTO escolhido) {
        SnapshotSessao atual = this.snapshotSessao;

        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("O usuário dessa sessão está deslogado.");
        }

        if (atual.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("O usuário não pode selecionar contextos enquanto troca a senha.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.ATIVA,
                atual.usuarioCpf(), atual.nomeUsuario(),
                false, atual.contextosDisponiveis(),
                escolhido
        );
    }

    public void reabrirSelecaoContexto() {
        SnapshotSessao atual = this.snapshotSessao;

        if (atual.estado() == EstadoSessao.DESLOGADO) {
            throw new IllegalStateException("Não há usuário ativo na sessão.");
        }

        if (atual.estado() == EstadoSessao.AGUARDANDO_TROCA_SENHA) {
            throw new IllegalStateException("O usuário não pode selecionar contextos enquanto troca a senha.");
        }

        this.snapshotSessao = new SnapshotSessao(EstadoSessao.AGUARDANDO_SELECAO_PERFIL,
                atual.usuarioCpf(), atual.nomeUsuario(),
                false, atual.contextosDisponiveis(),
                null
        );
    }

    public void encerrar() {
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

    public boolean isTrocaSenhaPendente() {
        return this.snapshotSessao.trocaSenhaPendente();
    }

    public boolean isAtiva() {
        return this.snapshotSessao.estado() == EstadoSessao.ATIVA;
    }
}

```

## `./src/main/java/com/ssqm/portal/controller/session/SnapshotSessao.java`
```java
package com.ssqm.portal.controller.session;

import java.util.List;

import com.ssqm.portal.model.dto.ContextoAcessoDTO;
import com.ssqm.portal.model.valueobjects.CPF;

public record SnapshotSessao(
        EstadoSessao estado, CPF usuarioCpf,
        String nomeUsuario, boolean trocaSenhaPendente,
        List<ContextoAcessoDTO> contextosDisponiveis,
        ContextoAcessoDTO contextoAtivo) {

    public SnapshotSessao {
        if (estado == null) {
            throw new IllegalArgumentException("O estado da sessão é obrigatório.");
        }

        contextosDisponiveis = (contextosDisponiveis == null) ? List.of() : List.copyOf(contextosDisponiveis);

        switch (estado()) {
            case DESLOGADO:
                if (trocaSenhaPendente || usuarioCpf != null || (nomeUsuario != null && !nomeUsuario.isBlank()) || contextoAtivo != null || !contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("Sessão deslogada não pode conter pendências, usuários nem contextos.");
                }
                break;

            case AGUARDANDO_TROCA_SENHA:
                if (!trocaSenhaPendente) {
                    throw new IllegalArgumentException("O estado AGUARDANDO_TROCA_SENHA exige troca de senha.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário autenticado é obrigatório para mudar a senha.");
                }

                if (contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("É necessário ao menos um vínculo para a troca de senha.");
                }

                if (contextoAtivo != null) {
                    throw new IllegalArgumentException("Não pode haver contexto ativo durante a troca de senha.");
                }
                break;

            case AGUARDANDO_SELECAO_PERFIL:
                if (trocaSenhaPendente) {
                    throw new IllegalArgumentException("O estado AGUARDANDO_SELECAO_PERFIL exige que não haja troca de senha pendente.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário autenticado é obrigatório para escolher o perfil.");
                }

                if (contextosDisponiveis.isEmpty()) {
                    throw new IllegalArgumentException("É necessário ao menos um vínculo para a seleção.");
                }

                if (contextoAtivo != null) {
                    throw new IllegalArgumentException("Não pode haver contexto ativo antes da seleção.");
                }
                break;
            case ATIVA:
                if (trocaSenhaPendente) {
                    throw new IllegalArgumentException("Não pode haver sessão ativa com pendência de senha.");
                }

                if (usuarioCpf == null || nomeUsuario == null || nomeUsuario.isBlank()) {
                    throw new IllegalArgumentException("Usuário é obrigatório na sessão ATIVA.");
                }

                if (contextoAtivo == null) {
                    throw new IllegalArgumentException("O contexto ativo não pode ser null.");
                }

                if (!contextosDisponiveis.contains(contextoAtivo)) {
                    throw new SecurityException("O contexto ativo deve constar nos contextos disponíveis.");
                }
                break;
            default:
                throw new IllegalArgumentException("Estado de sessão inválido.");
        }
    }

    public static SnapshotSessao deslogado() {
        return new SnapshotSessao(EstadoSessao.DESLOGADO, null, null, false, null, null);
    }
}

```

## `./src/main/java/com/ssqm/portal/dao/DAOs.java`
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

## `./src/main/java/com/ssqm/portal/dao/GerenciadorDados.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/ArquivoCsv.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/AproveitamentoEstudosDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/CampusDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/CursoDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/DepartamentoDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/DiarioAvaliacoesDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/DisciplinaDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/GenericDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/MandatoGestaoDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/MatriculaDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/MatrizCurricularDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/PapelInstitucionalDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/PresencaDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/RegraEquivalenciaDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/RegrasInstitucionaisDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/SetorDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/TurmaDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/file/UsuarioDAOFileImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/AproveitamentoEstudosDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/CampusDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/CursoDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/DepartamentoDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/DiarioAvaliacoesDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/DisciplinaDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/GenericDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/MandatoGestaoDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/MatriculaDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/MatrizCurricularDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/PapelInstitucionalDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/PresencaDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/RegraEquivalenciaDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/RegrasInstitucionaisDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/SetorDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/TurmaDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/impl/memory/UsuarioDAOMemoryImpl.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/AproveitamentoEstudosDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.AproveitamentoEstudos;

public interface AproveitamentoEstudosDAO extends GenericDAO<AproveitamentoEstudos, String> {
}

```

## `./src/main/java/com/ssqm/portal/dao/interfaces/CampusDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Campus;

public interface CampusDAO extends GenericDAO<Campus, String> {

}
```

## `./src/main/java/com/ssqm/portal/dao/interfaces/CursoDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Curso;

public interface CursoDAO extends GenericDAO<Curso, String> {

}
```

## `./src/main/java/com/ssqm/portal/dao/interfaces/DepartamentoDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Departamento;

public interface DepartamentoDAO extends GenericDAO<Departamento, String> {

}
```

## `./src/main/java/com/ssqm/portal/dao/interfaces/DiarioAvaliacoesDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/DisciplinaDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/GenericDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/MandatoGestaoDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MandatoGestao;

public interface MandatoGestaoDAO extends GenericDAO<MandatoGestao, String> {
}

```

## `./src/main/java/com/ssqm/portal/dao/interfaces/MatriculaDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/MatrizCurricularDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.MatrizCurricular;

public interface MatrizCurricularDAO extends GenericDAO<MatrizCurricular, String> {

}
```

## `./src/main/java/com/ssqm/portal/dao/interfaces/PapelInstitucionalDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/PresencaDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/RegraEquivalenciaDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.RegraEquivalencia;

public interface RegraEquivalenciaDAO extends GenericDAO<RegraEquivalencia, String> {
}

```

## `./src/main/java/com/ssqm/portal/dao/interfaces/RegrasInstitucionaisDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import java.util.Optional;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public interface RegrasInstitucionaisDAO {
    Optional<RegrasInstitucionais> buscar();
    void salvarOuAtualizar(RegrasInstitucionais regras);
}

```

## `./src/main/java/com/ssqm/portal/dao/interfaces/SetorDAO.java`
```java
package com.ssqm.portal.dao.interfaces;

import com.ssqm.portal.model.entities.Setor;

public interface SetorDAO extends GenericDAO<Setor, String> {
}

```

## `./src/main/java/com/ssqm/portal/dao/interfaces/TurmaDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/interfaces/UsuarioDAO.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/AproveitamentoEstudosMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/CampusMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/CsvMapper.java`
```java
package com.ssqm.portal.dao.mappers;

public interface CsvMapper<T> {
    String[] paraColunas(T entidade);
    T deColunas(String[] colunas);

    default boolean aceitaCabecalho(String[] cabecalhoLido, String[] cabecalhoAtual) {
        return java.util.Arrays.equals(cabecalhoLido, cabecalhoAtual);
    }

    default boolean aceitaQuantidadeColunas(String[] colunas, int quantidadeAtual) {
        return colunas != null && colunas.length == quantidadeAtual;
    }
}

```

## `./src/main/java/com/ssqm/portal/dao/mappers/CursoMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/DepartamentoMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/DiarioAvaliacoesMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/DisciplinaMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/MandatoGestaoMapper.java`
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
        String dataEncerramento = "";
        if (mandato.getDataEncerramento().isPresent()) {
            dataEncerramento = mandato.getDataEncerramento().get().toString();
        }

        return new String[] {
            mandato.getId(),
            mandato.getServidorId(),
            mandato.getUnidade().escopo().name(),
            mandato.getUnidade().unidadeId(),
            mandato.getFuncao().name(),
            mandato.getPortariaNomeacao(),
            mandato.getDataInicio().toString(),
            mandato.getDataFim().toString(),
            dataEncerramento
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

## `./src/main/java/com/ssqm/portal/dao/mappers/MatriculaMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/MatrizCurricularMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/PapelInstitucionalMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/RegistroAulaMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/RegraEquivalenciaMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/RegrasInstitucionaisMapper.java`
```java
package com.ssqm.portal.dao.mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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

    private String serializarBlocos(List<BlocoHorario> blocos) {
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

    private List<BlocoHorario> desserializarBlocos(String valor) {
        List<BlocoHorario> blocos = new ArrayList<>();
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

## `./src/main/java/com/ssqm/portal/dao/mappers/SetorMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/TurmaMapper.java`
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

## `./src/main/java/com/ssqm/portal/dao/mappers/UsuarioMapper.java`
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
        "DOC_MILITAR_ORGAO", "DOC_MILITAR_DATA_EXPEDICAO", "TROCA_SENHA_PENDENTE"
    };

    private static final String[] CABECALHO_ANTERIOR = Arrays.copyOf(CABECALHO, CABECALHO.length - 1);

    private static final String[] CABECALHO_ANTIGO = {
        "TIPO_DISCRIMINADOR", "CPF", "NOME_COMPLETO", "EMAIL", "SENHA_HASH",
        "REGISTRO_ESPECIFICO"
    };

    @Override
    public boolean aceitaCabecalho(String[] lido, String[] atual) {
        return Arrays.equals(lido, atual)
                || Arrays.equals(lido, CABECALHO_ANTERIOR)
                || Arrays.equals(lido, CABECALHO_ANTIGO);
    }

    @Override
    public boolean aceitaQuantidadeColunas(String[] colunas, int quantidadeAtual) {
        return colunas != null && (colunas.length == quantidadeAtual
                || colunas.length == CABECALHO_ANTERIOR.length
                || colunas.length == CABECALHO_ANTIGO.length);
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
            numeroMilitar, tipoMilitar, orgaoMilitar, dataMilitar,
            Boolean.toString(usuario.isTrocaSenhaPendente())
        };
    }

    @Override
    public Usuario deColunas(String[] colunas) {
        if (colunas != null && colunas.length == 6 && "USUARIO".equals(colunas[0])) {
            return lerFormatoAntigo(colunas);
        }

        if (colunas == null || (colunas.length != CABECALHO.length
                && colunas.length != CABECALHO_ANTERIOR.length)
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

        Usuario usuario = Usuario.recriar(
            lerBooleano(colunas[7]), colunas[2], valorOuNulo(colunas[3]),
            LocalDate.parse(colunas[4]), colunas[5], new Email(colunas[6]),
            new CPF(colunas[1]), telefone, endereco, dados
        );

        if (colunas.length == CABECALHO.length) {
            usuario.setTrocaSenhaPendente(lerBooleano(colunas[32]));
        }
        return usuario;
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

## `./src/main/java/com/ssqm/portal/dao/ModoPersistencia.java`
```java
package com.ssqm.portal.dao;

public enum ModoPersistencia {

    MEMORIA,
    ARQUIVO_CSV

}
```

## `./src/main/java/com/ssqm/portal/exception/infrastructure/AutenticacaoException.java`
```java
package com.ssqm.portal.exception.infrastructure;

public class AutenticacaoException extends RuntimeException {
    public AutenticacaoException(String message) {
        super(message);
    }

    public AutenticacaoException(String message, Throwable cause) {
        super(message, cause);
    }
}

```

## `./src/main/java/com/ssqm/portal/exception/infrastructure/AutorizacaoException.java`
```java
package com.ssqm.portal.exception.infrastructure;

public class AutorizacaoException extends RuntimeException {
    public AutorizacaoException(String message) {
        super(message);
    }

    public AutorizacaoException(String message, Throwable cause) {
        super(message, cause);
    }
}

```

## `./src/main/java/com/ssqm/portal/Launcher.java`
```java
package com.ssqm.portal;

import javafx.application.Application;

public class Launcher { 
    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }
}

```

## `./src/main/java/com/ssqm/portal/Main.java`
```java
package com.ssqm.portal;

import com.ssqm.portal.controller.controllers.LoginController;
import com.ssqm.portal.controller.controllers.RecuperarSenhaController;
import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import com.ssqm.portal.controller.controllers.VisualizadorDocController;
import com.ssqm.portal.controller.controllers.discente.BoletimController;
import com.ssqm.portal.controller.controllers.discente.DiscenteHomeController;
import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.controller.controllers.discente.HistoricoController;
import com.ssqm.portal.controller.controllers.discente.HorariosController;
import com.ssqm.portal.controller.controllers.discente.MatriculaController;
import com.ssqm.portal.controller.controllers.discente.PerfilDiscenteController;
import com.ssqm.portal.controller.controllers.docente.AvisoController;
import com.ssqm.portal.controller.controllers.docente.ConteudoController;
import com.ssqm.portal.controller.controllers.docente.DocenteHomeController;
import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.controller.controllers.docente.LancamentoFrequenciaController;
import com.ssqm.portal.controller.controllers.docente.LancamentoNotasController;
import com.ssqm.portal.controller.controllers.docente.TurmasController;
import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;
import com.ssqm.portal.controller.controllers.tae.CalendarioAcademicoController;
import com.ssqm.portal.controller.controllers.tae.CriarTurmaController;
import com.ssqm.portal.controller.controllers.tae.GestaoCursosController;
import com.ssqm.portal.controller.controllers.tae.GestaoDiscentesController;
import com.ssqm.portal.controller.controllers.tae.GestaoDocentesController;
import com.ssqm.portal.controller.controllers.tae.OfertaTurmasController;
import com.ssqm.portal.controller.controllers.tae.ProtocoloController;
import com.ssqm.portal.controller.controllers.tae.RelatoriosController;
import com.ssqm.portal.controller.controllers.tae.TAEHomeController;
import com.ssqm.portal.controller.controllers.tae.TAEShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.dao.DAOs;
import com.ssqm.portal.dao.GerenciadorDados;
import com.ssqm.portal.dao.ModoPersistencia;
import com.ssqm.portal.controller.controllers.*;
import com.ssqm.portal.controller.controllers.discente.*;
import com.ssqm.portal.controller.controllers.docente.*;
import com.ssqm.portal.controller.controllers.tae.*;
import com.ssqm.portal.view.factory.ViewFactory;
import com.ssqm.portal.view.navigation.*;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import com.ssqm.portal.view.navigation.loaders.Roteador;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.managers.GerenciadorAlerts;
import com.ssqm.portal.view.navigation.managers.GerenciadorCenas;
import com.ssqm.portal.view.navigation.managers.GerenciadorPalcos;
import com.ssqm.portal.view.navigation.managers.GerenciadorSubBorderPane;
import com.ssqm.portal.view.views.*;
import com.ssqm.portal.view.views.discente.*;
import com.ssqm.portal.view.views.docente.*;
import com.ssqm.portal.view.views.tae.*;

import com.ssqm.portal.view.views.LoginView;
import com.ssqm.portal.view.views.RecuperarSenhaView;
import com.ssqm.portal.view.views.SelecionarPerfilView;
import com.ssqm.portal.view.views.VisualizadorDocView;
import com.ssqm.portal.view.views.discente.BoletimView;
import com.ssqm.portal.view.views.discente.DiscenteHomeView;
import com.ssqm.portal.view.views.discente.DiscenteShellView;
import com.ssqm.portal.view.views.discente.HistoricoView;
import com.ssqm.portal.view.views.discente.HorariosView;
import com.ssqm.portal.view.views.discente.MatriculaView;
import com.ssqm.portal.view.views.discente.PerfilDiscenteView;
import com.ssqm.portal.view.views.docente.AvisoView;
import com.ssqm.portal.view.views.docente.ConteudoView;
import com.ssqm.portal.view.views.docente.DocenteHomeView;
import com.ssqm.portal.view.views.docente.DocenteShellView;
import com.ssqm.portal.view.views.docente.LancamentoFrequenciaView;
import com.ssqm.portal.view.views.docente.LancamentoNotasView;
import com.ssqm.portal.view.views.docente.TurmasView;
import com.ssqm.portal.view.views.tae.CadastroDiscenteView;
import com.ssqm.portal.view.views.tae.CalendarioAcademicoView;
import com.ssqm.portal.view.views.tae.CriarTurmaView;
import com.ssqm.portal.view.views.tae.GestaoCursosView;
import com.ssqm.portal.view.views.tae.GestaoDiscentesView;
import com.ssqm.portal.view.views.tae.GestaoDocentesView;
import com.ssqm.portal.view.views.tae.OfertaTurmasView;
import com.ssqm.portal.view.views.tae.ProtocoloView;
import com.ssqm.portal.view.views.tae.RelatoriosView;
import com.ssqm.portal.view.views.tae.TAEHomeView;
import com.ssqm.portal.view.views.tae.TAEShellView;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.time.Clock;

import com.ssqm.portal.service.AutenticacaoService;
import com.ssqm.portal.service.AutorizacaoService;
import com.ssqm.portal.service.DisciplinaService;
import com.ssqm.portal.service.EstruturaAcademicaService;
import com.ssqm.portal.service.MatriculaService;
import com.ssqm.portal.service.PapelInstitucionalService;
import com.ssqm.portal.service.TurmaService;
import com.ssqm.portal.service.UsuarioService;

public class Main extends Application {
    boolean erroInicio;
    Exception mensagemErroInicio;
    private DAOs daos;
    private SessaoUsuario sessaoUsuario;

    private AutenticacaoService autenticacaoService;
    private AutorizacaoService autorizacaoService;
    private DisciplinaService disciplinaService;
    private EstruturaAcademicaService estruturaAcademicaService;
    private MatriculaService matriculaService;
    private PapelInstitucionalService papelInstitucionalService;
    private TurmaService turmaService;
    private UsuarioService usuarioService;


    @Override
    public void init() {
        try {
            this.daos = GerenciadorDados.criar(ModoPersistencia.ARQUIVO_CSV);

        } catch (RuntimeException e) {
            erroInicio = true;
            mensagemErroInicio = e;
        }
    }


    @Override
    public void start(Stage stage){
        ViewFactory factory = new ViewFactory();
        GerenciadorAlerts mensageiroCentral = new GerenciadorAlerts(stage);

        if (erroInicio) {
            mensageiroCentral.exibirErro("Erro na inicializacao dos dados!",
                    "Não foi possivel carregar os dados, o programa sera encerrado.", mensagemErroInicio);
            Platform.exit();
            return;
        }

        this.sessaoUsuario = new SessaoUsuario();
        inicializarServicos();

        Roteador roteador = new Roteador();
        InicializadorIo inicializador = new InicializadorIo(roteador);
        NavegadorTelas navegador;
        NavegadorJanelas navegadorJanelas = new GerenciadorPalcos(inicializador, mensageiroCentral, stage);
        GerenciadorSubBorderPane subNavegador = new GerenciadorSubBorderPane(inicializador, mensageiroCentral);

        try {
            navegador = new GerenciadorCenas(mensageiroCentral, inicializador, subNavegador, navegadorJanelas, stage, 1024, 680, 850, 600);
        } catch (IllegalArgumentException e) {
            mensageiroCentral.exibirErro("\nNao foi possivel criar a tela: ", "Contate o suporte.", e);
            Platform.exit();
            return;
        }

        inicializarViewsControllers(navegador, subNavegador, navegadorJanelas, mensageiroCentral, subNavegador, factory, autenticacaoService, sessaoUsuario);

        inicializarViewsControllers(
                navegador, subNavegador, navegadorJanelas, mensageiroCentral,
                subNavegador, factory, autenticacaoService, sessaoUsuario);
        inicializador.setControllerInicializador(factory);

        if (!navegador.irParaTela(TelaDestino.LOGIN)) {
            Platform.exit();
        }

        stage.setOnCloseRequest(event -> {
            if (mensageiroCentral.exibirConfirmacao("Deseja mesmo sair?",
                    "Clique no botão ok para confirmar sua saida")) {
                Platform.exit();
            } else {
                event.consume();
            }
        });
    }

    @Override
    public void stop() {
        // Se usado, deve possuir try para Exception e.
    }

    private void inicializarViewsControllers(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                             ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador,
                                             ViewFactory factory, AutenticacaoService autenticacaoService,
                                             SessaoUsuario sessaoUsuario) {

        LoginController loginController = new LoginController(navegador, navegadorJanelas, exibidor);
        TrocaSenhaObrigatoriaController trocaSenhaObrigatoriaController = new TrocaSenhaObrigatoriaController(navegador, exibidor);
        RecuperarSenhaController recuperarSenhaController = new RecuperarSenhaController(navegador, navegadorJanelas, exibidor, autenticacaoService, sessaoUsuario);
        VisualizadorDocController visualizadorDocController = new VisualizadorDocController(navegador, exibidor);

        SelecionarPerfilController selecionarPerfilController = new SelecionarPerfilController(navegador, navegadorJanelas, exibidor);

        factory.registrar(LoginView.class, () -> new LoginView(loginController));
        factory.registrar(TrocaSenhaObrigatoriaView.class, () -> new TrocaSenhaObrigatoriaView(trocaSenhaObrigatoriaController));
        factory.registrar(RecuperarSenhaView.class, () -> new RecuperarSenhaView(recuperarSenhaController));
        factory.registrar(VisualizadorDocView.class, () -> new VisualizadorDocView(visualizadorDocController));

        factory.registrar(SelecionarPerfilView.class, () -> new SelecionarPerfilView(selecionarPerfilController));

        inicializarPortalDiscente(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
        inicializarPortalDocente(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
        inicializarPortalTAE(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
    }

    private void inicializarServicos() {
        Clock clock = Clock.systemDefaultZone();

        autorizacaoService = new AutorizacaoService(sessaoUsuario);
        autenticacaoService = new AutenticacaoService(daos, sessaoUsuario, clock);

        disciplinaService = new DisciplinaService(
                daos.disciplinas(), daos.departamentos(), autorizacaoService);

        estruturaAcademicaService = new EstruturaAcademicaService(
                daos.campi(), daos.departamentos(), daos.cursos(), daos.matrizes(),
                daos.disciplinas(), autorizacaoService);

        matriculaService = new MatriculaService(
                daos.matriculas(), daos.turmas(), daos.papeis(), daos.matrizes(),
                daos.presencas(), daos.diarios(), daos.regrasInstitucionais(),
                autorizacaoService, clock);

        papelInstitucionalService = new PapelInstitucionalService(
                daos.papeis(), daos.usuarios(), daos.cursos(), daos.matrizes(),
                daos.departamentos(), daos.campi(), daos.disciplinas(),
                autorizacaoService, clock, daos.setores(), daos.mandatos());

        turmaService = new TurmaService(
                daos.turmas(), daos.disciplinas(), daos.papeis(),
                daos.presencas(), autorizacaoService);

        usuarioService = new UsuarioService(daos.usuarios(), autorizacaoService);
    }

    private void inicializarPortalDiscente(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                           ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        // O controller abaixo só tem navegadorJanelas para ilustrar como usar o sistema, devendo ser removido depois.
        DiscenteShellController discenteShellController = new DiscenteShellController(navegador, subNavegador, exibidor);
        DiscenteHomeController discenteHomeController = new DiscenteHomeController(subNavegador, exibidor);
        PerfilDiscenteController perfilDiscenteController = new PerfilDiscenteController(subNavegador, exibidor);
        BoletimController boletimController = new BoletimController(subNavegador, exibidor);
        HistoricoController historicoController = new HistoricoController(subNavegador, exibidor);
        HorariosController horariosController = new HorariosController(subNavegador, exibidor);
        MatriculaController matriculaController = new MatriculaController(subNavegador, exibidor);
        ProtocoloDiscenteController protocoloDiscenteController = new ProtocoloDiscenteController(subNavegador, navegadorJanelas, exibidor);
        NovoProtocoloController novoProtocoloController = new NovoProtocoloController(navegadorJanelas, exibidor);

        factory.registrar(DiscenteShellView.class, () -> new DiscenteShellView(discenteShellController, registrador));
        factory.registrar(DiscenteHomeView.class, () -> new DiscenteHomeView(discenteHomeController));
        factory.registrar(PerfilDiscenteView.class, () -> new PerfilDiscenteView(perfilDiscenteController));
        factory.registrar(BoletimView.class, () -> new BoletimView(boletimController));
        factory.registrar(HistoricoView.class, () -> new HistoricoView(historicoController));
        factory.registrar(HorariosView.class, () -> new HorariosView(horariosController));
        factory.registrar(MatriculaView.class, () -> new MatriculaView(matriculaController));
        factory.registrar(ProtocoloDiscenteView.class, () -> new ProtocoloDiscenteView(protocoloDiscenteController));
        factory.registrar(NovoProtocoloView.class, () -> new NovoProtocoloView(novoProtocoloController));

    }

    private void inicializarPortalDocente(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                          ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        // O docente acessa as janelas diretamente do shell
        DocenteShellController docenteShellController = new DocenteShellController(navegador, subNavegador, navegadorJanelas, exibidor);
        DocenteHomeController docenteHomeController = new DocenteHomeController(subNavegador, exibidor);
        PerfilDocenteController perfilDocenteController = new PerfilDocenteController(subNavegador, exibidor);
        AvisoController avisoController = new AvisoController(subNavegador, exibidor);
        ConteudoController conteudoController = new ConteudoController(subNavegador, exibidor);
        TurmasController turmasController = new TurmasController(subNavegador, exibidor);

        DetalheTurmaController detalheTurmaController = new DetalheTurmaController(subNavegador, navegadorJanelas, exibidor);
        LancamentoFrequenciaController lancamentoFrequenciaController = new LancamentoFrequenciaController(navegadorJanelas, exibidor);
        LancamentoNotasController lancamentoNotasController = new LancamentoNotasController(navegadorJanelas, exibidor);



        factory.registrar(DocenteShellView.class, () -> new DocenteShellView(docenteShellController, registrador));
        factory.registrar(DocenteHomeView.class, () -> new DocenteHomeView(docenteHomeController));
        factory.registrar(PerfilDocenteView.class, () -> new PerfilDocenteView(perfilDocenteController));
        factory.registrar(AvisoView.class, () -> new AvisoView(avisoController));
        factory.registrar(ConteudoView.class, () -> new ConteudoView(conteudoController));
        factory.registrar(TurmasView.class, () -> new TurmasView(turmasController));

        factory.registrar(DetalheTurmaView.class, () -> new DetalheTurmaView(detalheTurmaController));
        factory.registrar(LancamentoFrequenciaView.class, () -> new LancamentoFrequenciaView(lancamentoFrequenciaController));
        factory.registrar(LancamentoNotasView.class, () -> new LancamentoNotasView(lancamentoNotasController));
    }

    private void inicializarPortalTAE(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                      ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        TAEShellController taeShellController = new TAEShellController(navegador, subNavegador, exibidor);
        TAEHomeController taeHomeController = new TAEHomeController(subNavegador, exibidor);
        PerfilTAEController perfilTAEController = new PerfilTAEController(subNavegador, exibidor);
        CalendarioAcademicoController calendarioAcademicoController = new CalendarioAcademicoController(subNavegador, exibidor);

        GestaoDiscentesController gestaoDiscentesController = new GestaoDiscentesController(subNavegador, navegadorJanelas, exibidor);
        GestaoDocentesController gestaoDocentesController = new GestaoDocentesController(subNavegador, navegadorJanelas, exibidor);
        GestaoTAEsController gestaoTAEsController = new GestaoTAEsController(subNavegador, navegadorJanelas, exibidor);
        GestaoCursosController gestaoCursosController = new GestaoCursosController(subNavegador, navegadorJanelas, exibidor);
        OfertaTurmasController ofertaTurmasController = new OfertaTurmasController(subNavegador, navegadorJanelas, exibidor);

        CadastroDiscenteController cadastroDiscenteController = new CadastroDiscenteController(navegadorJanelas, exibidor);
        CadastroDocenteController cadastroDocenteController = new CadastroDocenteController(navegadorJanelas, exibidor);
        CadastroTAEController cadastroTAEController = new CadastroTAEController(navegadorJanelas, exibidor);
        CadastroDisciplinaController cadastroDisciplinaController = new CadastroDisciplinaController(navegadorJanelas, exibidor);
        MatrizCurricularController matrizCurricularController = new MatrizCurricularController(navegadorJanelas, exibidor);
        CriarTurmaController criarTurmaController = new CriarTurmaController(navegadorJanelas, exibidor);

        ProtocoloController protocoloController = new ProtocoloController(subNavegador, exibidor);
        RelatoriosController relatoriosController = new RelatoriosController(subNavegador, exibidor);



        factory.registrar(TAEShellView.class, () -> new TAEShellView(taeShellController, registrador));
        factory.registrar(TAEHomeView.class, () -> new TAEHomeView(taeHomeController));
        factory.registrar(PerfilTAEView.class, () -> new PerfilTAEView(perfilTAEController));
        factory.registrar(CalendarioAcademicoView.class, () -> new CalendarioAcademicoView(calendarioAcademicoController));

        factory.registrar(GestaoDiscentesView.class, () -> new GestaoDiscentesView(gestaoDiscentesController));
        factory.registrar(GestaoDocentesView.class, () -> new GestaoDocentesView(gestaoDocentesController));
        factory.registrar(GestaoTAEsView.class, () -> new GestaoTAEsView(gestaoTAEsController));
        factory.registrar(GestaoCursosView.class, () -> new GestaoCursosView(gestaoCursosController));
        factory.registrar(OfertaTurmasView.class, () -> new OfertaTurmasView(ofertaTurmasController));

        factory.registrar(CadastroDiscenteView.class, () -> new CadastroDiscenteView(cadastroDiscenteController));
        factory.registrar(CadastroDocenteView.class, () -> new CadastroDocenteView(cadastroDocenteController));
        factory.registrar(CadastroTAEView.class, () -> new CadastroTAEView(cadastroTAEController));
        factory.registrar(CadastroDisciplinaView.class, () -> new CadastroDisciplinaView(cadastroDisciplinaController));
        factory.registrar(MatrizCurricularView.class, () -> new MatrizCurricularView(matrizCurricularController));
        factory.registrar(CriarTurmaView.class, () -> new CriarTurmaView(criarTurmaController));

        factory.registrar(ProtocoloView.class, () -> new ProtocoloView(protocoloController));
        factory.registrar(RelatoriosView.class, () -> new RelatoriosView(relatoriosController));
    }
}

```

## `./src/main/java/com/ssqm/portal/model/domainservices/AvaliadorResultadoConceito.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/AvaliadorResultadoFinal.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/AvaliadorResultadoNumerico.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/CalculadoraMediaCon.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/CalculadoraMedia.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/CalculadoraMediaNum.java`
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

## `./src/main/java/com/ssqm/portal/model/domainservices/ConversorHoraAula.java`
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

## `./src/main/java/com/ssqm/portal/model/dto/AlteracaoSenhaDTO.java`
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

## `./src/main/java/com/ssqm/portal/model/dto/ContextoAcessoDTO.java`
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

## `./src/main/java/com/ssqm/portal/model/dto/CredenciaisLoginDTO.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/AproveitamentoEstudos.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Avaliacao.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Campus.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/CompCurricular.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Curso.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Departamento.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/DiarioAvaliacoes.java`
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
        for (int i = 0; i < avaliacoes.size(); i++) {
            if (avaliacoes.get(i).getId().equals(avaliacaoId)) {
                avaliacoes.remove(i);
                return;
            }
        }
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
            resultado.add(new NotaAvaliada(notasPorAvaliacaoId.get(a.getId()), a.getPeso(), a.getUnidade(), a.getTipo()));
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

## `./src/main/java/com/ssqm/portal/model/entities/Discente.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Disciplina.java`
```java
package com.ssqm.portal.model.entities;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.Lecionavel;
import com.ssqm.portal.model.valueobjects.AreaConhecimento;
import com.ssqm.portal.model.valueobjects.Assunto;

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
        ordenarAssuntos(copia);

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
        for (Assunto assuntoAtual : assuntos) {
            if (assuntoAtual.ordem() == assunto.ordem()) {
                throw new IllegalArgumentException("Já existe assunto com essa ordem.");
            }
        }
        assuntos.add(assunto);
        ordenarAssuntos(assuntos);
    }

    public void removeAssunto(int ordem) {
        boolean removido = false;
        for (int i = 0; i < assuntos.size(); i++) {
            if (assuntos.get(i).ordem() == ordem) {
                assuntos.remove(i);
                removido = true;
                break;
            }
        }
        if (!removido) {
            throw new IllegalArgumentException("Não existe assunto com a ordem informada.");
        }
    }

    public Duration getCargaHorariaAssuntos() {
        Duration total = Duration.ZERO;
        for (Assunto assunto : assuntos) {
            total = total.plus(assunto.cargaHorariaEstimada());
        }
        return total;
    }

    private static void ordenarAssuntos(List<Assunto> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(i).ordem() > lista.get(j).ordem()) {
                    Assunto temporario = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temporario);
                }
            }
        }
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

## `./src/main/java/com/ssqm/portal/model/entities/Docente.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Entidade.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/EntidadeRaiz.java`
```java
package com.ssqm.portal.model.entities;

public abstract class EntidadeRaiz extends Entidade {

    protected EntidadeRaiz(String id){
        super(id);
    }
}

```

## `./src/main/java/com/ssqm/portal/model/entities/GrafoDisciplinas.java`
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
        return Set.copyOf(vertices);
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

## `./src/main/java/com/ssqm/portal/model/entities/HabilitacaoArea.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/HabilitacaoDisciplina.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/HabilitacaoDocente.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/MandatoGestao.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/MatriculaTurma.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/MatrizCurricular.java`
```java
package com.ssqm.portal.model.entities;

import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ssqm.portal.model.enums.NaturezaDisciplina;
import com.ssqm.portal.model.enums.Periodicidade;
import com.ssqm.portal.model.enums.RegimeEnsino;
import com.ssqm.portal.model.interfaces.Inativavel;
import com.ssqm.portal.model.interfaces.PrazoIntegralizacao;
import com.ssqm.portal.model.valueobjects.CargaHoraria;
import com.ssqm.portal.model.valueobjects.PeriodoLetivo;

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
        return List.copyOf(grafo.getPreRequisitos(disciplina));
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

## `./src/main/java/com/ssqm/portal/model/entities/PapelInstitucional.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/RegistroAula.java`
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
        validarObrigatorios(turmaId, data, blocoHorario, conteudo);
        Objects.requireNonNull(presencas, "As presenças não podem ser nulas.");
        validarPresencas(presencas, blocoHorario);
        this.presencas = new HashMap<>(presencas);
        this.turmaId = turmaId.trim();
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
        if (matriculaTurmaId == null || matriculaTurmaId.trim().isEmpty() || registro == null) {
            throw new IllegalArgumentException("Os dados da presença não podem ser nulos ou vazios.");
        }
        if (registro.getQuantidadeFaltas() > getQuantidadeAulas()) {
            throw new IllegalArgumentException("A quantidade de faltas não pode superar a quantidade de aulas do registro.");
        }
        presencas.put(matriculaTurmaId.trim(), registro);
    }

    public void adicionarChamada(Map<String, RegistroPresenca> chamada) {
        Objects.requireNonNull(chamada, "A chamada não pode ser nula.");
        for (Map.Entry<String, RegistroPresenca> entrada : chamada.entrySet()) {
            registrarPresenca(entrada.getKey(), entrada.getValue());
        }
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


    private static void validarPresencas(Map<String, RegistroPresenca> presencas, BlocoHorario blocoHorario) {
        for (Map.Entry<String, RegistroPresenca> entrada : presencas.entrySet()) {
            if (entrada.getKey() == null || entrada.getKey().trim().isEmpty() || entrada.getValue() == null) {
                throw new IllegalArgumentException("A chamada contém uma matrícula ou presença inválida.");
            }
            if (entrada.getValue().getQuantidadeFaltas() > blocoHorario.getQteAulas()) {
                throw new IllegalArgumentException("Uma presença contém mais faltas que a quantidade de aulas do bloco.");
            }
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

## `./src/main/java/com/ssqm/portal/model/entities/RegraEquivalencia.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/RegrasInstitucionais.java`
```java
package com.ssqm.portal.model.entities;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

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
    private final List<BlocoHorario> blocosHorario;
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
            List<BlocoHorario> blocosHorario,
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
        this.blocosHorario = List.copyOf(blocosHorario);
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
            List<BlocoHorario> blocosHorario,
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

    public Optional<BlocoHorario> getBloco(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return Optional.empty();
        }
        for (BlocoHorario bloco : blocosHorario) {
            if (codigo.trim().equals(bloco.getCodigo())) {
                return Optional.of(bloco);
            }
        }
        return Optional.empty();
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

    public List<BlocoHorario> getBlocosHorario() {
        return List.copyOf(blocosHorario);
    }

    public boolean isPermiteProvaFinalConceito() {
        return permiteProvaFinalConceito;
    }

    public ConversaoConceitoNum getConversaoNota() {
        return conversaoNota;
    }
}
```

## `./src/main/java/com/ssqm/portal/model/entities/Servidor.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Setor.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/TAE.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Turma.java`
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
        if (tipoTurma == null || codigo == null || disciplinaId == null
                || periodo == null || docentesId == null || horarios == null || status == null) {
            throw new IllegalArgumentException("Os dados da turma não podem ser nulos.");
        }
        validarCodigo(codigo);
        if (disciplinaId.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina da turma deve ser informada.");
        }
        validarVagas(vagasTotais);
        if (vagasDisponiveis < 0 || vagasDisponiveis > vagasTotais) {
            throw new IllegalArgumentException("As vagas disponíveis devem estar entre zero e o total de vagas.");
        }
        if (horarios.isEmpty()) {
            throw new IllegalArgumentException("A turma deve possuir pelo menos um horário.");
        }
        for (String docenteId : docentesId) {
            if (docenteId == null || docenteId.trim().isEmpty()) {
                throw new IllegalArgumentException("A lista de docentes contém identificador inválido.");
            }
        }
        for (HorarioAula horario : horarios) {
            if (horario == null) {
                throw new IllegalArgumentException("A lista de horários contém valor nulo.");
            }
        }
        if (tipoTurma == TipoTurma.PRATICA) {
            if (turmaPaiId == null || turmaPaiId.trim().isEmpty() || regraRecuperacao != null) {
                throw new IllegalArgumentException("Turma prática exige turma-pai e não pode possuir regra de recuperação.");
            }
        } else if (tipoTurma == TipoTurma.TEORICA) {
            if (turmaPaiId != null && !turmaPaiId.trim().isEmpty()) {
                throw new IllegalArgumentException("Turma teórica não pode possuir turma-pai.");
            }
            if (regraRecuperacao == null) {
                throw new IllegalArgumentException("Turma teórica deve possuir regra de recuperação.");
            }
        }

        this.tipoTurma = tipoTurma;
        this.turmaPaiId = tipoTurma == TipoTurma.PRATICA ? turmaPaiId.trim() : null;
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
        validarVagas(novoTotal);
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
        if (vagas <= 0) {
            throw new IllegalArgumentException("A quantidade total de vagas deve ser positiva.");
        }
    }

    private static void validarCodigo(String codigo) {
        if (codigo == null || !codigo.trim().toUpperCase().matches("[A-Z0-9]{2,10}")) {
            throw new IllegalArgumentException("O código da turma deve ter de 2 a 10 caracteres alfanuméricos.");
        }
    }
}
```

## `./src/main/java/com/ssqm/portal/model/entities/UnidadeInstitucional.java`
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

## `./src/main/java/com/ssqm/portal/model/entities/Usuario.java`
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

## `./src/main/java/com/ssqm/portal/model/interfaces/Inativavel.java`
```java
package com.ssqm.portal.model.interfaces;

public interface Inativavel extends StatusAtividade {
    void ativar();
    void inativar();
}

```

## `./src/main/java/com/ssqm/portal/model/interfaces/Lecionavel.java`
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.AreaConhecimento;

public interface Lecionavel {
    String identificador();
    AreaConhecimento areaConhecimento();
}

```

## `./src/main/java/com/ssqm/portal/model/interfaces/Nota.java`
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.enums.TipoSistemaAvaliacao;
import com.ssqm.portal.model.valueobjects.NotaConceito;
import com.ssqm.portal.model.valueobjects.NotaNumerica;

public sealed interface Nota permits NotaNumerica, NotaConceito {
    TipoSistemaAvaliacao getSistema();
}

```

## `./src/main/java/com/ssqm/portal/model/interfaces/OrigemAproveitamento.java`
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;

public sealed interface OrigemAproveitamento permits OrigemInterna, OrigemExterna {
}
```

## `./src/main/java/com/ssqm/portal/model/interfaces/PrazoIntegralizacao.java`
```java
package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.PeriodoLetivo;
import com.ssqm.portal.model.valueobjects.PrazoAnos;
import com.ssqm.portal.model.valueobjects.PrazoPeriodos;

public sealed interface PrazoIntegralizacao permits PrazoAnos, PrazoPeriodos {
    boolean isEstourado(PeriodoLetivo periodoEntrada, PeriodoLetivo periodoAtual, int periodosTrancados);
}

```

## `./src/main/java/com/ssqm/portal/model/interfaces/SenhaAlteravel.java`
```java
package com.ssqm.portal.model.interfaces;

public interface SenhaAlteravel {
    void alterarSenha(String novaSenhaHash);
}

```

## `./src/main/java/com/ssqm/portal/model/interfaces/StatusAtividade.java`
```java
package com.ssqm.portal.model.interfaces;

public interface StatusAtividade {
    boolean isAtivo();
}

```

## `./src/main/java/com/ssqm/portal/model/valueobjects/AproveitamentoCH.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/AreaConhecimento.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Assunto.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/BlocoHorario.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/CargaHoraria.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/ConversaoConceitoNum.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/CPF.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/DadosCivis.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/DocMilitar.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Email.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Endereco.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/FaixaConceito.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/HorarioAula.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Identidade.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Ingresso.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/NotaAvaliada.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/NotaConceito.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/NotaNumerica.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/OrigemExterna.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/OrigemInterna.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Percentual.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/PeriodoLetivo.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/PrazoAnos.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/PrazoPeriodos.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/RegistroConclusao.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/RegistroPresenca.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/ResultadoConclusaoMatricula.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/ResultadoIntegralizacao.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/ResumoAcademico.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Siape.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/Telefone.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/TituloEleitor.java`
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

## `./src/main/java/com/ssqm/portal/model/valueobjects/UnidadeReferencia.java`
```java
package com.ssqm.portal.model.valueobjects;

import com.ssqm.portal.model.enums.EscopoGestao;

public record UnidadeReferencia(EscopoGestao escopo, String unidadeId) {
}

```

## `./src/main/java/com/ssqm/portal/service/AutenticacaoService.java`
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

## `./src/main/java/com/ssqm/portal/service/AutorizacaoService.java`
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

## `./src/main/java/com/ssqm/portal/service/DisciplinaService.java`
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

## `./src/main/java/com/ssqm/portal/service/EstruturaAcademicaService.java`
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

## `./src/main/java/com/ssqm/portal/service/MatriculaService.java`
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

## `./src/main/java/com/ssqm/portal/service/PapelInstitucionalService.java`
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

## `./src/main/java/com/ssqm/portal/service/TurmaService.java`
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

## `./src/main/java/com/ssqm/portal/service/UnidadeResolvida.java`
```java
package com.ssqm.portal.service;

public record UnidadeResolvida(String id, String nome) {}

```

## `./src/main/java/com/ssqm/portal/service/UsuarioService.java`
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

## `./src/main/java/com/ssqm/portal/util/CsvUtils.java`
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

## `./src/main/java/com/ssqm/portal/util/MascaraFXUtil.java`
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

## `./src/main/java/com/ssqm/portal/util/MenuSistema.java`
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

## `./src/main/java/com/ssqm/portal/util/PathUtils.java`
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

## `./src/main/java/com/ssqm/portal/util/SecurityUtil.java`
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

## `./src/main/java/com/ssqm/portal/util/TimeUtils.java`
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

## `./src/main/java/com/ssqm/portal/util/ValidadorSenhaUtil.java`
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

## `./src/main/java/com/ssqm/portal/util/VinculoAcesso.java`
```java
package com.ssqm.portal.util;

public record VinculoAcesso(
    String tipoPerfil,      // Ex.: "DISCENTE", "DOCENTE", "COORDENADOR", "GESTOR"
    String titulo,          // Ex.: "Discente - Ciência da Computação"
    String subtitulo,       // Ex.: "Matrícula: 202410045 • Campus Vitória da Conquista"
    String referenciaId     // Ex.: ID do discente, servidor ou mandato de gestão
) {}
```

## `./src/main/java/com/ssqm/portal/view/factory/ViewFactory.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/CarregadorImagens.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/ConfiguracaoRotas.java`
```java
package com.ssqm.portal.view.navigation.loaders;

public record ConfiguracaoRotas(String caminhoPartindoDeFxmls, String titulo) {}

```

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/ConteudoIo.java`
```java
package com.ssqm.portal.view.navigation.loaders;

import javafx.scene.Parent;

public record ConteudoIo(String titulo, Parent root) {}

```

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/InicializadorIo.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/PastaFXMLS.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/Roteador.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/loaders/ViewControllerParametrizado.java`
```java
package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.navigators.ControllerParametrizado;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public interface ViewControllerParametrizado<P extends ParametroNavegacao> {
    ControllerParametrizado<P> controladorParametrizado();
}

```

## `./src/main/java/com/ssqm/portal/view/navigation/managers/Cena.java`
```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import javafx.scene.Scene;

public record Cena(TelaDestino tela, Scene scene, String titulo) {}
```

## `./src/main/java/com/ssqm/portal/view/navigation/managers/DimensaoModal.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorAlerts.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorCenas.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorPalcos.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/managers/GerenciadorSubBorderPane.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/managers/JanelaEmUso.java`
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

## `./src/main/java/com/ssqm/portal/view/navigation/RegistradorBorderPaneSubTelas.java`
```java
package com.ssqm.portal.view.navigation;

import javafx.scene.layout.BorderPane;

public interface RegistradorBorderPaneSubTelas {
    void registrarBorderPane(BorderPane borderPane);
    void limparBorderPane();
}

```

## `./src/main/java/com/ssqm/portal/view/views/discente/BoletimView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/DiscenteHomeView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/DiscenteShellView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/HistoricoView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/HorariosView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/MatriculaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/NovoProtocoloView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/PerfilDiscenteView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/discente/ProtocoloDiscenteView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/AvisoView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/ConteudoView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/DetalheTurmaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/DocenteHomeView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/DocenteShellView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/LancamentoFrequenciaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/LancamentoNotasView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/PerfilDocenteView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/docente/TurmasView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/LoginView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/RecuperarSenhaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/SelecionarPerfilView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/ShellView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CadastroDiscenteView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CadastroDisciplinaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CadastroDocenteView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CadastroTAEView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CalendarioAcademicoView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/CriarTurmaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/GestaoCursosView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/GestaoDiscentesView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/GestaoDocentesView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/GestaoTAEsView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/MatrizCurricularView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/OfertaTurmasView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/PerfilTAEView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/ProtocoloView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/RelatoriosView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/TAEHomeView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/tae/TAEShellView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/TrocaSenhaObrigatoriaView.java`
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

## `./src/main/java/com/ssqm/portal/view/views/VisualizadorDocView.java`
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

## `./src/main/java/module-info.java`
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

