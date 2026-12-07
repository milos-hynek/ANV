public abstract class CustomDrinkDecorator extends CustomDrinkBuilder {
    protected final CustomDrinkBuilder customDrink;

    public CustomDrinkDecorator(CustomDrinkBuilder customDrink) {
        super();
        this.customDrink = customDrink;
    }

    @Override
    public String toString() {
        return customDrink.toString();
    }
}