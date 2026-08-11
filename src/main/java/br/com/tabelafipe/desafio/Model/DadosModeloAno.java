package br.com.tabelafipe.desafio.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosModeloAno(@JsonAlias("code") String codigo,@JsonAlias("name") String nome) {
}
