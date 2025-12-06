import controller.ShapeController;
import model.*;
import view.ShapeView;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle("Red", 3, 4));
        shapes.add(new Circle("Blue", 5));
        shapes.add(new Triangle("Green", 3, 4, 5));
        shapes.add(new Rectangle("Yellow", 2, 8));
        shapes.add(new Circle("Red", 3));
        shapes.add(new Triangle("Blue", 7, 8, 9));
        shapes.add(new Rectangle("Green", 4, 4));
        shapes.add(new Circle("Yellow", 2));
        shapes.add(new Triangle("Red", 5, 5, 6));
        shapes.add(new Rectangle("Blue", 5, 2));

        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(shapes, view);

        view.displayMessage("=== All Shapes ===");
        controller.showAllShapes();

        view.displayMessage("\n=== Total Area ===");
        controller.showTotalArea();

        view.displayMessage("\n=== Area by Type ===");
        controller.showAreaByType(Rectangle.class);
        controller.showAreaByType(Circle.class);
        controller.showAreaByType(Triangle.class);

        view.displayMessage("\n=== Sorted by Area ===");
        controller.sortByArea();

        view.displayMessage("\n=== Sorted by Color ===");
        controller.sortByColor();
    }
}
