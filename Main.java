import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.Set;
import java.util.TreeSet;
import java.util.LinkedList;
import java.util.Queue;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Shop> shops = new ArrayList<>();
        DigitFinder finder = new DigitFinder("file.txt");
        Queue<Integer> queue = new LinkedList<>();
        List<Point> points = new ArrayList<>();
        String fileName = "people.txt";

        // Задание 1
        System.out.println("=== Работа с дробями ===");

        int numerator;
        int denominator;

        while (true) {
            System.out.print("Введите числитель (целое число): ");
            if (scanner.hasNextInt()) {
                numerator = scanner.nextInt();
                break;
            } else {
                System.out.println("Ошибка! Нужно ввести целое число.");
                scanner.next(); // очистка неверного ввода
            }
        }

        while (true) {
            System.out.print("Введите знаменатель (целое положительное число): ");
            if (scanner.hasNextInt()) {
                denominator = scanner.nextInt();
                if (denominator > 0) {
                    break;
                } else {
                    System.out.println("Ошибка! Знаменатель должен быть больше 0.");
                }
            } else {
                System.out.println("Ошибка! Нужно ввести целое число.");
                scanner.next();
            }
        }
        Fraction fraction = new Fraction(numerator, denominator);

        System.out.println("\nДробь создана: " + fraction);

        System.out.println("Вещественное значение дроби: " + fraction.getDoubleValue());
        System.out.println("Повторный вызов (используется кэш): " + fraction.getDoubleValue());

        System.out.print("\nВведите новый числитель: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Ошибка! Нужно ввести целое число.");
            scanner.next();
        }
        numerator = scanner.nextInt();
        fraction.setNumerator(numerator);

        System.out.println("Обновлённая дробь: " + fraction);
        System.out.println("Новое вещественное значение: " + fraction.getDoubleValue());


        // Задание 2
        System.out.println("=== Подсчёт мяуканий кота ===");

        scanner.nextLine();
        System.out.print("Введите имя кота: ");
        String name = scanner.nextLine();

        Cat cat = new Cat(name);

        MeowCounter meowableCat = new MeowCounter(cat);

        Funs.meowsCare(meowableCat);

        System.out.println("\n" + cat);
        System.out.println("Кот мяукал " + meowableCat.getCount() + " раз");


        // Задание 3
        System.out.println("=== Удаление подряд идущих одинаковых элементов ===");
        int n = readInt(scanner, "Введите количество элементов списка: ");

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int element = readInt(scanner, "Элемент " + (i + 1) + ": ");
            list.add(element);
        }

        UniqueListProcessor processor = new UniqueListProcessor(list);

        System.out.println("\n" + processor);
        System.out.println("Результат: " + processor.removeConsecutiveDuplicates());

        // Задание 4
        try (Scanner sc = new Scanner(new File("input.txt"))) {

            int k = sc.nextInt();

            for (int i = 0; i < k; i++) {
                String firm = sc.next();
                String street = sc.next();
                int fat = sc.nextInt();
                int price = sc.nextInt();

                shops.add(new Shop(firm, street, fat, price));
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
            return;
        }

        SourCreamAnalyzer analyzer = new SourCreamAnalyzer(shops);
        Map<Integer, Integer> result = analyzer.analyze();

        System.out.print(result.getOrDefault(15, 0) + " ");
        System.out.print(result.getOrDefault(20, 0) + " ");
        System.out.print(result.getOrDefault(25, 0));
        System.out.println();

        // Задание 5
        try {
            Set<Character> digits = finder.findDigits();

            Set<Character> sortedDigits = new TreeSet<>(digits);

            System.out.println(finder);
            System.out.print("Цифры, встречающиеся в тексте: ");

            for (char d : sortedDigits) {
                System.out.print(d + " ");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }

        // Задание 6
        System.out.println();
        System.out.println("=== Проверка очереди на равные соседние элементы ===");
        System.out.print("Введите количество элементов очереди: ");

        int p;
        while (!scanner.hasNextInt() || (p = scanner.nextInt()) <= 0) {
            System.out.println("Ошибка! Введите положительное целое число.");
            scanner.next();
        }

        System.out.println("Введите элементы очереди:");

        for (int i = 0; i < p; i++) {
            while (!scanner.hasNextInt()) {
                System.out.println("Ошибка! Введите целое число.");
                scanner.next();
            }
            queue.add(scanner.nextInt());
        }

        CircularQueueChecker checker = new CircularQueueChecker(queue);

        System.out.println(checker);

        if (checker.hasEqualNeighbors()) {
            System.out.println("В очереди есть равные соседние элементы.");
        } else {
            System.out.println("В очереди НЕТ равных соседних элементов.");
        }

        // Задание 7
        System.out.print("Сколько точек вы хотите ввести? ");
        int f = scanner.nextInt();

        for (int i = 0; i < f; i++) {
            System.out.print("Введите X точки #" + (i + 1) + ": ");
            int x = scanner.nextInt();
            System.out.print("Введите Y точки #" + (i + 1) + ": ");
            int y = scanner.nextInt();
            points.add(new Point(x, y));
        }

        System.out.println("Исходные точки: " + points);

        Polyline polyline = PolylineProcessor.createPolyline(points);
        System.out.println("Ломаная: " + polyline);

        // Задание 8
        try {
            // Чтение строк из файла и обработка
            List<Person> people = Files.lines(Paths.get(fileName))
                    .map(line -> line.split(":")) // Разделяем строку на имя и номер
                    .map(parts -> {
                        String name1 = parts[0].trim();
                        Integer number = null;
                        if (parts.length > 1 && !parts[1].trim().isEmpty()) {
                            try {
                                number = Integer.parseInt(parts[1].trim());
                            } catch (NumberFormatException e) {
                                // Номер некорректный, оставляем null
                            }
                        }
                        return new Person(name1, number);
                    })
                    .filter(r -> r.getNumber() != null) // Убираем людей без номера
                    .collect(Collectors.toList());

            Map<Integer, List<String>> grouped = people.stream()
                    .collect(Collectors.groupingBy(
                            Person::getNumber,
                            Collectors.mapping(Person::getName, Collectors.toList())
                    ));

            System.out.println(grouped);

        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }


        scanner.close();
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // очищаем остаток строки, чтобы следующий nextLine() работал
                return value;
            } else {
                System.out.println("Ошибка! Нужно ввести целое число.");
                scanner.nextLine(); // очищаем неверный ввод
            }
        }
    }
}