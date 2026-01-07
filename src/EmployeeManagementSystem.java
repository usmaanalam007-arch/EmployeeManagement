import java.util.Scanner;
import com.mongodb.client.*;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;

public class EmployeeManagementSystem {

    Scanner sc = new Scanner(System.in);
    MongoCollection<Document> col = MongoDBUtil.collection;

    public static void main(String[] args) {
        new EmployeeManagementSystem().menu();
    }

    void menu() {
        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT (MongoDB) ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Delete Employee");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAll();
                case 3 -> searchById();
                case 4 -> deleteEmployee();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    void addEmployee() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        Document doc = new Document("id", id)
                .append("name", name)
                .append("age", age)
                .append("department", dept)
                .append("salary", salary);

        col.insertOne(doc);
        System.out.println("Employee Added to MongoDB!");
    }

    void viewAll() {
        FindIterable<Document> docs = col.find();

        boolean empty = true;
        for (Document d : docs) {
            empty = false;
            System.out.println(
                    "ID: " + d.getInteger("id") +
                            " | Name: " + d.getString("name") +
                            " | Age: " + d.getInteger("age") +
                            " | Dept: " + d.getString("department") +
                            " | Salary: " + d.getDouble("salary")
            );
        }

        if (empty) {
            System.out.println("No employees found.");
        }
    }

    void searchById() {
        System.out.print("Enter ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        Document d = col.find(eq("id", id)).first();

        if (d != null) {
            System.out.println("Found: " + d.toJson());
        } else {
            System.out.println("Employee not found.");
        }
    }

    void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (col.deleteOne(eq("id", id)).getDeletedCount() > 0) {
            System.out.println("Employee Deleted!");
        } else {
            System.out.println("Employee not found.");
        }
    }
}
