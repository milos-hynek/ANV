public class ToGoDecorator extends CustomDrinkDecorator {

    public ToGoDecorator(CustomDrinkBuilder customDrink) {
        super(customDrink);
    }

    @Override
    public String toString() {
        return super.toString() + " [se sebou]";
    }
}