import java.math.BigDecimal;

public class AdapterBefore {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        NewPaymentProcessor newPaymentProcessor = new NewBank();
        service.executePayment(newPaymentProcessor, "TCB-123456", BigDecimal.valueOf(10000));

        // Can not do this
        // service.executePayment(oldPaymentProcessor, "TCB-123456", BigDecimal.valueOf(10000));

        OldPaymentProcessor oldPaymentProcessor = new Bank();
        oldPaymentProcessor.process("123456", "TCB-123456", "10000");

        // Để tương thích, ta cần tạo ra 1 Adapter cũng phải implements NewPaymentProcessor
        // đồng thời chứa Interface/Class cũ (Composition). Ví dụ: Legacy Code, Old Interface, Third-party API
    }
}

// Old, Legacy Interface, Third-party API
@FunctionalInterface
interface OldPaymentProcessor {
    void process(String userId, String card, String amount);
}

class Bank implements OldPaymentProcessor {

    @Override
    public void process(String userId, String card, String amount) {
        System.out.println(String.format("Process with Old Processor (User: %s, Card: %s, Amount: %s)", 
                            userId, card, amount));
    }
}

// New Interface
@FunctionalInterface
interface NewPaymentProcessor {
    void process(String card, BigDecimal amount);
}

class NewBank implements NewPaymentProcessor {

    @Override
    public void process(String card, BigDecimal amount) {
        System.out.println(String.format("Process with New Processor (Card: %s, Amount: %s)", 
                            card, amount));
    }
}

class PaymentService {
    public void executePayment(NewPaymentProcessor processor, 
                              String cardNumber, BigDecimal amount) {
        processor.process(cardNumber, amount);
    }
}
