package com.ssqm.portal.view.navigation.managers;

import com.ssqm.portal.controller.navigation.enums.TelaDestino;
import javafx.scene.Scene;

public record Cena(TelaDestino tela, Scene scene, String titulo) {}