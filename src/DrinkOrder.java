import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DrinkOrder implements PreparableDrink {

    private final List<PreparableDrink> items = new ArrayList<>();

    public void add(PreparableDrink drink) {
        items.add(Objects.requireNonNull(drink, "Položka objednávky nesmí být null."));
    }

    public boolean remove(PreparableDrink drink) {
        return items.remove(drink);
    }

    public List<PreparableDrink> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int getCount() {
        int count = 0;
        for (PreparableDrink item : items) {
            if (item instanceof DrinkOrder nestedOrder) {
                count += nestedOrder.getCount();
            } else {
                count++;
            }
        }
        return count;
    }

    @Override
    public void prepare() {
        int totalDrinks = getCount();
        System.out.println("[APP] Objednávka přijata. Celkový počet nápojů k přípravě: " + totalDrinks);

        for (PreparableDrink item : items) {
            item.prepare();
        }

        System.out.println("[APP] Objednávka je připravena! Celkový počet nápojů: " + totalDrinks);
    }
}