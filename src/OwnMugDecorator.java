public class OwnMugDecorator extends CustomDrinkDecorator {

    public OwnMugDecorator(CustomDrinkBuilder customDrink) {
        super(customDrink);
    }

    @Override
    public String toString() {
        return super.toString() + " [vlastní hrnek]";
    }
}