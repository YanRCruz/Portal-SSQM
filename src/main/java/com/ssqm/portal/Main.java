package com.ssqm.portal;

import com.ssqm.portal.controller.controllers.*;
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
import com.ssqm.portal.view.views.*;
import com.ssqm.portal.view.views.discente.*;
import com.ssqm.portal.view.views.docente.*;
import com.ssqm.portal.view.views.tae.*;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    boolean erroInicio = false;
    Exception mensagemErroInicio = null;

    @Override
    public void init(){
        try {
            // Inicialização dos leitores de dados do DAO
        } catch (Exception e) {
            // Como Alert não funciona aqui, avisa para start() não iniciar a aplicação.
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

        inicializarViewsControllers(navegador, subNavegador, navegadorJanelas, mensageiroCentral, subNavegador, factory);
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
                                             ExibidorMensagem exibidor, RegistradorBorderPaneSubTelas registrador, ViewFactory factory) {

        LoginController loginController = new LoginController(navegador, navegadorJanelas, exibidor);
        TrocaSenhaObrigatoriaController trocaSenhaObrigatoriaController = new TrocaSenhaObrigatoriaController(navegador, exibidor);
        RecuperarSenhaController recuperarSenhaController = new RecuperarSenhaController(navegador, exibidor);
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
