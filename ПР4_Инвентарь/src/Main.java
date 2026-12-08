import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();
        boolean running = true;

        while (running) {
            System.out.println("Меню:");
            System.out.println("1 - Добавить предмет");
            System.out.println("2 - Показать инвентарь");
            System.out.println("3 - Удалить предмет");
            System.out.println("0 - Выйти");
            System.out.print("Ваш выбор: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String choiceLine = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("Введите число от 0 до 3.");
                continue;
            }
            System.out.println(choice);

            switch (choice) {
                case 1:
                    System.out.print("Введите название предмета: ");
                    String name = scanner.nextLine().trim();
                    System.out.println(name);
                    System.out.print("Введите тип предмета (" + String.join("/", Item.ALLOWED_TYPES) + "): ");
                    String type = scanner.nextLine().trim();
                    System.out.println(type);
                    System.out.print("Введите ценность предмета: ");
                    int value = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println(value);
                    inventory.addItem(new Item(name, type, value));
                    break;
                case 2:
                    inventory.showItems();
                    break;
                case 3:
                    System.out.print("Введите номер предмета для удаления: ");
                    int idx = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println(idx);
                    inventory.removeItem(idx);
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неизвестный пункт меню.");
            }
        }
    }
}
