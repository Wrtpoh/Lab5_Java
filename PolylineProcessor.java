import java.util.*;
import java.util.stream.Collectors;

class PolylineProcessor {

    // Метод для обработки точек: убрать дубликаты, сортировка по X, Y положительное
    public static Polyline createPolyline(List<Point> points) {
        List<Point> processedPoints = points.stream()
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX))
                .collect(Collectors.toList());

        return new Polyline(processedPoints);
    }
}