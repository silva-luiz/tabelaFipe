package br.com.luiz.tabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VehicleInfo(@JsonAlias("TipoVeiculo") String type,
                          @JsonAlias("Valor") String value,
                          @JsonAlias("Marca") String brand,
                          @JsonAlias("Modelo") String model,
                          @JsonAlias("SiglaCombustivel") String fuel) {

}
