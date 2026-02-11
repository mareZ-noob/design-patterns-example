public class StateBefore {
    public static void main(String[] args) {
        System.out.println("-----Pay Then Ship-----");
        Order order = new Order("ORD-123");
        order.pay();
        order.ship();

        System.out.println("-----Cancel Then Pay-----");
        Order order2 = new Order("ORD-456");
        order2.cancel();
        order2.pay();
    }   
}

class Order {
    private static final int NEW = 0;
    private static final int PAID = 1;
    private static final int SHIPPED = 2;
    private static final int CANCELLED = 3;

    private int state = NEW;
    private String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
        System.out.println("Order created: " + orderId);
    }

    public void pay() {
        if (state == NEW) {
            state = PAID;
            System.out.println("Order " + orderId + " is paid successfully.");
        } else if (state == PAID) {
            System.out.println("Order is already paid.");
        } else if (state == SHIPPED) {
            System.out.println("Cannot pay: Order already shipped.");
        } else if (state == CANCELLED) {
            System.out.println("Cannot pay: Order is cancelled.");
        }
    }

    public void ship() {
        if (state == PAID) {
            state = SHIPPED;
            System.out.println("Order " + orderId + " is being shipped.");
        } else if (state == NEW) {
            System.out.println("Cannot ship: Order not paid yet.");
        } else if (state == SHIPPED) {
            System.out.println("Order is already shipped.");
        } else if (state == CANCELLED) {
            System.out.println("Cannot ship: Order is cancelled.");
        }
    }

    public void cancel() {
        if (state == NEW || state == PAID) {
            state = CANCELLED;
            System.out.println("Order " + orderId + " has been cancelled.");
        } else if (state == SHIPPED) {
            System.out.println("Cannot cancel: Order already shipped.");
        } else if (state == CANCELLED) {
            System.out.println("Order is already cancelled.");
        }
    }
}