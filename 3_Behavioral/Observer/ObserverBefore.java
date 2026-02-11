public class ObserverBefore {
    public static void main(String[] args) {
        Product product = new Product("Gold", 692.0);
        
        System.out.println("-----Changing price-----");
        product.setPrice(700.0);
    }   
}

// Email notification service
class EmailService {
    public void sendEmail(String productName, double price) {
        System.out.println("EMAIL: " + productName + " is now $" + price);
    }
}

// SMS notification service
class SMSService {
    public void sendSMS(String productName, double price) {
        System.out.println("SMS: " + productName + " is now $" + price);
    }
}

// Mobile app notification service
class MobileAppService {
    public void pushNotification(String productName, double price) {
        System.out.println("PUSH: " + productName + " is now $" + price);
    }
}

class Product {
    private String name;
    private double price;
    private EmailService emailService;
    private SMSService smsService;
    private MobileAppService mobileService;
    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.emailService = new EmailService();
        this.smsService = new SMSService();
        this.mobileService = new MobileAppService();
    }
    
    public void setPrice(double price) {
        this.price = price;
        
        // Phải biết và manually gọi tất cả services
        emailService.sendEmail(name, price);
        smsService.sendSMS(name, price);
        mobileService.pushNotification(name, price);
        
        // Thêm notification channel mới phải sửa code này
        // Không thể bật/tắt notification theo user preference
    }
}
