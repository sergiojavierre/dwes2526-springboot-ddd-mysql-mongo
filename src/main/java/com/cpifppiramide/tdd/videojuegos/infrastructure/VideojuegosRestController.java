package com.cpifppiramide.tdd.videojuegos.infrastructure;

import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMongoDB;
import com.cpifppiramide.tdd.videojuegos.application.VideojuegoUseCases;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VideojuegosRestController {

    private VideojuegoUseCases videojuegoUseCases;

    public VideojuegosRestController(){
        this.videojuegoUseCases = new VideojuegoUseCases(new VideojuegoRepositoryMySQL(), new GeneroRepositoryMongoDB());
    }

    @GetMapping("/api/videojuegos")
    List<Videojuego> list(){
        return this.videojuegoUseCases.list();
    }

    @PostMapping("/api/videojuegos")
    Videojuego save(@RequestBody Videojuego videojuego){
        this.videojuegoUseCases.save(videojuego);
        return videojuego;
    }
}
