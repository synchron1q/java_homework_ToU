import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
        System.out.println("Предмет добавлен!");
    }

    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("Инвентарь пуст.");
            return;
        }
        System.out.println("Ваш инвентарь:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        System.out.println("Общая ценность: " + getTotalValue());
    }

    public void removeItem(int index) {
        if (index < 1 || index > items.size()) {
            System.out.println("Неверный номер предмета.");
            return;
        }
        Item removed = items.remove(index - 1);
        System.out.println("Удален предмет: " + removed.getName());
    }

    public int getTotalValue() {
        int sum = 0;
        for (Item item : items) {
            sum += item.getValue();
        }
        return sum;
    }
}
