public class StrategyAfter {
    public static void main(String[] args) {
        System.out.println("-----Processing credit card payment-----");
        ShoppingCart cart1 = new ShoppingCart(100.0);
        cart1.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart1.checkout();
        
        System.out.println("-----Processing PayPal payment-----");
        ShoppingCart cart2 = new ShoppingCart(200.0);
        cart2.setPaymentStrategy(new PayPalPayment("user@email.com"));
        cart2.checkout();
        
        System.out.println("-----Processing Bitcoin payment-----");
        ShoppingCart cart3 = new ShoppingCart(300.0);
        cart3.setPaymentStrategy(new BitcoinPayment("1A2B3C4D5E6F"));
        cart3.checkout();
    }
}

// Strategy interface
interface PaymentStrategy {
    void pay(double amount);
}

// Concrete Strategies
class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("Card: " + cardNumber);
        System.out.println("Amount: $" + amount);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;
    
    public PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("Email: " + email);
        System.out.println("Amount: $" + amount);
    }
}

class BitcoinPayment implements PaymentStrategy {
    private String walletAddress;
    
    public BitcoinPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("Wallet: " + walletAddress);
        System.out.println("Amount: $" + amount);
    }
}

// Context
class ShoppingCart {
    private double totalAmount;
    private PaymentStrategy paymentStrategy;
    
    public ShoppingCart(double amount) {
        this.totalAmount = amount;
    }
    
    // Set payment strategy tại runtime
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    
    public void checkout() {
        if (paymentStrategy == null) {
            System.out.println("Please select a payment method!");
            return;
        }
        paymentStrategy.pay(totalAmount);
    }
}
