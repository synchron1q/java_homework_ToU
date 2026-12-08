import java.util.List;

public class Item {
    public static final List<String> ALLOWED_TYPES = List.of(
        "оружие", "зелье", "броня", "щит", "артефакт"
    );

    private String name;
    private String type;
    private int value;

    public Item(String name, String type, int value) {
        this.name = name;
        this.type = (type == null || type.isBlank()) ? "оружие" : type.trim().toLowerCase();
        this.value = Math.max(0, value);
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name + " (тип: " + type + ", ценность: " + value + ")";
    }
}
