package com.ssqm.portal.util;

import javafx.scene.Scene;

public record Cena(String caminhoFXML, String nomeTela, Scene scene, Object controller) {}