//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    // lesson 1 - singleton:
    System.out.println("Název kavárny: " + CafeConfig.getInstance().getCafeName());

    // lesson 2 - factory:
    Drink tea = DrinkFactory.createDrink("tea");
    Drink coffee = DrinkFactory.createDrink("coffee");
    System.out.println(tea.serve());
    System.out.println(coffee.serve());
    // lesson 3 - builder
    CustomDrinkBuilder customDrink =  new CustomDrinkBuilder.Builder("coffee").milk().caramel().build();
    System.out.println(customDrink.toString());
    // lesson 4 - Observer
    OrderSubject order = new OrderSubject();
    order.addObserver(new EmployeeObserver("Barista"));
    order.addObserver(new EmployeeObserver("Číšník"));
    CustomDrinkBuilder customDrink2 =  new CustomDrinkBuilder.Builder("tea").sugar().build();
    String msg = "Nová objednávka: "+customDrink2.toString() + " v pobočce "+CafeConfig.getInstance().getCafeName();
    order.notifyAll(msg);
    System.out.println(customDrink.toString());

    // lesson 5 - Strategy -payment:
    OrderSubject payment = new OrderSubject();
    payment.addObserver(new EmployeeObserver("Číšník"));
    Checkout checkout = new Checkout(new CreditCardPayment());
    payment.notifyAll(checkout.processPayment(150, 4));
    checkout.setStrategy(new CashPayment());
    payment.notifyAll(checkout.processPayment(99, 2));


}
