import com.mongodb.client.*;
import org.bson.Document;

class MongoDBUtil {
    static MongoClient client;
    static MongoDatabase database;
    static MongoCollection<Document> collection;

    static {
        client = MongoClients.create("mongodb://localhost:27017");
        database = client.getDatabase("employeeDB");
        collection = database.getCollection("employees");
    }
}

