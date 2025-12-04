package com.cpifppiramide.tdd.generos.infrastructure.db;

import com.cpifppiramide.tdd.context.MySQLDBConnection;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.domain.GeneroRepository;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GeneroRepositoryMySQL implements GeneroRepository {

    @Override
    public void reset() {
        String query = "delete from generos";
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Genero save(Genero genero) {
        String query = "insert into generos values (?)";
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            statement.setString(1,genero.getNombre());
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return genero;
    }

    @Override
    public void add(Videojuego videojuego) {
        // no hace falta implementarlo ya que existe la clave foránea en el videojuego que apunta al género
    }

    @Override
    public List<Genero> list() {
        String query = "select * from generos";
        List<Genero> generos = new ArrayList<>();
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                generos.add(new Genero(rs.getString("nombre")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return generos;
    }
}
