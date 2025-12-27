import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SourCreamAnalyzer {

    private List<Shop> shops;

    public SourCreamAnalyzer(List<Shop> shops) {
        this.shops = shops;
    }

    public Map<Integer, Integer> analyze() {

        Map<Integer, Integer> minPriceMap = new HashMap<>();
        Map<Integer, Integer> countMap = new HashMap<>();

        for (Shop shop : shops) {
            int fat = shop.getFat();
            int price = shop.getPrice();

            if (!minPriceMap.containsKey(fat)) {
                minPriceMap.put(fat, price);
                countMap.put(fat, 1);
            } else {
                int currentMin = minPriceMap.get(fat);

                if (price < currentMin) {
                    minPriceMap.put(fat, price);
                    countMap.put(fat, 1);
                } else if (price == currentMin) {
                    countMap.put(fat, countMap.get(fat) + 1);
                }
            }
        }

        return countMap;
    }
}
