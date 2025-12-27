import java.util.ArrayList;
import java.util.List;

public class UniqueListProcessor {

    private List<Integer> originalList;

    public UniqueListProcessor(List<Integer> originalList) {
        this.originalList = originalList;
    }

    public List<Integer> removeConsecutiveDuplicates() {
        List<Integer> result = new ArrayList<>();

        if (originalList.isEmpty()) {
            return result;
        }

        result.add(originalList.get(0));

        for (int i = 1; i < originalList.size(); i++) {
            if (!originalList.get(i).equals(originalList.get(i - 1))) {
                result.add(originalList.get(i));
            }
        }

        return result;
    }

    @Override
    public String toString() {
        return "Исходный список: " + originalList;
    }
}
