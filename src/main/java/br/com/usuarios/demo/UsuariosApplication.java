package br.com.usuarios.demo;

import br.com.usuarios.demo.modelo.Usuario;
import br.com.usuarios.demo.servicos.Converter;
import br.com.usuarios.demo.servicos.ConverterDados;
import br.com.usuarios.demo.servicos.Requisicao;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UsuariosApplication implements CommandLineRunner {

	public static void main(String[] args) {

        SpringApplication.run(UsuariosApplication.class, args);


	}

    @Override
    public void run(String... args) throws Exception {
        Requisicao requisicao = new Requisicao();
        String json = requisicao.obterDados("https://fakestoreapi.com/products/2");

        ConverterDados converter = new ConverterDados();
        Usuario r = converter.convert(json, Usuario.class);
        System.out.println(json);
    }
}
