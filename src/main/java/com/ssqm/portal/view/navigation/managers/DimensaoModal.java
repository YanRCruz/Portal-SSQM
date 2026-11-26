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
