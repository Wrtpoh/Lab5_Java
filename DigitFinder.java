import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DigitFinder {

    private File file;

    public DigitFinder(String fileName) {
        this.file = new File(fileName);
    }

    public Set<Character> findDigits() throws FileNotFoundException {
        Set<Character> digits = new HashSet<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                for (char ch : line.toCharArray()) {
                    if (Character.isDigit(ch)) {
                        digits.add(ch);
                    }
                }
            }
        }
        return digits;
    }

    @Override
    public String toString() {
        return "Файл: " + file.getName();
    }
}
