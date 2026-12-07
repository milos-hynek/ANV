public class OrderCommand implements Command {
    private final OrderSubject orderSubject;
    private final String orderDetails;

    public OrderCommand(OrderSubject orderSubject, String orderDetails) {
        this.orderSubject = orderSubject;
        this.orderDetails = orderDetails;
    }

    @Override
    public void execute() {
        orderSubject.notifyAll(orderDetails);
    }
}