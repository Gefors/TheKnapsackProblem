import java.util.*;

public class PartOne {
    private ArrayList<Item> items = new ArrayList<>(Arrays.asList(
            new Item("Book", 1, 1500),
            new Item("Binoculars", 3, 3000),
            new Item("Computer", 4, 2000),
            new Item("Gold", 2, 10000),
            new Item("Phone", 1, 2000),
            new Item("Camera", 1, 2000),
            new Item("Tablet", 2, 2500),
            new Item("Watch", 1, 3000),
            new Item("Necklace", 1, 5000)
    ));


    public void Greed() {
        ArrayList<Knapsack> knapsacks = new ArrayList<>(Arrays.asList(
                new Knapsack(5),
                new Knapsack(10),
                new Knapsack(5)
        ));
        solveWithGreedy(items, knapsacks);
        System.out.println("Greedy Algorithm Solution:");
        printSolution(knapsacks);
    }

    public void Neighborhood() {
        ArrayList<Knapsack> knapsacks = new ArrayList<>(Arrays.asList(
                new Knapsack(5),
                new Knapsack(10),
                new Knapsack(5)
        ));
        solveWithNeighborhoodSearch(items, knapsacks);
        System.out.println("Neighborhood Search Algorithm Solution:");
        printSolution(knapsacks);
    }

    private void solveWithGreedy(ArrayList<Item> allItems, ArrayList<Knapsack> knapsacks) {
        HashSet<Item> placedItems = new HashSet<>();

        allItems.sort((item1, item2) -> Double.compare(item2.getValue() / (double) item2.getWeight(), item1.getValue() / (double) item1.getWeight()));

        for (Item item : allItems) {

            Knapsack bestKnapsack = null;
            int bestUtilityGain = 0;

            for (Knapsack knapsack : knapsacks) {
                int newWeight = knapsack.totalWeight() + item.getWeight();
                if (newWeight <= knapsack.getCapacity()) {
                    int utilityGain = knapsack.totalValue() + item.getValue();
                    if (utilityGain > bestUtilityGain) {
                        bestKnapsack = knapsack;
                        bestUtilityGain = utilityGain;
                    }
                }
            }

            if (bestKnapsack != null) {
                bestKnapsack.addItem(item);
                placedItems.add(item);
            }
        }
    }


    private void solveWithNeighborhoodSearch(ArrayList<Item> allItems, ArrayList<Knapsack> knapsacks) {
        HashSet<Item> placedItems = new HashSet<>();

        Collections.shuffle(allItems);
        for (Item item : allItems) {
            for (Knapsack knapsack : knapsacks) {
                if (!placedItems.contains(item) && knapsack.totalWeight() + item.getWeight() <= knapsack.getCapacity()) {
                    knapsack.addItem(item);
                    placedItems.add(item);
                    break;
                }
            }
        }

        boolean improved = true;

        while (improved) {
            improved = false;

            for (Knapsack sourceKnapsack : knapsacks) {
                for (Knapsack targetKnapsack : knapsacks) {
                    if (sourceKnapsack == targetKnapsack) continue;

                    for (Item sourceItem : sourceKnapsack.getItems()) {
                        for (Item targetItem : targetKnapsack.getItems()) {
                            int newSourceWeight = sourceKnapsack.totalWeight() - sourceItem.getWeight() + targetItem.getWeight();
                            int newTargetWeight = targetKnapsack.totalWeight() - targetItem.getWeight() + sourceItem.getWeight();

                            int currentValue = totalValueKnapsacks(knapsacks);
                            int newGlobalValue = currentValue - sourceItem.getValue() - targetItem.getValue() + sourceItem.getValue() + targetItem.getValue();

                            if (newSourceWeight <= sourceKnapsack.getCapacity() && newTargetWeight <= targetKnapsack.getCapacity() && newGlobalValue > currentValue) {

                                sourceKnapsack.removeItem(sourceItem);
                                targetKnapsack.removeItem(targetItem);

                                sourceKnapsack.addItem(targetItem);
                                targetKnapsack.addItem(sourceItem);

                                improved = true;
                                break;
                            }
                        }
                        if (improved) break;
                    }
                    if (improved) break;
                }
                if (improved) break;
            }

            if (!improved) {
                for (Item unplacedItem : allItems) {
                    if (placedItems.contains(unplacedItem)) continue;

                    for (Knapsack knapsack : knapsacks) {
                        // Try adding the unplaced item directly if capacity allows
                        if (knapsack.totalWeight() + unplacedItem.getWeight() <= knapsack.getCapacity()) {
                            knapsack.addItem(unplacedItem);
                            placedItems.add(unplacedItem);
                            improved = true;
                            break;
                        }

                        // Try swapping the unplaced item with items in the knapsack
                        for (Item knapsackItem : knapsack.getItems()) {
                            int newKnapsackWeight = knapsack.totalWeight() - knapsackItem.getWeight() + unplacedItem.getWeight();
                            int currentValue = totalValueKnapsacks(knapsacks);
                            int newKnapsackValue = currentValue - knapsackItem.getValue() + unplacedItem.getValue();

                            if (newKnapsackWeight <= knapsack.getCapacity() && newKnapsackValue > currentValue) {
                                knapsack.removeItem(knapsackItem);
                                placedItems.remove(knapsackItem);

                                knapsack.addItem(unplacedItem);
                                placedItems.add(unplacedItem);

                                improved = true;
                                break;
                            }
                        }
                        if (improved) break;
                    }
                    if (improved) break;
                }
            }
        }
    }

    private int totalValueKnapsacks(ArrayList<Knapsack> knapsacks) {
        int totalValue = 0;
        for (Knapsack knapsack : knapsacks) {
            for (Item item : knapsack.getItems()) {
                totalValue += item.getValue();
            }
        }
        return totalValue;
    }




    private void printSolution(ArrayList<Knapsack> knapsacks) {
        int totalWeight = 0;
        int totalValue = 0;

        for (int i = 0; i < knapsacks.size(); i++) {
            Knapsack knapsack = knapsacks.get(i);

            System.out.println("Knapsack " + (i + 1) + ":");
            knapsack.printItems();
            System.out.println("Total weight: " + knapsack.totalWeight() + " kg");
            System.out.println("Total value: " + knapsack.totalValue());
            System.out.println();

            totalWeight += knapsack.totalWeight();
            totalValue += knapsack.totalValue();
        }

        System.out.println("Combined Total Weight: " + totalWeight + " kg");
        System.out.println("Combined Total Value: " + totalValue);
    }

}
