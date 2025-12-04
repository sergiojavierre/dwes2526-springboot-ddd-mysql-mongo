package com.cpifppiramide.tdd;

import com.cpifppiramide.tdd.generos.application.GeneroUseCases;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMongoDB;
import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMySQL;
import com.cpifppiramide.tdd.videojuegos.application.VideojuegoUseCases;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import com.cpifppiramide.tdd.videojuegos.infrastructure.VideojuegoRepositoryMySQL;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

@SpringBootTest
public class VideojuegoUseCasesTest {

    private VideojuegoUseCases videojuegoUseCases;

    public VideojuegoUseCasesTest() {
        this.videojuegoUseCases = new VideojuegoUseCases(new VideojuegoRepositoryMySQL(), new GeneroRepositoryMongoDB());
    }

    @BeforeAll
    static void populate(){
        GeneroUseCases generoUseCases = new GeneroUseCases(new GeneroRepositoryMySQL());
        Genero genero = new Genero("Deporte");
        generoUseCases.save(genero);
    }

    @Test
    void saveAndList(){
        Videojuego videojuego = new Videojuego("Fifa 26", 2025, "EA", new Genero("Deporte"));
        this.videojuegoUseCases.save(videojuego);
        List<Videojuego> videojuegos = this.videojuegoUseCases.list();
        assertEquals(1,videojuegos.size());
    }

    @AfterEach
    void reset(){
        this.videojuegoUseCases.reset();
    }
}
