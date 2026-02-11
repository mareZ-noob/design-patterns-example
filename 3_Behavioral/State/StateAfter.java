public class StateAfter {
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

// Context
class Order {
    private OrderState newState;
    private OrderState paidState;
    private OrderState shippedState;
    private OrderState cancelledState;
    
    private OrderState currentState;
    private String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
        
        // Initialize states
        newState = new NewOrderState(this);
        paidState = new PaidOrderState(this);
        shippedState = new ShippedOrderState(this);
        cancelledState = new CancelledOrderState(this);
        
        // Initial state
        this.currentState = newState;
    }

    // Delegate methods to current state
    public void pay() {
        currentState.pay();
    }

    public void ship() {
        currentState.ship();
    }

    public void cancel() {
        currentState.cancel();
    }

    // State Transitions
    void setState(OrderState state) {
        this.currentState = state;
    }

    // Getters for states
    public OrderState getNewState() { return newState; }
    public OrderState getPaidState() { return paidState; }
    public OrderState getShippedState() { return shippedState; }
    public OrderState getCancelledState() { return cancelledState; }
    public String getOrderId() { return orderId; }
}

// State
interface OrderState {
    void pay();
    void ship();
    void cancel();
}

// Concrete State: NEW
class NewOrderState implements OrderState {
    private Order order;

    public NewOrderState(Order order) {
        this.order = order;
    }

    @Override
    public void pay() {
        System.out.println("Order " + order.getOrderId() + " paid successfully.");
        order.setState(order.getPaidState());
    }

    @Override
    public void ship() {
        System.out.println("Error: Cannot ship an unpaid order.");
    }

    @Override
    public void cancel() {
        System.out.println("Order " + order.getOrderId() + " is cancelled.");
        order.setState(order.getCancelledState());
    }
}

// Concrete State: PAID
class PaidOrderState implements OrderState {
    private Order order;

    public PaidOrderState(Order order) {
        this.order = order;
    }

    @Override
    public void pay() {
        System.out.println("Error: Order is already paid.");
    }

    @Override
    public void ship() {
        System.out.println("Order " + order.getOrderId() + " is now being shipped.");
        order.setState(order.getShippedState());
    }

    @Override
    public void cancel() {
        System.out.println("Order " + order.getOrderId() + " is cancelled. Refund will be processed.");
        order.setState(order.getCancelledState());
    }
}

// Concrete State: SHIPPED
class ShippedOrderState implements OrderState {
    private Order order;

    public ShippedOrderState(Order order) {
        this.order = order;
    }

    @Override
    public void pay() {
        System.out.println("Error: Already paid and shipped.");
    }

    @Override
    public void ship() {
        System.out.println("Error: Order is already on the way.");
    }

    @Override
    public void cancel() {
        System.out.println("Error: Cannot cancel an order that has already been shipped.");
    }
}

// Concrete State: CANCELLED
class CancelledOrderState implements OrderState {
    private Order order;

    public CancelledOrderState(Order order) {
        this.order = order;
    }

    @Override
    public void pay() {
        System.out.println("Error: Cannot pay for a cancelled order.");
    }

    @Override
    public void ship() {
        System.out.println("Error: Cannot ship a cancelled order.");
    }

    @Override
    public void cancel() {
        System.out.println("Error: Order is already cancelled.");
    }
}
