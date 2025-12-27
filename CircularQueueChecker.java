import java.util.Queue;

public class CircularQueueChecker {

    private Queue<Integer> queue;

    public CircularQueueChecker(Queue<Integer> queue) {
        this.queue = queue;
    }

    public boolean hasEqualNeighbors() {
        if (queue.size() < 2) {
            return false;
        }

        Integer first = queue.poll();
        Integer prev = first;

        queue.add(first); // возвращаем элемент в очередь

        for (int i = 1; i < queue.size(); i++) {
            Integer current = queue.poll();

            if (current.equals(prev)) {
                queue.add(current);
                return true;
            }

            queue.add(current);
            prev = current;
        }

        // проверка последнего и первого (по кругу)
        return prev.equals(first);
    }

    @Override
    public String toString() {
        return "Очередь: " + queue;
    }
}
