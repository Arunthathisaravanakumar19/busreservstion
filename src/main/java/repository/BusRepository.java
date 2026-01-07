package repository;

import config.MongoDBConfig;
import model.Bus;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class BusRepository {

    private MongoCollection<Document> collection;

    public BusRepository() {
        MongoDatabase db = MongoDBConfig.getDatabase();
        collection = db.getCollection("buses");
    }

    public void addBus(Bus bus) {
        System.out.println("DEBUG: Inserting bus into MongoDB");

        Document doc = new Document("busId", bus.getId())
                .append("name", bus.getName())
                .append("source", bus.getSource())
                .append("destination", bus.getDestination())
                .append("seats", bus.getSeats());
        collection.insertOne(doc);
    }

    public List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        for (Document d : collection.find()) {
            buses.add(new Bus(
                    d.getInteger("busId"),
                    d.getString("name"),
                    d.getString("source"),
                    d.getString("destination"),
                    d.getInteger("seats")
            ));
        }
        return buses;
    }

    public Bus getBusById(int busId) {
        Document d = collection.find(new Document("busId", busId)).first();
        if (d == null) return null;

        return new Bus(
                d.getInteger("busId"),
                d.getString("name"),
                d.getString("source"),
                d.getString("destination"),
                d.getInteger("seats")
        );
    }

    public void updateSeats(int busId, int newSeats) {
        collection.updateOne(
                new Document("busId", busId),
                new Document("$set", new Document("seats", newSeats))
        );
    }
}
