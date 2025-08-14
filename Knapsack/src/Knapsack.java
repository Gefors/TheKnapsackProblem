import java.util.ArrayList;
import java.util.List;

public class Knapsack {
    private int capacity;
    private ArrayList<Item> items;

    public Knapsack(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public void removeItem(Item item) {
        this.items.remove(item);
    }

    public void removeItems(List<Item> items) {
        this.items.removeAll(items);
    }

    public void addItems(List<Item> items) {
        this.items.addAll(items);
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public int totalWeight() {
        int totalWeight = 0;
        for (Item item : this.items) {
            totalWeight += item.getWeight();
        }
        return totalWeight;
    }
    public int getCapacity() {
        return capacity;
    }

    public int totalValue() {
        int totalValue = 0;
        for (Item item : this.items) {
            totalValue += item.getValue();
        }
        return totalValue;
    }

    public void printItems() {
        for (Item item : this.items) {
            System.out.println(item);
        }
    }
}
