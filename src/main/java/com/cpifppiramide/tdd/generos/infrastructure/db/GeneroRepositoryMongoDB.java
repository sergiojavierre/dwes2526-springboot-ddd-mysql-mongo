package com.cpifppiramide.tdd.generos.infrastructure.db;

import com.cpifppiramide.tdd.context.MongoDBConnector;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.domain.GeneroRepository;
import com.cpifppiramide.tdd.videojuegos.domain.Videojuego;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.InsertOneResult;
import org.bson.BsonObjectId;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class GeneroRepositoryMongoDB implements GeneroRepository {

    private final static String collectionName = "generos";

    @Override
    public void reset() {
        MongoDBConnector.getDatabase().getCollection(collectionName).drop();
    }

    @Override
    public Genero save(Genero genero) {
        Document document = new Document();
        document.append("nombre", genero.getNombre());
        InsertOneResult result = MongoDBConnector.getDatabase().getCollection(collectionName).insertOne(document);
        return new Genero(((BsonObjectId)(result.getInsertedId())).getValue().toString(), genero.getNombre());
    }

    @Override
    public void add(Videojuego videojuego) {
        //formo el videojuego que va a ir dentro del array de videojuegos dentro del documento género
        Document document = new Document();
        document.append("nombre", videojuego.getNombre());
        document.append("año", videojuego.getAño());
        //documento dentro de géneros. Creo uno para filtrar
        Document filter = new Document("nombre", videojuego.getGenero().getNombre());
        Document update = new Document("$push",
                new Document("videojuegos", document));
        Document genero = MongoDBConnector.getDatabase().getCollection(collectionName).find(filter).first();
        // Si existe el género, hago el push
        if (genero != null && !genero.isEmpty()) {
            MongoDBConnector.getDatabase()
                    .getCollection(collectionName)
                    .updateOne(filter, update);
        }
    }

    @Override
    public List<Genero> list() {
        MongoCollection<Document> collection = MongoDBConnector.getDatabase().getCollection(collectionName);
        List<Genero> generos = new ArrayList<>();
        FindIterable<Document> iterable = collection.find();
        for (Document document: iterable){
            Genero genero = new Genero(document.getObjectId("_id").toString(),document.getString("nombre"));
            List<Document> videojuegosDocs = document.getList("videojuegos", Document.class);
            if (videojuegosDocs != null) {
                for (Document vdoc : videojuegosDocs) {
                    Videojuego videojuego = new Videojuego(
                            vdoc.getString("nombre"),
                            vdoc.getInteger("año"),
                            null,
                            null
                    );
                    genero.getVideojuegos().add(videojuego);
                }
            }
            generos.add(genero);
        }
        return generos;
    }
}
