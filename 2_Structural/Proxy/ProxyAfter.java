public class ProxyAfter {
    public static void main(String[] args) {
        User regularUser = new User("JohnDoe", "USER");
        User adminUser = new User("SuperAdmin", "ADMIN");
        
        System.out.println("-----Creating Document-----");
        Document doc = new Document("Report");

        System.out.println("-----Unauthorized access-----");
        doc.showImage(1, regularUser);
        // Chưa load ảnh ngay

        System.out.println("-----Authorized access (First time - Lazy load)-----"); 
        doc.showImage(1, adminUser); 

        System.out.println("-----Authorized access (Second time - Cached)-----"); 
        doc.showImage(1, adminUser);
    }
}

interface ImageInterface {
    void display(User user);
}

class User {
    private String username;
    private String role;

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getRole() { return role; }
    public String getUsername() { return username; }
}

// Real Subject
class RealImage implements ImageInterface {
    private String filename;
    
    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }
    
    private void loadFromDisk() {
        System.out.println("Loading image from disk: " + filename);
    }
    
    @Override
    public void display(User user) {
        System.out.println("Displaying image: " + filename + " (Authorized: " + user.getUsername() + ")");
    }
}

// Proxy
class ImageProxy implements ImageInterface {
    private String filename;
    private RealImage realImage;
    
    public ImageProxy(String filename) {
        this.filename = filename;
    }
    
    @Override
    public void display(User user) {
        // Check Role
        if (!"ADMIN".equals(user.getRole())) {
            System.out.println("ACCESS DENIED: User " + user.getUsername() + " cannot view " + filename);
            return;
        }

        // Lazy loading
        if (realImage == null) {
            realImage = new RealImage(filename);
            // Đến đây khi kiểm tra xong Object mới được tạo
        }
        
        realImage.display(user);
    }
}

class Document {
    private String title;
    private ImageInterface image1;
    private ImageInterface image2;
    
    public Document(String title) {
        this.title = title;
        this.image1 = new ImageProxy("image1.jpg");
        this.image2 = new ImageProxy("Image2.jpg");
        // Ảnh chưa load ngay
    }
    
    public void showImage(int number, User user) {
        System.out.println("Document: " + title);
        if (number == 1) image1.display(user);
        else if (number == 2) image2.display(user);
    }
}