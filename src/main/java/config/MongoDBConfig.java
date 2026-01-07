package config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConfig {

    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "bus_ticket_db";

    private static MongoDatabase database;

    static {
        MongoClient client = MongoClients.create(URI);
        database = client.getDatabase(DB_NAME);
    }

    public static MongoDatabase getDatabase() {
        return database;
    }
}
