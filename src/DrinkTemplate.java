public abstract class DrinkTemplate implements PreparableDrink {

    private final String name;

    protected DrinkTemplate(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Název nápoje nesmí být prázdný.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public final void prepare() {
        System.out.println("[APP] Začátek přípravy: " + name);
        boilWater();
        brew();
        pour();
        System.out.println("[APP] Příprava dokončena: " + name);
    }

    protected void boilWater() {
        System.out.println("  - Zahřívání vody pro " + name + "...");
    }

    protected abstract void brew();

    protected void pour() {
        System.out.println("  - Nalévání " + name + " do šálku...");
    }
}