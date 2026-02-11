public class SingletonBefore {
    public static void main(String[] args) {
        UserService userService = new UserService();
        ProductService productService = new ProductService();
        
        System.out.println("-----First attemp-----");
        userService.getUsers();
        productService.getProducts();
        
        System.out.println("-----Second attemp-----");
        userService.getUsers();
        productService.getProducts();

        System.out.println("Number Of Connection: " + DatabaseConnection.getNumberOfConnection());
    }
}

class DatabaseConnection {
    private String connectionString;
    private static int numberOfConnection;

    static {
        numberOfConnection = 0;
    }

    public DatabaseConnection() {
        System.out.println("Creating new database connection");
        numberOfConnection++;
    }

    public static int getNumberOfConnection() {
        return numberOfConnection;
    }

    public void executeQuery(String query) {
        System.out.println("Executing: " + query);
    }
    
    public void close() {
        System.out.println("Closing connection");
    }
}

class UserService {
    public void getUsers() {
        DatabaseConnection db = new DatabaseConnection();
        db.executeQuery("SELECT * FROM users");
        db.close();
    }
}

class ProductService {
    public void getProducts() {
        DatabaseConnection db = new DatabaseConnection();
        db.executeQuery("SELECT * FROM products");
        db.close();
    }
}