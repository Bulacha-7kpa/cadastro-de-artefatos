package com.ph.Grimorio.domain.enums;

public enum NivelRisco {

    BAIXO(1),
    MODERADO(3),
    ALTO(4);

    private final int nivel;

    NivelRisco(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }

}
