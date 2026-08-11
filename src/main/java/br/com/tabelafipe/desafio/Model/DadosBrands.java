package br.com.tabelafipe.desafio.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosBrands(@JsonAlias("code") int codigo, @JsonAlias("name") String marcas) {
}
