package com.cpifppiramide.tdd.videojuegos.domain;

import java.util.List;

public interface VideojuegoRepository {

    public void save(Videojuego videojuego);
    public List<Videojuego> list();
    public void reset();

}
