package br.com.tabelafipe.desafio.Services;

import java.util.List;

public interface iConverteDados {
    public <T> T desserializar(String json,Class<T> classe);
    public<T> List obterLista(String json, Class<T> classe);
}
