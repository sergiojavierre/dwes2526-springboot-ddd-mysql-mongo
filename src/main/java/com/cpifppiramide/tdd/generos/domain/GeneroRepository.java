package com.cpifppiramide.tdd.generos.domain;

import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;

import java.util.List;

public interface GeneroRepository {

    public void reset();
    public Genero save(Genero genero);
    public void add(Videojuego videojuego);
    public List<Genero> list();

}
