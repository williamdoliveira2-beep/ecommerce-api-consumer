package br.com.usuarios.demo.servicos;

public interface Converter {
    <T> T convert(String json, Class<T> classe);
}
