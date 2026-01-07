import com.mongodb.client.MongoClients;

public class test {
    public static void main(String[] args) {
        MongoClients.create("mongodb://localhost:27017");
        System.out.println("MongoDB Connected Successfully!");
    }
}

