package com.exercise.demo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FipeValor {
    @JsonProperty("Valor")
    private String valor;

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}
