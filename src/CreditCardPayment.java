public class CreditCardPayment implements PaymentStrategy {
    @Override
    public String pay(int amount, int table) {
        return "Zákazník si přeje platit " + amount + ",- kreditní kartou u stolu č. " + table + ".";
    }
}
