
public class Coffee extends DrinkTemplate implements Drink {
    public Coffee() {
        super("Káva");
    }

    public Coffee(String name) {
        super(name);
    }
    @Override
    public String serve() {
        return "Podává se káva.";
    }
    protected void brew() {

        System.out.println("  - Mletí kávy...");
        System.out.println("  - Tampování kávy...");

    }



}