public class Tea extends DrinkTemplate implements Drink {
    public Tea() {
        super("Čaj");
    }

    public Tea(String name) {
        super(name);
    }
    @Override
    public String serve() {
        return "Podává se čaj.";
    }
    protected void brew() {
        System.out.println("  - Louhování čaje...");
    }
}