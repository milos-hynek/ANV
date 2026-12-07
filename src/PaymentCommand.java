public class PaymentCommand implements Command {
    private final OrderSubject paymentSubject;
    private final Checkout checkout;
    private final int amount;
    private final int table;

    public PaymentCommand(OrderSubject paymentSubject, Checkout checkout, int amount, int table) {
        this.paymentSubject = paymentSubject;
        this.checkout = checkout;
        this.amount = amount;
        this.table = table;
    }

    @Override
    public void execute() {
        String paymentMessage = checkout.processPayment(amount, table);
        paymentSubject.notifyAll(paymentMessage);
    }
}