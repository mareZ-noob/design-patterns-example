import java.util.ArrayList;
import java.util.List;

public class ObserverAfter {
    public static void main(String[] args) {
        Product product = new Product("Gold", 692.0);
        
        // User có thể subscribe/unsubscribe theo preference
        Observer emailObserver = new EmailNotificationObserver();
        Observer smsObserver = new SMSNotificationObserver();
        Observer mobileObserver = new MobileAppNotificationObserver();
        Observer loggingObserver = new LoggingObserver();
        
        // Attach observers
        product.attach(emailObserver);
        product.attach(smsObserver);
        product.attach(mobileObserver);
        product.attach(loggingObserver);
        
        System.out.println("-----Changing price-----");
        product.setPrice(700.0);
        
        System.out.println("-----User unsubscribes from SMS-----");
        product.detach(smsObserver);
        
        System.out.println("-----Changing price again-----");
        product.setPrice(710.0);
        
        // Dễ dàng thêm observer mới mà không sửa Product
        // User có thể control notifications
        // Ý tưởng này hay được áp dụng khi code Socket hay Event Listener
    }
}

// Observer interface
interface Observer {
    void update(String productName, double price);
}

// Subject interface
interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}

// Concrete Subject
class Product implements Subject {
    private String name;
    private double price;
    private List<Observer> observers = new ArrayList<>();
    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("Observer attached: " + observer.getClass().getSimpleName());
    }
    
    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println("Observer detached: " + observer.getClass().getSimpleName());
    }
    
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(name, price);
        }
    }
    
    public void setPrice(double price) {
        this.price = price;
        System.out.println("Price changed to $" + price);
        notifyObservers();
    }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
}

// Concrete Observers
class EmailNotificationObserver implements Observer {
    @Override
    public void update(String productName, double price) {
        System.out.println("EMAIL: " + productName + " is now $" + price);
    }
}

class SMSNotificationObserver implements Observer {
    @Override
    public void update(String productName, double price) {
        System.out.println("SMS: " + productName + " is now $" + price);
    }
}

class MobileAppNotificationObserver implements Observer {
    @Override
    public void update(String productName, double price) {
        System.out.println("PUSH: " + productName + " is now $" + price);
    }
}

class LoggingObserver implements Observer {
    @Override
    public void update(String productName, double price) {
        System.out.println("LOG: Price change recorded for " + productName);
    }
}
