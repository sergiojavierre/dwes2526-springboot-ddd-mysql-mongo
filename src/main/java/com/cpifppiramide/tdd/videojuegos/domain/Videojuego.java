package com.cpifppiramide.tdd.videojuegos.domain;

import com.cpifppiramide.tdd.generos.domain.Genero;

public class Videojuego {

    private String nombre;
    private Integer año;
    private String productora;
    private Genero genero;

    public Videojuego(String nombre, Integer año, String productora, Genero genero) {
        this.nombre = nombre;
        this.año = año;
        this.productora = productora;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getAño() {
        return año;
    }

    public String getProductora() {
        return productora;
    }

    public Genero getGenero() {
        return genero;
    }

    @Override
    public boolean equals(Object obj) {
        Videojuego videojuego = (Videojuego) obj;
        return videojuego.getNombre().equals(this.nombre) && videojuego.getAño().equals(this.año);
    }
}
