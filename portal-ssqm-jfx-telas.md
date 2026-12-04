
## Arquivo: src\main\java\module-info.java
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

## Arquivo: src\main\java\com\ssqm\portal\Launcher.java
```java
package com.ssqm.portal;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\Main.java

```java
package com.ssqm.portal;

import com.ssqm.portal.controller.controllers.RecuperarSenhaController;
import com.ssqm.portal.controller.controllers.LoginController;
import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import com.ssqm.portal.controller.controllers.VisualizadorDocController;
import com.ssqm.portal.controller.controllers.discente.*;
import com.ssqm.portal.controller.controllers.docente.*;
import com.ssqm.portal.controller.controllers.tae.*;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.view.factory.ViewFactory;
import com.ssqm.portal.view.navigation.*;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import com.ssqm.portal.view.navigation.loaders.Roteador;
import com.ssqm.portal.view.navigation.managers.GerenciadorAlerts;
import com.ssqm.portal.view.navigation.managers.GerenciadorCenas;
import com.ssqm.portal.view.navigation.managers.GerenciadorPalcos;
import com.ssqm.portal.view.navigation.managers.GerenciadorSubBorderPane;
import com.ssqm.portal.view.views.LoginView;
import com.ssqm.portal.view.views.RecuperarSenhaView;
import com.ssqm.portal.view.views.SelecionarPerfilView;
import com.ssqm.portal.view.views.VisualizadorDocView;
import com.ssqm.portal.view.views.discente.*;
import com.ssqm.portal.view.views.docente.*;
import com.ssqm.portal.view.views.tae.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

public class Main extends Application {
    boolean erroInicio = false;
    Exception mensagemErroInicio = null;

    @Override
    public void init() {
        try {
            // InicializaÃ§Ã£o dos leitores de dados do DAO
        } catch (Exception e) {
            // Como Alert nÃ£o funciona aqui, avisa para start() nÃ£o iniciar a aplicaÃ§Ã£o.
            erroInicio = true;
            mensagemErroInicio = e;
        }
    }

    @Override
    public void start(Stage stage) {
        ViewFactory factory = new ViewFactory();
        GerenciadorAlerts mensageiroCentral = new GerenciadorAlerts(stage);

        if (erroInicio) {
            mensageiroCentral.exibirErro("Erro na inicializacao dos dados!",
                    "NÃ£o foi possivel carregar os dados, o programa sera encerrado.", mensagemErroInicio);
            Platform.exit();
            return;
        }

        Roteador roteador = new Roteador();
        InicializadorIo inicializador = new InicializadorIo(roteador);
        NavegadorTelas navegador;

        try {
            navegador = new GerenciadorCenas(mensageiroCentral, inicializador, stage, 1024, 680, 850, 600);
        } catch (IllegalArgumentException e) {
            mensageiroCentral.exibirErro("\nNao foi possivel criar a tela: ", "Contate o suporte.", e);
            Platform.exit();
            return;
        }

        NavegadorJanelas navegadorJanelas = new GerenciadorPalcos(inicializador, mensageiroCentral, stage);
        GerenciadorSubBorderPane subNavegador = new GerenciadorSubBorderPane(inicializador, mensageiroCentral);

        inicializarViewsControllers(navegador, subNavegador, navegadorJanelas, mensageiroCentral, subNavegador, factory);
        inicializador.setControllerInicializador(factory);

        if (!navegador.irParaTela(TelaDestino.LOGIN)) {
            Platform.exit();
        }

        stage.setOnCloseRequest(event -> {
            if (mensageiroCentral.exibirConfirmacao("Deseja mesmo sair?",
                    "Clique no botÃ£o ok para confirmar sua saida")) {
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
                                             ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {

        LoginController loginController = new LoginController(navegador, navegadorJanelas, exibidor);
        RecuperarSenhaController recuperarSenhaController = new RecuperarSenhaController(navegador, exibidor);
        VisualizadorDocController visualizadorDocController = new VisualizadorDocController(navegador, exibidor);

        SelecionarPerfilController selecionarPerfilController = new SelecionarPerfilController(navegador, navegadorJanelas, exibidor);

        factory.registrar(LoginView.class, () -> new LoginView(loginController));
        factory.registrar(RecuperarSenhaView.class, () -> new RecuperarSenhaView(recuperarSenhaController));
        factory.registrar(VisualizadorDocView.class, () -> new VisualizadorDocView(visualizadorDocController));

        factory.registrar(SelecionarPerfilView.class, () -> new SelecionarPerfilView(selecionarPerfilController));

        inicializarPortalDiscente(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
        inicializarPortalDocente(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
        inicializarPortalTAE(navegador, subNavegador, navegadorJanelas, exibidor, registrador, factory);
    }

    private void inicializarPortalDiscente(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                           ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        // O controller abaixo sÃ³ tem navegadorJanelas para ilustrar como usar o sistema, devendo ser removido depois.
        DiscenteShellController discenteShellController = new DiscenteShellController(navegador, subNavegador, navegadorJanelas, exibidor);
        DiscenteHomeController discenteHomeController = new DiscenteHomeController(subNavegador, exibidor);
        BoletimController boletimController = new BoletimController(subNavegador, exibidor);
        HistoricoController historicoController = new HistoricoController(subNavegador, exibidor);
        HorariosController horariosController = new HorariosController(subNavegador, exibidor);
        MatriculaController matriculaController = new MatriculaController(subNavegador, exibidor);
        PerfilDiscenteController perfilDiscenteController = new PerfilDiscenteController(subNavegador, exibidor);

        factory.registrar(DiscenteShellView.class, () -> new DiscenteShellView(discenteShellController, registrador));
        factory.registrar(DiscenteHomeView.class, () -> new DiscenteHomeView(discenteHomeController));
        factory.registrar(BoletimView.class, () -> new BoletimView(boletimController));
        factory.registrar(HistoricoView.class, () -> new HistoricoView(historicoController));
        factory.registrar(HorariosView.class, () -> new HorariosView(horariosController));
        factory.registrar(MatriculaView.class, () -> new MatriculaView(matriculaController));
        factory.registrar(PerfilDiscenteView.class, () -> new PerfilDiscenteView(perfilDiscenteController));
    }

    private void inicializarPortalDocente(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                          ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        // O docente acessa as janelas diretamente do shell
        DocenteShellController docenteShellController = new DocenteShellController(navegador, subNavegador, navegadorJanelas, exibidor);
        DocenteHomeController docenteHomeController = new DocenteHomeController(subNavegador, exibidor);
        AvisoController avisoController = new AvisoController(subNavegador, exibidor);
        ConteudoController conteudoController = new ConteudoController(subNavegador, exibidor);
        LancamentoFrequenciaController lancamentoFrequenciaController = new LancamentoFrequenciaController(navegadorJanelas, exibidor);
        LancamentoNotasController lancamentoNotasController = new LancamentoNotasController(navegadorJanelas, exibidor);
        TurmasController turmasController = new TurmasController(subNavegador, exibidor);

        factory.registrar(DocenteShellView.class, () -> new DocenteShellView(docenteShellController, registrador));
        factory.registrar(DocenteHomeView.class, () -> new DocenteHomeView(docenteHomeController));
        factory.registrar(AvisoView.class, () -> new AvisoView(avisoController));
        factory.registrar(ConteudoView.class, () -> new ConteudoView(conteudoController));
        factory.registrar(LancamentoFrequenciaView.class, () -> new LancamentoFrequenciaView(lancamentoFrequenciaController));
        factory.registrar(LancamentoNotasView.class, () -> new LancamentoNotasView(lancamentoNotasController));
        factory.registrar(TurmasView.class, () -> new TurmasView(turmasController));
    }

    private void inicializarPortalTAE(NavegadorTelas navegador, NavegadorSubTelas subNavegador, NavegadorJanelas navegadorJanelas,
                                      ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {
        TAEShellController taeShellController = new TAEShellController(navegador, subNavegador, exibidor);
        TAEHomeController taeHomeController = new TAEHomeController(subNavegador, exibidor);
        CalendarioAcademicoController calendarioAcademicoController = new CalendarioAcademicoController(subNavegador, exibidor);
        GestaoCursosController gestaoCursosController = new GestaoCursosController(subNavegador, exibidor);
        GestaoDiscentesController gestaoDiscentesController = new GestaoDiscentesController(subNavegador, navegadorJanelas, exibidor);
        CadastroDiscenteController cadastroDiscenteController = new CadastroDiscenteController(navegadorJanelas, exibidor);
        GestaoDocentesController gestaoDocentesController = new GestaoDocentesController(subNavegador, exibidor);
        OfertaTurmasController ofertaTurmasController = new OfertaTurmasController(subNavegador, navegadorJanelas, exibidor);
        CriarTurmaController criarTurmaController = new CriarTurmaController(navegadorJanelas, exibidor);
        ProtocoloController protocoloController = new ProtocoloController(subNavegador, exibidor);
        RelatoriosController relatoriosController = new RelatoriosController(subNavegador, exibidor);

        factory.registrar(TAEShellView.class, () -> new TAEShellView(taeShellController, registrador));
        factory.registrar(TAEHomeView.class, () -> new TAEHomeView(taeHomeController));
        factory.registrar(CalendarioAcademicoView.class, () -> new CalendarioAcademicoView(calendarioAcademicoController));
        factory.registrar(GestaoCursosView.class, () -> new GestaoCursosView(gestaoCursosController));
        factory.registrar(GestaoDiscentesView.class, () -> new GestaoDiscentesView(gestaoDiscentesController));
        factory.registrar(CadastroDiscenteView.class, () -> new CadastroDiscenteView(cadastroDiscenteController));
        factory.registrar(GestaoDocentesView.class, () -> new GestaoDocentesView(gestaoDocentesController));
        factory.registrar(OfertaTurmasView.class, () -> new OfertaTurmasView(ofertaTurmasController));
        factory.registrar(CriarTurmaView.class, () -> new CriarTurmaView(criarTurmaController));
        factory.registrar(ProtocoloView.class, () -> new ProtocoloView(protocoloController));
        factory.registrar(RelatoriosView.class, () -> new RelatoriosView(relatoriosController));
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\LoginController.java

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

    // AutenticaÃ§Ã£o vai aqui
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\RecuperarSenhaController.java

```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class RecuperarSenhaController {

    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public RecuperarSenhaController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\SelecionarPerfilController.java

```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class SelecionarPerfilController {

    private final NavegadorTelas navegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public SelecionarPerfilController(NavegadorTelas navegador, NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void entrarDiscente() {
        navegador.irParaTela(TelaDestino.DISCENTE_SHELL);
        encerrar();
    }

    public void entrarDocente() {
        navegador.irParaTela((TelaDestino.DOCENTE_SHELL));
        encerrar();
    }

    public void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.SELECIONAR_PERFIL);
    }

    public void informarIndisponibilidade() {
        exibidor.exibirInfo("Querida Samantha, perdoe-nos!", "B e C ainda estÃ£o desenvolvendo essa Ã¡rea!");
    }

    public void alertarAusenciaPreenchimento() {
        exibidor.exibirAviso("Querida Samantha, atenÃ§Ã£o!", "Antes de clicar em entrar, vocÃª deve escolher um perfil!");
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\ShellController.java
```java
package com.ssqm.portal.controller.controllers;

public abstract class ShellController {}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\VisualizadorDocController.java

```java
package com.ssqm.portal.controller.controllers;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class VisualizadorDocController {
    private final NavegadorTelas navegador;
    private final ExibidorMensagem exibidor;

    public VisualizadorDocController(NavegadorTelas navegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\BoletimController.java

```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class BoletimController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public BoletimController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }

    public void alertarImpossibilidadeOperacao(IllegalStateException e) {
        exibidor.exibirErro("Erro ao tentar realizar uma operaÃ§Ã£o!", "Contate o suporte.", e);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\DiscenteHomeController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\DiscenteShellController.java

```java
package com.ssqm.portal.controller.controllers.discente;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.iointerfaces.SubTelaDiscenteDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class DiscenteShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas navegadorSubTelas;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public DiscenteShellController(NavegadorTelas navegador, NavegadorSubTelas navegadorSubTelas,
                                   NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.navegadorSubTelas = navegadorSubTelas;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo fazer logout, Samantha? \uD83D\uDE14",
                "Gostamos muito de vocÃª em nosso sistema, vocÃª parece legal...")) {
            navegador.voltarTelaAnterior();
        }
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

    // public void cancelarMatriculaProf() {
    // navegadorJanelas.abrirJanela(JanelaDestino.CRIAR_TURMA, true);
    // }

    public void lancarNotas() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_NOTAS, true);
    }

    public void acessarHistorico() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HISTORICO);
    }

    public void acessarHorarios() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.HORARIOS);
    }

    public void acessarMatricula() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.MATRICULA);
    }

    public void acessarPerfil() {
        navegadorSubTelas.mudarSubTelaCentral(SubTelaDiscenteDestino.PERFIL_DISCENTE);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\HistoricoController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\HorariosController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\MatriculaController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\discente\PerfilDiscenteController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\AvisoController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\ConteudoController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\DocenteHomeController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\DocenteShellController.java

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
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas subNavegador;
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public DocenteShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador,
                                  NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.subNavegador = subNavegador;
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }

    public void voltar() {
        if (exibidor.exibirConfirmacao("Deseja mesmo fazer logout, Samantha? \uD83D\uDE14",
                "Gostamos muito de vocÃª em nosso sistema, vocÃª parece legal...")) {
            navegador.voltarTelaAnterior();
        }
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

    public void abrirLanÃ§

    amentoNotas() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_NOTAS, true);
    }

    public void irParaTurmas() {
        subNavegador.mudarSubTelaCentral(SubTelaDocenteDestino.TURMAS);
    }

    public void abrirLanÃ§

    amentoFreq() {
        navegadorJanelas.abrirJanela(JanelaDestino.LANCAMENTO_FREQUENCIA, true);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\LancamentoFrequenciaController.java

```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;

public class LancamentoFrequenciaController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public LancamentoFrequenciaController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\LancamentoNotasController.java

```java
package com.ssqm.portal.controller.controllers.docente;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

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
        exibidor.exibirAviso("Samantha, como que vocÃª chegou aqui?", "Ã‰ sÃ³ para docentes aqui, sabia decisÃ£o em cancelar!!");
        encerrar();
    }

    public void avisarDesvioFuncao() {
        exibidor.exibirAviso("Querida Samantha, isso Ã© um desvio de funÃ§Ã£o!", "SÃ³ quem pode lanÃ§ar notas sÃ£o docentes, e vocÃª nÃ£o Ã© uma...");
        encerrar();
    }

    public void avisarDocenteAusenciaPreenchimento() {
        exibidor.exibirInfo("CarÃ­ssimo(a) docente, deseja mesmo sair sem alterar nada?", "Para isso, basta clicar no botÃ£o \"cancelar\" ao lado.");
    }

    private void encerrar() {
        navegadorJanelas.fecharJanela(JanelaDestino.LANCAMENTO_NOTAS);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\docente\TurmasController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\CadastroDiscenteController.java

```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorJanelas;

public class CadastroDiscenteController {
    private final NavegadorJanelas navegadorJanelas;
    private final ExibidorMensagem exibidor;

    public CadastroDiscenteController(NavegadorJanelas navegadorJanelas, ExibidorMensagem exibidor) {
        this.navegadorJanelas = navegadorJanelas;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\CalendarioAcademicoController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\CriarTurmaController.java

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
        exibidor.exibirAviso("Preencha o campo primeiro!", "Isso Ã© necessÃ¡rio para sabermos quem desmatricular...");
    }

    public boolean validarDesmatricula(String texto) {
        if (texto.trim().equalsIgnoreCase("Abano") || texto.trim().equalsIgnoreCase("Aleque")) {
            return true;
        }

        return false;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\GestaoCursosController.java

```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoCursosController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public GestaoCursosController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\GestaoDiscentesController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\GestaoDocentesController.java

```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;

public class GestaoDocentesController {
    private final NavegadorSubTelas navegadorSubTelas;
    private final ExibidorMensagem exibidor;

    public GestaoDocentesController(NavegadorSubTelas navegadorSubTelas, ExibidorMensagem exibidor) {
        this.navegadorSubTelas = navegadorSubTelas;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\OfertaTurmasController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\ProtocoloController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\RelatoriosController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\TAEHomeController.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\controllers\tae\TAEShellController.java

```java
package com.ssqm.portal.controller.controllers.tae;

import com.ssqm.portal.controller.controllers.ShellController;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;

public class TAEShellController extends ShellController {
    private final NavegadorTelas navegador;
    private final NavegadorSubTelas subNavegador;
    private final ExibidorMensagem exibidor;

    public TAEShellController(NavegadorTelas navegador, NavegadorSubTelas subNavegador, ExibidorMensagem exibidor) {
        this.navegador = navegador;
        this.subNavegador = subNavegador;
        this.exibidor = exibidor;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\ComplexidadeJanela.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum ComplexidadeJanela {
    SIMPLES, INTERMEDIARIO, COMPLEXO
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\JanelaDestino.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum JanelaDestino implements IoInterface {
    SELECIONAR_PERFIL(ComplexidadeJanela.SIMPLES),
    CADASTRO_DISCENTE(ComplexidadeJanela.INTERMEDIARIO),
    CRIAR_TURMA(ComplexidadeJanela.INTERMEDIARIO),
    LANCAMENTO_NOTAS(ComplexidadeJanela.COMPLEXO),
    LANCAMENTO_FREQUENCIA(ComplexidadeJanela.COMPLEXO);

    private final ComplexidadeJanela dimensao;

    private JanelaDestino(ComplexidadeJanela dimensao) {
        this.dimensao = dimensao;
    }

    public ComplexidadeJanela getComplexidade() {
        return dimensao;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\SubTelaDiscenteDestino.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaDiscenteDestino implements SubTela {
    DISCENTE_HOME, BOLETIM, HORARIOS, HISTORICO, MATRICULA, PERFIL_DISCENTE;
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\SubTelaDocenteDestino.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaDocenteDestino implements com.ssqm.portal.controller.navigation.iointerfaces.SubTela {
    DOCENTE_HOME, TURMAS, CONTEUDO, AVISOS
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\SubTelaTAEDestino.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum SubTelaTAEDestino implements com.ssqm.portal.controller.navigation.iointerfaces.SubTela {
    TAE_HOME, GESTAO_DISCENTES, GESTAO_DOCENTES, GESTAO_CURSOS,
    OFERTA_TURMAS, PROTOCOLO, CALENDARIO_ACADEMICO, RELATORIOS
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\enums\TelaDestino.java

```java
package com.ssqm.portal.controller.navigation.iointerfaces;

public enum TelaDestino implements IoInterface {
    LOGIN, RECUPERAR_SENHA, VISUALIZADOR_DOC, DISCENTE_SHELL, DOCENTE_SHELL, TAE_SHELL
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\ExibidorMensagem.java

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

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\IoInterface.java

```java
package com.ssqm.portal.controller.navigation.navigators;

public interface IoInterface {
    String name();
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\NavegadorJanelas.java

```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.JanelaDestino;

public interface NavegadorJanelas {
    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai);

    boolean abrirJanela(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro);

    void fecharJanela(JanelaDestino janela);
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\NavegadorSubTelas.java

```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.SubTela;

public interface NavegadorSubTelas {
    boolean mudarSubTelaCentral(SubTela destino);

    boolean mudarSubTelaCentral(SubTela destino, ParametroNavegacao parametro);
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\NavegadorTelas.java

```java
package com.ssqm.portal.controller.navigation.navigators;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;

public interface NavegadorTelas {
    boolean irParaTela(TelaDestino destino);

    boolean irParaTela(TelaDestino destino, ParametroNavegacao parametro);

    boolean voltarTelaAnterior();

    boolean temTelaAnterior();

    void reiniciarHistoricoTelas(TelaDestino destino);
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\ParametroNavegacao.java

```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ParametroNavegacao {
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\ReceptorParametro.java

```java
package com.ssqm.portal.controller.navigation.navigators;

public interface ReceptorParametro {
    void receberParametro(ParametroNavegacao parametro);
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\interfaces\SubTela.java

```java
package com.ssqm.portal.controller.navigation.navigators;


import com.ssqm.portal.controller.navigation.iointerfaces.IoInterface;

public interface SubTela extends IoInterface {
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\navigation\parameters\EditarDiscente.java

```java
package com.ssqm.portal.controller.navigation.parameters;

import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;

public record EditarDiscente() implements ParametroNavegacao {
    // Aguardando a modelagem do model
}

```

## Arquivo: src\main\java\com\ssqm\portal\controller\session\SessaoUsuario.java
```java
package com.ssqm.portal.controller.session;

public class SessaoUsuario {
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\factory\ViewFactory.java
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
            return fornecedor.get(); // Retorna o que estÃ¡ apÃ³s a seta da funÃ§Ã£o lambda.
        }

        try {
            return tipoView.getDeclaredConstructor().newInstance(); // Tenta criar com o construtor padrÃ£o.
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao instanciar a classe View no factory: " + tipoView.getName(), e);
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\RegistradorBorderPaneSubTelas.java
```java
package com.ssqm.portal.view.navigation;

import javafx.scene.layout.BorderPane;

public interface RegistradorBorderPaneSubTelas {
    void registrarBorderPane(BorderPane borderPane);
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\CarregadorImagens.java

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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\ConfiguracaoRotas.java

```java
package com.ssqm.portal.view.navigation.loaders;

public record ConfiguracaoRotas(String caminhoPartindoDeFxmls, String titulo) {
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\ConteudoIo.java

```java
package com.ssqm.portal.view.navigation.loaders;

import javafx.scene.Parent;

public record ConteudoIo(String titulo, Parent root) {
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\InicializadorIo.java

```java
package com.ssqm.portal.view.navigation.loaders;

import com.ssqm.portal.controller.navigation.iointerfaces.IoInterface;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.controller.navigation.navigators.ReceptorParametro;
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
            throw new IOException("Arquivo FXML nÃ£o encontrado no endereÃ§o: " + caminhoCompleto);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(enderecoFXML);
        if (controllerInicializador != null) {
            fxmlLoader.setControllerFactory(controllerInicializador);
        }

        Parent root = fxmlLoader.load();

        if (fxmlLoader.getController() == null) {
            System.err.println("\nAVISO: classe view (fxController) nÃ£o encontrada no caminho: " + caminhoCompleto);
        }

        if (parametro != null) {
            if (fxmlLoader.getController() instanceof ReceptorParametro receptor) {
                receptor.receberParametro(parametro);
            } else {
                throw new IllegalArgumentException("A tela " + destino.name() + " nÃ£o aceita parametros (nÃ£o implementa ReceptorParametro).");
            }
        }

        return new ConteudoIo(config.titulo(), root);
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\PastaFXMLS.java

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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\loader\Roteador.java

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
                parRoteador(JanelaDestino.CADASTRO_DISCENTE, "Cadastro Aluno", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.CRIAR_TURMA, "Criar Turma", PastaFXMLS.TAE),
                parRoteador(JanelaDestino.LANCAMENTO_FREQUENCIA, "Lancar Frequencia", PastaFXMLS.DOCENTE),
                parRoteador(JanelaDestino.LANCAMENTO_NOTAS, "Lancar Notas", PastaFXMLS.DOCENTE)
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
        for (SubTela s : subTelas) {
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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\Cena.java

```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import javafx.scene.Scene;

public record Cena(TelaDestino tela, Scene scene, String titulo) {
}
```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\DimensaoModal.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\GerenciadorAlerts.java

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
        ButtonType btnConfirmar = gerarAlert(Alert.AlertType.CONFIRMATION, "CONFIRMAÃ‡ÃƒO", cabecalho, conteudo).showAndWait().orElse(ButtonType.CANCEL);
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
        StringWriter sw = new StringWriter(); // Para capturar o texto da exceÃ§Ã£o em vez de disparÃ¡-la no terminal.
        try (PrintWriter writer = new PrintWriter(sw)) {
            excecao.printStackTrace(writer);
        }

        TextArea txaErro = new TextArea(sw.toString());
        txaErro.setEditable(false);
        txaErro.setPrefRowCount(12);

        // As linhas abaixo sÃ£o para que o erro ocupe o espaÃ§o disponÃ­vel.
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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\GerenciadorCenas.java

```java
package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.iointerfaces.TelaDestino;
import com.ssqm.portal.controller.navigation.navigators.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.navigators.NavegadorTelas;
import com.ssqm.portal.controller.navigation.navigators.ParametroNavegacao;
import com.ssqm.portal.view.navigation.loaders.ConteudoIo;
import com.ssqm.portal.view.navigation.loaders.InicializadorIo;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorCenas implements NavegadorTelas {
    private Deque<Cena> pilhaCenas = new ArrayDeque<>();
    private final InicializadorIo inicializador;
    private final ExibidorMensagem exibidor;

    private Stage primaryStage;
    private int inicialWidth, inicialHeight;

    public GerenciadorCenas(ExibidorMensagem exibidor, InicializadorIo inicializador, Stage primaryStage, int width, int height, int minWidth, int minHeight) {
        this.inicializador = inicializador;
        this.exibidor = exibidor;
        configurarPrimaryStage(primaryStage, width, height, minWidth, minHeight);
    }

    private void configurarPrimaryStage(Stage primaryStage, int width, int height, int minWidth, int minHeight) throws IllegalArgumentException {
        if (primaryStage == null) {
            throw new IllegalArgumentException("O stage principal deve ser uma instÃ¢ncia.");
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
                throw new IllegalStateException("Cena anterior nÃ£o vÃ¡lida.");
            }

            aplicarCena(cenaAnterior.scene(), cenaAnterior.titulo());
            return true;

        } catch (IllegalStateException e) {
            pilhaCenas.push(cenaAtual); // Se a operaÃ§Ã£o deu errado, volte a tela que estava antes
            String preenchimento = (cenaAnterior == null) ? " " : ": " + cenaAnterior.titulo();
            exibidor.exibirErro("Nao foi possivel voltar a tela" + preenchimento, "Contate o suporte para solucionar.", e);
        }

        return false;
    }

    @Override
    public void reiniciarHistoricoTelas(TelaDestino destino) {
        Deque<Cena> pilhaReserva = new ArrayDeque<>(pilhaCenas);
        pilhaCenas.clear();
        if (irParaTela(destino)) {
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
            return true; // ProteÃ§Ã£o contra duplo clique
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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\GerenciadorPalcos.java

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

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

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
        if (palco != null) {
            palco.close();
        }
    }

    private DimensaoModal tradutorModal(JanelaDestino destino) {
        return switch (destino.getComplexidade()) {
            case SIMPLES -> DimensaoModal.SIMPLES;
            case INTERMEDIARIO -> DimensaoModal.INTERMEDIARIO;
            case COMPLEXO -> DimensaoModal.COMPLEXO;
        };
    }

    private boolean configurarJanelaIO(JanelaDestino destino, boolean bloquearJanelaPai, ParametroNavegacao parametro) {
        Stage palcoExistente = palcosPorJanela.get(destino);
        if (palcoExistente != null) {
            if (parametro != null) {
                exibidor.exibirAviso("Janela jÃ¡ aberta", "Feche a janela para abrir com outros dados.");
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

            novoStage.setOnHidden(event -> palcosPorJanela.remove(destino));
            novoStage.show();

            palcosPorJanela.put(destino, novoStage);
            return true;

        } catch (IOException e) {
            exibidor.exibirErro("NÃ£o foi possÃ­vel abrir a janela: " + destino.name(), "Contate o suporte.", e);
        } catch (Exception e) {
            exibidor.exibirErro("Erro ao tentar criar a janela: " + destino.name(), "Contate o suporte.", e);
        }

        return false;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\GerenciadorSubBorderPane.java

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

## Arquivo: src\main\java\com\ssqm\portal\view\navigation\managers\JanelaEmUso.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\LoginView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.LoginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class LoginView {
    private final LoginController controller;

    @FXML private Label welcomeText;

    public LoginView(LoginController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {

    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.fazerLogin();
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\RecuperarSenhaView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.RecuperarSenhaController;

public class RecuperarSenhaView {
    private final RecuperarSenhaController controller;

    public RecuperarSenhaView(RecuperarSenhaController controller) {
        this.controller = controller;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\SelecionarPerfilView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.SelecionarPerfilController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.HashSet;
import java.util.Set;

public class SelecionarPerfilView {

    private final SelecionarPerfilController controller;
    private final Set<Button> botoesSelecionados = new HashSet<>();

    public SelecionarPerfilView(SelecionarPerfilController controller) {
        this.controller = controller;
    }

    @FXML
    void onCancelarButtonClick(ActionEvent event) {
        controller.encerrar();
    }

    @FXML
    void OnEntrarButtonClick(ActionEvent event) {
        controller.entrarDiscente();
    }

    @FXML
    public void initialize() {
    }

    @FXML
    private void onPerfilButtonClick(ActionEvent event) {
        Button botaoClicado = (Button) event.getSource();

        if (botoesSelecionados.contains(botaoClicado)) {
            aplicarEstilo(botaoClicado, false);
            botoesSelecionados.remove(botaoClicado);
        } else {
            aplicarEstilo(botaoClicado, true);
            botoesSelecionados.add(botaoClicado);
        }
    }

    private void aplicarEstilo(Button botao, boolean selecionado) {
        String corFundo = selecionado ? "#555555" : "#eaeaea";
        String corTextoEIcone = selecionado ? "dodgerblue" : "#000000";

        // 1. Pinta apenas o fundo e a letra do botÃ£o clicado
        botao.setStyle(String.format(
            "-fx-background-color: %s; -fx-text-fill: %s; -fx-background-radius: 8;",
            corFundo, corTextoEIcone
        ));

        // 2. Se o FontIcon estiver dentro da propriedade graphic do Button
        if (botao.getGraphic() instanceof FontIcon iconeGraphic) {
            iconeGraphic.setIconColor(Color.web(corTextoEIcone));
        }
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\view\views\ShellView.java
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
        if (botoesMenu != null) {
       // Para desmarcar todos os botÃµes da lista:
            for (Button btn : botoesMenu) {
                btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #f0f0eb;");
                if (btn.getParent() instanceof HBox hbox && hbox.getChildren().get(0) instanceof FontIcon icone) {
                    icone.setIconColor(Color.web("#f0f0eb"));
                    }
            }
        }
            // Para destacar o texto e o Ã­cone do botÃ£o selecionado em azul:
            botaoClicado.setStyle("-fx-background-color: transparent; -fx-text-fill: dodgerblue;");
            if (botaoClicado.getParent() instanceof HBox hbox && hbox.getChildren().get(0) instanceof FontIcon icone) {
                icone.setIconColor(Color.DODGERBLUE);
            }
        return true;
       
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\VisualizadorDocView.java
```java
package com.ssqm.portal.view.views;

import com.ssqm.portal.controller.controllers.VisualizadorDocController;

public class VisualizadorDocView {
    private final VisualizadorDocController controller;

    public VisualizadorDocView(VisualizadorDocController controller) {
        this.controller = controller;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\BoletimView.java

```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.BoletimController;
import com.ssqm.portal.view.navigation.loaders.CarregadorImagens;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class BoletimView {
    private final BoletimController controller;

    @FXML
    private ImageView imgComico;
    @FXML
    private Label lbMensagemSingela;

    public BoletimView(BoletimController controller) {
        this.controller = controller;
    }

    public void OnPrintButtonClick() {
        try {
            Image print = CarregadorImagens.carregar("imagemComica.png");
            imgComico.setImage(print);
            lbMensagemSingela.setText("\"Devo tanto ao banco que se chamar alguÃ©m de meu bem o banco toma\"");

        } catch (IllegalStateException e) {
            controller.alertarImpossibilidadeOperacao(e);
        }
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\DiscenteHomeView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\DiscenteShellView.java
```java
package com.ssqm.portal.view.views.discente;

import com.ssqm.portal.controller.controllers.discente.DiscenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.util.List;

public class DiscenteShellView extends ShellView {
    private final DiscenteShellController controller;

    @FXML
    private Button btnHome;
    @FXML
    private Button btnBoletim;
    @FXML
    private Button btnHorarios;
    @FXML
    private Button btnHistorico;
    @FXML
    private Button btnMatricula;
    @FXML 
    private Button btnSair;
    @FXML 
    private Button btnPerfil;

    @FXML
    private BorderPane bpaneShellDiscente;

    public DiscenteShellView(DiscenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }

    @FXML
    public void OnSairButtonClick(ActionEvent event) {
        if(selecionarBotaoMenu(btnSair)){ 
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
        configurarShell(bpaneShellDiscente, List.of(btnHome, btnBoletim, btnHorarios, btnHistorico, btnMatricula,btnSair,btnPerfil));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }
}
```

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\HistoricoView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\HorariosView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\MatriculaView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\discente\PerfilDiscenteView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\AvisoView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\ConteudoView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\DocenteHomeView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\DocenteShellView.java
```java
package com.ssqm.portal.view.views.docente;

import java.util.List;

import com.ssqm.portal.controller.controllers.docente.DocenteShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class DocenteShellView extends ShellView {
    private final DocenteShellController controller;

    @FXML
    private Button btnHome;
    // @FXML
    // private Button avisos;
    @FXML
    private Button btnConteudo;
    @FXML
    private Button btnLancamentoFreq;
    @FXML
    private Button btnLancamentoNotas;
    @FXML
    private Button btnTurmas;
    @FXML
    private Button btnSair;

    @FXML
    private BorderPane bpaneShellDocente;

    public DocenteShellView(DocenteShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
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
            controller.abrirLanÃ§amentoNotas();
        }
    }

    @FXML
    public void OnLancamentoFreqButtonClick() {
        if (selecionarBotaoMenu(btnLancamentoFreq)) {
            controller.abrirLanÃ§amentoFreq();
        }
    }

    @FXML
    public void OnConteudoButtonClick() {
        if (selecionarBotaoMenu(btnConteudo)) {
            controller.irParaConteudo();
        }
    }

    @FXML
    private void initialize() {
        configurarShell(bpaneShellDocente,
                List.of(btnHome, btnTurmas, btnLancamentoNotas, btnLancamentoFreq, btnConteudo, btnSair));
        selecionarBotaoMenu(btnHome);
        controller.telaInicial();
    }

}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\LancamentoFrequenciaView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoFrequenciaController;

public class LancamentoFrequenciaView {
    private final LancamentoFrequenciaController controller;

    public LancamentoFrequenciaView(LancamentoFrequenciaController controller) {
        this.controller = controller;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\LancamentoNotasView.java
```java
package com.ssqm.portal.view.views.docente;

import com.ssqm.portal.controller.controllers.docente.LancamentoNotasController;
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
import javafx.util.converter.DefaultStringConverter;
import javafx.util.converter.DoubleStringConverter;

import java.util.Arrays;
import java.util.List;

public class LancamentoNotasView {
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
        col1Aluno.setCellValueFactory(cell -> new SimpleStringProperty( ((String) cell.getValue()[0]) ));
        col1Nota1.setCellValueFactory(cell -> new SimpleObjectProperty<>( ((Double)cell.getValue()[1]) ));
        col1Nota2.setCellValueFactory(cell -> new SimpleObjectProperty<>( ((Double)cell.getValue()[2]) ));
        col1Nota3.setCellValueFactory(cell -> new SimpleObjectProperty<>( ((Double)cell.getValue()[3]) ));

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

        coluna.setOnEditCommit(event -> {
            Object[] lin = event.getRowValue();
            lin[indice] = event.getNewValue();
        });
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\docente\TurmasView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\CadastroDiscenteView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.CadastroDiscenteController;

public class CadastroDiscenteView {
    private final CadastroDiscenteController controller;

    public CadastroDiscenteView(CadastroDiscenteController controller) {
        this.controller = controller;
    }
}

```

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\CalendarioAcademicoView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\CriarTurmaView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\GestaoCursosView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\GestaoDiscentesView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\GestaoDocentesView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\OfertaTurmasView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\ProtocoloView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\RelatoriosView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\TAEHomeView.java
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

## Arquivo: src\main\java\com\ssqm\portal\view\views\tae\TAEShellView.java
```java
package com.ssqm.portal.view.views.tae;

import com.ssqm.portal.controller.controllers.tae.TAEShellController;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.views.ShellView;

public class TAEShellView extends ShellView {
    private final TAEShellController controller;

    public TAEShellView(TAEShellController controller, RegistradorBorderPaneSubTelas registrador) {
        super(registrador);
        this.controller = controller;
    }
}

```
