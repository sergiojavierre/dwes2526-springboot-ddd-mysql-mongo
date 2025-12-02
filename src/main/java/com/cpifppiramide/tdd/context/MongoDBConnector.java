package com.cpifppiramide.tdd.context;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnector {
    private static MongoDBConnector mongoDBConnector;
    private final MongoClient mongoClient;
    private final MongoDatabase database;

    private MongoDBConnector(){
        this.mongoClient = MongoClients.create("mongodb://admin:admin123@localhost:27017");
        this.database = mongoClient.getDatabase("misjueguecitos");
    }

    public static MongoDatabase getDatabase() {
        if(mongoDBConnector == null){
            mongoDBConnector = new MongoDBConnector();
        }
        return mongoDBConnector.database;
    }
}
