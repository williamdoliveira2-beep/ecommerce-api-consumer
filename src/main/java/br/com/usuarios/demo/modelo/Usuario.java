package br.com.usuarios.demo.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Usuario(@JsonAlias("id") String id, @JsonAlias({"name", "title"})String nome, @JsonAlias("price")String email) {
}
