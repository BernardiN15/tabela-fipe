package br.com.tabelafipe.desafio.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosCarro(@JsonAlias("price") String preco,@JsonAlias("brand") String marca
        ,@JsonAlias("model") String modelo,@JsonAlias("modelYear") int ano,@JsonAlias("fuel") String combustivel) {
}
