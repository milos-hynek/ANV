public class CashPayment implements PaymentStrategy {
    @Override
    public String pay(int amount, int table) {
        return "Zákazník si přeje platit " + amount + ",- hotově u stolu č. " + table + ".";
    }
}