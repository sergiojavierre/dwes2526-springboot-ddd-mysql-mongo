package com.cpifppiramide.tdd.generos.domain;

public class Genero {

    private final String nombre;

    public Genero(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        Genero genero = (Genero) obj;
        return genero.getNombre().equals(this.nombre);
    }
}
