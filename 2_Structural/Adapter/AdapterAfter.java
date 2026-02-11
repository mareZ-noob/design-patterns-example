import java.math.BigDecimal;
import java.util.Random;

public class AdapterAfter {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        // Process with New Interface
        NewPaymentProcessor newPaymentProcessor = new NewBank();
        paymentService.executePayment(newPaymentProcessor, "TCB-123456", BigDecimal.valueOf(100));

        System.out.println("-----Adapter-----");

        // Adapt with Old Interface
        OldPaymentProcessor oldPaymentProcessor = new Bank();
        paymentService.executePayment(new BankAdapter(oldPaymentProcessor),"TCB-123456", BigDecimal.valueOf(123));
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

class BankAdapter implements NewPaymentProcessor {
    private OldPaymentProcessor oldPaymentProcessor;

    public BankAdapter(OldPaymentProcessor oldPaymentProcessor) {
        this.oldPaymentProcessor = oldPaymentProcessor;
    }

    @Override
    public void process(String card, BigDecimal amount) {
        int userId = new Random().nextInt(10);
        oldPaymentProcessor.process(String.valueOf(userId), card, amount.toString());
        System.out.println(String.format("Process with Adapter Processor (Card: %s, Amount: %s)", card, amount));
    }
}

class PaymentService {
    public void executePayment(NewPaymentProcessor processor, 
                              String card, BigDecimal amount) {
        processor.process(card, amount);
    }
}
