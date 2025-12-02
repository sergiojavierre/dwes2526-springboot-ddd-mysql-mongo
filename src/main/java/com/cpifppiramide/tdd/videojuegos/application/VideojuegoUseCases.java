package com.cpifppiramide.tdd.videojuegos.application;

import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import com.cpifppiramide.tdd.videojuegos.domain.VideojuegoRepository;

import java.util.List;

public class VideojuegoUseCases {

    private VideojuegoRepository videojuegoRepository;

    public VideojuegoUseCases(VideojuegoRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }

    public void save(Videojuego videojuego){
        this.videojuegoRepository.save(videojuego);
    }
    public List<Videojuego> list(){
        return this.videojuegoRepository.list();
    }

    public void reset(){
        this.videojuegoRepository.reset();
    }

}
