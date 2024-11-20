package pl.test3.zadanienr4;


import java.io.*;
import java.util.List;

abstract class Figure implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private static int counter = 1;
    private int number;

    public Figure() {
        this.number = 0;
    }

    public abstract double area();

    public abstract double cicumference();

    public abstract String text();

    private void setNumber(int number) {
        this.number = number;
    }

    public static Figure createSquare(double side) {
        Figure square = new Square(side);
        square.setNumber(counter++);
        return square;
    }

    public static Figure createCircle(double radius) {
        Figure circle = new Circle(radius);
        circle.setNumber(counter++);
        return circle;
    }

    public static Figure createRectangle(int width, int height) {
        Figure rectangle = new Rectangle(width,height);
        rectangle.setNumber(counter++);
        return rectangle;
    }

    public static Figure largestArea(List<Figure> figureList) {
        Figure figureWithLargestArea = figureList.get(0);
        for (Figure figure : figureList) {
            if (figure.area() > figureWithLargestArea.area()) {
                figureWithLargestArea = figure;
            }
        }
        return figureWithLargestArea;
    }

    public static Figure largestCicumference(List<Figure> figureList) {
        Figure figureWithLargestCicumference = figureList.get(0);
        for (Figure figure : figureList) {
            if (figure.cicumference() > figureWithLargestCicumference.cicumference()) {
                figureWithLargestCicumference = figure;
            }
        }
        return figureWithLargestCicumference;
    }

    public static void saveToFile(List figures, String fileName) throws IOException {
        try (ObjectOutputStream object = new ObjectOutputStream(new FileOutputStream(fileName))) {
            object.writeObject(figures);
        }
    }

    public static List<Figure> readFromFile(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream object = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<Figure>) object.readObject();
        }
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Figure.counter = counter;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Figura nr " + number + ": " + text();
    }
}
