package com.cpifppiramide.tdd.generos.domain;

import java.util.List;

public interface GeneroRepository {

    public void reset();
    public void save(Genero genero);
    public List<Genero> list();

}
