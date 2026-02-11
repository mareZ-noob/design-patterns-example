public class StrategyBefore {
    public static void main(String[] args) {
        System.out.println("-----Processing credit card payment-----");
        ShoppingCart cart1 = new ShoppingCart(100.0);
        cart1.pay("CREDIT_CARD", "1234-5678-9012-3456");
        
        System.out.println("-----Processing PayPal payment-----");
        ShoppingCart cart2 = new ShoppingCart(200.0);
        cart2.pay("PAYPAL", "user@email.com");
        
        System.out.println("-----Processing Bitcoin payment-----");
        ShoppingCart cart3 = new ShoppingCart(300.0);
        cart3.pay("BITCOIN", "1A2B3C4D5E6F");
    }
}

class ShoppingCart {
    private double totalAmount;
    
    public ShoppingCart(double amount) {
        this.totalAmount = amount;
    }
    
    // Method phức tạp với nhiều if-else
    public void pay(String paymentMethod, String details) {
        if (paymentMethod.equals("CREDIT_CARD")) {
            // Logic thanh toán bằng credit card
            String cardNumber = details;
            
            System.out.println("Card: " + cardNumber);
            System.out.println("Amount: $" + totalAmount);
        } else if (paymentMethod.equals("PAYPAL")) {
            // Logic thanh toán bằng PayPal
            String email = details;
            
            System.out.println("Email: " + email);
            System.out.println("Amount: $" + totalAmount);
        } else if (paymentMethod.equals("BITCOIN")) {
            // Logic thanh toán bằng Bitcoin
            String walletAddress = details;
            
            System.out.println("Wallet: " + walletAddress);
            System.out.println("Amount: $" + totalAmount);
        } else {
            System.out.println("Invalid payment method!");
        }
        
        // Vi phạm Open/Closed: thêm payment method mới phải sửa code này
        // Vi phạm Single Responsibility: ShoppingCart biết quá nhiều về payment
    }
}
