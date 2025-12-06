package controller;

import model.Shape;
import view.ShapeView;

import java.util.*;
import java.util.stream.Collectors;

public class ShapeController {
    private List<Shape> shapes;
    private ShapeView view;

    public ShapeController(List<Shape> shapes, ShapeView view) {
        this.shapes = shapes;
        this.view = view;
    }

    public void showAllShapes() {
        view.displayShapes(shapes);
    }

    public void showTotalArea() {
        double total = shapes.stream().mapToDouble(Shape::calcArea).sum();
        view.displayMessage("Total area of all shapes: " + total);
    }

    public void showAreaByType(Class<?> type) {
        double total = shapes.stream()
                .filter(s -> s.getClass() == type)
                .mapToDouble(Shape::calcArea)
                .sum();
        view.displayMessage("Total area of " + type.getSimpleName() + "s: " + total);
    }

    public void sortByArea() {
        shapes.sort(Comparator.comparingDouble(Shape::calcArea));
        view.displayMessage("Shapes sorted by area:");
        showAllShapes();
    }

    public void sortByColor() {
        shapes.sort(Comparator.comparing(Shape::getShapeColor));
        view.displayMessage("Shapes sorted by color:");
        showAllShapes();
    }
}
