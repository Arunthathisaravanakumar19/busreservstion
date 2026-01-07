package repository;

import config.MongoDBConfig;
import model.Booking;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class BookingRepository {

    private MongoCollection<Document> collection;

    public BookingRepository() {
        MongoDatabase db = MongoDBConfig.getDatabase();
        collection = db.getCollection("bookings");
    }

    public void addBooking(Booking booking) {
        Document doc = new Document("bookingId", booking.getBookingId())
                .append("busId", booking.getBusId())
                .append("passenger", booking.getPassengerName())
                .append("seats", booking.getSeats());
        collection.insertOne(doc);
    }
}
