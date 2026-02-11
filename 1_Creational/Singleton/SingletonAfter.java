public class SingletonAfter {
    public static void main(String[] args) {
        UserService userService = new UserService();
        ProductService productService = new ProductService();
        
        System.out.println("-----First attemp-----");
        userService.getUsers();
        productService.getProducts();
        
        System.out.println("-----Second attemp-----");
        userService.getUsers();
        productService.getProducts();

        System.out.println("Number Of Connection: " + DatabaseConnectionBillPugh.getNumberOfConnection());
        
        // Verify same instance
        System.out.println("-----Verification-----");
        DatabaseConnectionBillPugh db1 = DatabaseConnectionBillPugh.getInstance();
        DatabaseConnectionBillPugh db2 = DatabaseConnectionBillPugh.getInstance();
        System.out.println("Same instance? " + (db1 == db2)); // true
    }
}

class DatabaseConnectionLazy {
    private static volatile DatabaseConnectionLazy instance;
    private String connectionString;
    private static int numberOfConnection;

    static {
        numberOfConnection = 0;
    }
    
    private DatabaseConnectionLazy() {
        System.out.println("Creating database connection (lazy)");
    }
    
    // Double-checked locking
    public static DatabaseConnectionLazy getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnectionLazy.class) {
                if (instance == null) {
                    instance = new DatabaseConnectionLazy();
                    numberOfConnection++;
                }
            }
        }
        return instance;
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

class DatabaseConnectionEager {
    // Instance create on Class load
    private static int numberOfConnection;

    static {
        numberOfConnection = 0;
    }

    private static final DatabaseConnectionEager instance = new DatabaseConnectionEager();
    private String connectionString;
    
    
    private DatabaseConnectionEager() {
        numberOfConnection++;
        System.out.println("Creating database connection (eager)");
    }
    
    public static DatabaseConnectionEager getInstance() {
        return instance;
    }

    public void executeQuery(String query) {
        System.out.println("Executing: " + query);
    }

    public static int getNumberOfConnection() {
        return numberOfConnection;
    }
}

class DatabaseConnectionBillPugh {
    private String connectionString;
    private static int numberOfConnection;

    static {
        numberOfConnection = 0;
    }
    
    private DatabaseConnectionBillPugh() {
        System.out.println("Creating database connection (Bill Pugh)");
        this.numberOfConnection++;
    }
    
    // Inner static class
    // Chỉ load khi getInstance() được gọi
    private static class SingletonHelper {
        private static final DatabaseConnectionBillPugh INSTANCE = new DatabaseConnectionBillPugh();
    }
    
    public static DatabaseConnectionBillPugh getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    public void executeQuery(String query) {
        System.out.println("Executing: " + query);
    }

    public static int getNumberOfConnection() {
        return numberOfConnection;
    }
}

class UserService {
    public void getUsers() {
        DatabaseConnectionBillPugh db = DatabaseConnectionBillPugh.getInstance();
        db.executeQuery("SELECT * FROM users");
    }
}

class ProductService {
    public void getProducts() {
        DatabaseConnectionBillPugh db = DatabaseConnectionBillPugh.getInstance();
        db.executeQuery("SELECT * FROM products");
    }
}
