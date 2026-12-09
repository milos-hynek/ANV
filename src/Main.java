import java.time.LocalTime;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    // lesson 1 - singleton:
    System.out.println("--- lesson 1st / singleton: ---");
    System.out.println("Název kavárny: " + CafeConfig.getInstance().getCafeName());

    // lesson 2 - factory:
    System.out.println("--- lesson 2nd / factory: ---");
    Drink tea = DrinkFactory.createDrink("tea");
    Drink coffee = DrinkFactory.createDrink("coffee");
    System.out.println(tea.serve());
    System.out.println(coffee.serve());

    // lesson 3 - builder
    System.out.println("--- lesson 3rd / builder: ---");
    CustomDrinkBuilder customDrink =  new CustomDrinkBuilder.Builder("coffee").milk().caramel().build();
    System.out.println(customDrink.toString());

    // lesson 4 - Observer
    System.out.println("--- lesson 4th / Observer: ---");
    OrderSubject order = new OrderSubject();
    order.addObserver(new EmployeeObserver("Barista"));
    order.addObserver(new EmployeeObserver("Číšník"));
    CustomDrinkBuilder customDrink2 =  new CustomDrinkBuilder.Builder("tea").sugar().build();
    String msg = "Nová objednávka: "+customDrink2.toString() + " v pobočce "+CafeConfig.getInstance().getCafeName();
    order.notifyAll(msg);
    System.out.println(customDrink.toString());

    // lesson 5 - Strategy - payment:
    System.out.println("--- lesson 5th / Strategy: ---");
    OrderSubject payment = new OrderSubject();
    payment.addObserver(new EmployeeObserver("Číšník"));
    Checkout checkout = new Checkout(new CreditCardPayment());
    payment.notifyAll(checkout.processPayment(150, 4));
    checkout.setStrategy(new CashPayment());
    payment.notifyAll(checkout.processPayment(99, 2));

    // lesson 6 - command - objednávky a platby v commandu:
    System.out.println("--- lesson 6th / command: ---");
    System.out.println("Objednávky (command):");
    Command coffeeOrder = new OrderCommand(order, customDrink + " v " + CafeConfig.getInstance().getCafeName());
    Command teaOrder = new OrderCommand(order, customDrink2 + " v " + CafeConfig.getInstance().getCafeName());
    coffeeOrder.execute();
    teaOrder.execute();
    System.out.println("Platby (command):");
    checkout.setStrategy(new CreditCardPayment());
    Command payByCard = new PaymentCommand(payment, checkout, 139, 6);
    checkout.setStrategy(new CashPayment());
    Command payByCash = new PaymentCommand(payment, checkout, 159, 7);
    payByCard.execute();
    payByCash.execute();

    //lesson 7 - Decorator - vlastni hrnek a se sebou
    System.out.println("--- lesson 7th / decorator: ---");
    customDrink = new OwnMugDecorator(new ToGoDecorator(customDrink));
    System.out.println(customDrink.toString());
    customDrink2 = new OwnMugDecorator(customDrink2);
    System.out.println(customDrink2.toString());

    // lesson 8 - state
    System.out.println("--- lesson 8th / state: ---");
    CafeTable table1 = new CafeTable();
    System.out.println("Rezervace 10:00");
    table1.reserve(LocalTime.of(10, 0));
    System.out.println("Stav stolu v 10:05: "+table1.getStatus(LocalTime.of(10, 5)));  // RESERVED
    System.out.println("Stav stolu v 10:10: "+table1.getStatus(LocalTime.of(10, 10))); // AVAILABLE
    System.out.println("Obsazení stolu ve 12:00");
    table1.occupy(LocalTime.of(12, 0));
    System.out.println("Stav stolu v 13:30: "+table1.getStatus(LocalTime.of(13, 30))); // OCCUPIED
    System.out.println("Stav stolu v 14:00: "+table1.getStatus(LocalTime.of(14, 0)));  // AVAILABLE
    System.out.println("Obsazení stolu bez času");
    table1.occupy();
    System.out.println("Stav stolu ihned poté: "+table1.getStatus()); // OCCUPIED
    // lesson 9 - template a composite
    System.out.println("--- lesson 9th / template & composite: ---");

    DrinkOrder mobileOrder = new DrinkOrder();
    mobileOrder.add(new Coffee());
    mobileOrder.add(new Coffee("Latté"));
    mobileOrder.add(new Tea());
    mobileOrder.prepare();

}
