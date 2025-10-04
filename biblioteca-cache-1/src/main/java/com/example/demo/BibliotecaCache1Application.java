package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BibliotecaCache1Application implements CommandLineRunner {
    private final LibroRepository libroRepository;

    public BibliotecaCache1Application(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaCache1Application.class, args);
    }

    @Override
    public void run(String... args) {
        libroRepository.save(new Libro(1L, "Don Quijote", "Miguel de Cervantes", 1605));
        libroRepository.save(new Libro(2L, "Cien años de soledad", "Gabriel García Márquez", 1967));
    }
}
