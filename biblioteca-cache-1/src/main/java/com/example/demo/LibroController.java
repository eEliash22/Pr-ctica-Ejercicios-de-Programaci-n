package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/catalogo")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/{id}")
    public Libro obtenerLibro(@PathVariable Long id) {
        return libroService.obtenerLibroPorId(id);
    }
}
