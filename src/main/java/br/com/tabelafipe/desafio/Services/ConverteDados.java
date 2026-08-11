package br.com.tabelafipe.desafio.Services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.util.DoubleSummaryStatistics;
import java.util.List;

public class ConverteDados implements iConverteDados {
    ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T desserializar(String json, Class<T> classe) {
        try {
            return mapper.readValue(json,classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public<T>List obterLista(String json,Class<T> classe) {
        CollectionType lista = mapper.getTypeFactory()
                .constructCollectionType(List.class, classe);
    try {
        return mapper.readValue(json, lista);
    }catch(JsonProcessingException e ){
        throw new RuntimeException(e);
    }
    }
}
