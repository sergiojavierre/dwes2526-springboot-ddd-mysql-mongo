package com.cpifppiramide.tdd.videojuegos.infrastructure;

import com.cpifppiramide.tdd.context.MySQLDBConnection;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import com.cpifppiramide.tdd.videojuegos.domain.VideojuegoRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoRepositoryMySQL implements VideojuegoRepository {
    @Override
    public void save(Videojuego videojuego) {
        String query = "insert into videojuegos (nombre, año, productora, genero) values (?,?,?,?)";
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            statement.setString(1,videojuego.getNombre());
            statement.setInt(2,videojuego.getAño());
            statement.setString(3, videojuego.getProductora());
            statement.setString(4,videojuego.getGenero().getNombre());
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Videojuego> list() {
        List<Videojuego> videojuegos = new ArrayList<>();
        String query = "select * from videojuegos";
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Videojuego videojuego = new Videojuego(
                    rs.getString("nombre"),
                    rs.getInt("año"),
                    rs.getString("productora"),
                    new Genero(rs.getString("genero"))
                );
                videojuegos.add(videojuego);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return videojuegos;
    }

    @Override
    public void reset() {
        String query = "delete from videojuegos";
        try {
            PreparedStatement statement = MySQLDBConnection.getInstance().prepareStatement(query);
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
