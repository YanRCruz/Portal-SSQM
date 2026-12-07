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
import com.ssqm.portal.controller.navigation.enums.TelaDestino;
import com.ssqm.portal.controller.navigation.interfaces.ExibidorMensagem;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorJanelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorSubTelas;
import com.ssqm.portal.controller.navigation.interfaces.NavegadorTelas;
import com.ssqm.portal.controller.session.SessaoUsuario;
import com.ssqm.portal.dao.DAOs;
import com.ssqm.portal.dao.GerenciadorDados;
import com.ssqm.portal.dao.ModoPersistencia;
import com.ssqm.portal.view.factory.ViewFactory;
import com.ssqm.portal.view.navigation.RegistradorBorderPaneSubTelas;
import com.ssqm.portal.view.navigation.loader.InicializadorIo;
import com.ssqm.portal.view.navigation.loader.Roteador;
import com.ssqm.portal.view.navigation.managers.GerenciadorAlerts;
import com.ssqm.portal.view.navigation.managers.GerenciadorCenas;
import com.ssqm.portal.view.navigation.managers.GerenciadorPalcos;
import com.ssqm.portal.view.navigation.managers.GerenciadorSubBorderPane;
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

import java.io.IOException;

public class Main extends Application {
    boolean erroInicio;
    Exception mensagemErroInicio;
    private DAOs daos;
    private SessaoUsuario sessaoUsuario;

    
    @Override
    public void init() {
        try {
            this.daos = GerenciadorDados.criar(ModoPersistencia.ARQUIVO_CSV);

        } catch (IOException e) {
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
        // O controller abaixo só tem navegadorJanelas para ilustrar como usar o sistema, devendo ser removido depois.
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
