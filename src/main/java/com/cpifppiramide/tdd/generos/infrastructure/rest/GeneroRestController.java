package com.cpifppiramide.tdd.generos.infrastructure.rest;

import com.cpifppiramide.tdd.generos.application.GeneroUseCases;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMongoDB;
import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMySQL;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GeneroRestController {

    private GeneroUseCases generoUseCases;

    public GeneroRestController(){
        this.generoUseCases = new GeneroUseCases(new GeneroRepositoryMongoDB());
    }

    @GetMapping("/api/generos")
    List<Genero> list(){
        return this.generoUseCases.list();
    }

    @PostMapping("/api/generos")
    Genero add(@RequestBody Genero genero){
        return this.generoUseCases.save(genero);
    }
}
