package com.exercise.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Objects;

@RestController
public class FipeController {

    private final RestClient client = RestClient.create("https://parallelum.com.br/fipe/api/v1/carros");

    public Marca getMarcaByName (String name) {
        Marca[] marcas = client.get().uri("/marcas").retrieve().body(Marca[].class);

        assert marcas != null;
        for (Marca marca : marcas) {
            if (Objects.equals(marca.getNome(), name)) {
                return marca;
            }
        }
        return null;
    }

    public Modelo getModeloByName (String marcaId, String name) {
        ModelosResponse modelosResponses = client.get().uri("/marcas/" + marcaId + "/modelos").retrieve().body(ModelosResponse.class);

        assert modelosResponses != null;
        Modelo[] modelos = modelosResponses.getModelos();

        assert modelos != null;
        for (Modelo modelo : modelos) {
            if (Objects.equals(modelo.getNome(), name)) {
                return modelo;
            }
        }
        return null;
    }

    public Ano getAnoByName (String marcaId, String modeloId, String name) {
        Ano[] anos =  client.get().uri("/marcas/" + marcaId + "/modelos/" + modeloId + "/anos").retrieve().body(Ano[].class);

        assert anos != null;
        for (Ano ano : anos) {
            if (Objects.equals(ano.getNome(), name)) {
                return ano;
            }
        }
        return null;
    }

    @PostMapping("/fipe-valor")
    public FipeValor getFipeValue (
            @RequestBody Fipe fipe
    ) {
        Marca marca = getMarcaByName(fipe.getMarca());
        Modelo modelo = getModeloByName(marca.getCodigo(), fipe.getModelo());
        Ano ano = getAnoByName(marca.getCodigo(), modelo.getCodigo(), fipe.getAno());

        return client.get().uri("/marcas/" + marca.getCodigo() + "/modelos/" + modelo.getCodigo() + "/anos/" + ano.getCodigo()).retrieve().body(FipeValor.class);
    }
}
