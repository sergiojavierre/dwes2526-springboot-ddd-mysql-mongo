package com.cpifppiramide.tdd.videojuegos.application;

import com.cpifppiramide.tdd.generos.domain.GeneroRepository;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import com.cpifppiramide.tdd.videojuegos.domain.VideojuegoRepository;

import java.util.List;

public class VideojuegoUseCases {

    private final VideojuegoRepository videojuegoRepository;
    private final GeneroRepository generoRepository;

    public VideojuegoUseCases(
            VideojuegoRepository videojuegoRepository,
            GeneroRepository generoRepository
    ) {
        this.videojuegoRepository = videojuegoRepository;
        this.generoRepository = generoRepository;
    }

    public void save(Videojuego videojuego){
        this.videojuegoRepository.save(videojuego);
        this.generoRepository.add(videojuego);
    }
    public List<Videojuego> list(){
        return this.videojuegoRepository.list();
    }

    public void reset(){
        this.videojuegoRepository.reset();
    }

}
