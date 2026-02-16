package br.com.usuarios.demo.servicos;

import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class ConverterDados implements Converter {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T convert(String json, Class<T> classe) {
        return objectMapper.readValue(json, classe);

    }
}
