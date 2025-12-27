import java.util.*;

class Person {
    private String name;
    private Integer number;

    public Person(String name, Integer number) {
        this.name = formatName(name);
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public Integer getNumber() {
        return number;
    }

    // Метод для форматирования имени: первая буква заглавная, остальные маленькие
    private String formatName(String name) {
        if (name == null || name.isEmpty()) return "";
        String lower = name.toLowerCase();
        return lower.substring(0, 1).toUpperCase() + lower.substring(1);
    }

    // Метод toString()
    @Override
    public String toString() {
        return name + ":" + (number != null ? number : "No number");
    }
}