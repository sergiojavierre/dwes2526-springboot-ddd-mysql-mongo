package com.cpifppiramide.tdd.generos.application;

import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.domain.GeneroRepository;

import java.util.List;

public class GeneroUseCases {

    private GeneroRepository generoRepository;

    public GeneroUseCases(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    public void reset(){
        this.generoRepository.reset();
    }

    public Genero save(Genero genero){
        return this.generoRepository.save(genero);
    }

    public List<Genero> list(){
        return this.generoRepository.list();
    }
}
