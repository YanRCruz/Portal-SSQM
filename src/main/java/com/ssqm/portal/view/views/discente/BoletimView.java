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
