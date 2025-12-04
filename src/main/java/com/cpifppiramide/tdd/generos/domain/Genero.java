package com.cpifppiramide.tdd.generos.domain;

import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;

import java.util.ArrayList;
import java.util.List;

public class Genero {

    private String id;
    private String nombre;
    List<Videojuego> videojuegos;

    public Genero(){
        this.videojuegos = new ArrayList<>();
    }

    public Genero(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.videojuegos = new ArrayList<>();
    }

    public Genero(String nombre) {
        this.id = "";
        this.nombre = nombre;
        this.videojuegos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Videojuego> getVideojuegos() {
        return videojuegos;
    }

    public void setVideojuegos(List<Videojuego> videojuegos) {
        this.videojuegos = videojuegos;
    }

    @Override
    public boolean equals(Object obj) {
        Genero genero = (Genero) obj;
        return genero.getNombre().equals(this.nombre);
    }
}
