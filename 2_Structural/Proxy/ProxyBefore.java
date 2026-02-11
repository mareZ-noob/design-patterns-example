public class ProxyBefore {
    public static void main(String[] args) {
        User regularUser = new User("JohnDoe", "USER");
        User adminUser = new User("SuperAdmin", "ADMIN");

        System.out.println("-----Creating document-----");
        Document doc = new Document("Report");
        
        System.out.println("-----Regular User tries to access-----");
        doc.showImage(1, regularUser);
        // Bị từ chối nhưng ảnh đã lỡ load vào RAM rồi
        
        System.out.println("-----Admin User tries to access-----");
        doc.showImage(1, adminUser);
    }
}

class User {
    private String username;
    private String role; // "ADMIN" or "USER"

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }
}

class Image {
    private String filename;
    
    public Image(String filename) {
        this.filename = filename;
        loadFromDisk();
    }
    
    private void loadFromDisk() {
        System.out.println("Loading image from disk: " + filename);
    }
    
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}

class Document {
    private String title;
    private Image image1;
    private Image image2;
    private Image image3;
    
    public Document(String title) {
        this.title = title;
        this.image1 = new Image("image1.jpg");
        this.image2 = new Image("image2.jpg");
        this.image3 = new Image("image3.jpg");

        // Có thể lâu
        // Việc khởi tạo có thể tốn tài nguyên
        // Proxy sinh ra để thêm Lazy Initilization
    }
    
    public void showImage(int number, User user) {
        System.out.println("Document: " + title);
        
        // Check Role
        if (!"ADMIN".equals(user.getRole())) {
            System.out.println("Access Denied: User " + user.getUsername() + " does not have permission to view images.");
            return;
        }

        if (number == 1) image1.display();
        else if (number == 2) image2.display();
        else if (number == 3) image3.display();
    }
}
