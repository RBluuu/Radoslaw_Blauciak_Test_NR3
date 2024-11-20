package pl.test3.zadanienr4;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Figure> figures =  Arrays.asList(Figure.createSquare(10),Figure.createCircle(20),Figure.createRectangle(10,20));
        for (Figure figure : figures) {
            System.out.println(figure);
        }
        System.out.println();

        System.out.println("figura z największym obwodem " + Figure.largestCicumference(figures));
        System.out.println();

        System.out.println("figura z największym polem " + Figure.largestArea(figures));
        System.out.println();

        System.out.println(figures.contains(new Square(10)));
        
        String path = "src/main/java/pl/test3/zadanienr4/figure.txt";

        try {
            Figure.saveToFile(figures, path);
            System.out.println("\nFigures saved to file.");
        } catch (IOException e) {
            System.err.println();
        }

        try {
            List<Figure> loadedFigures = Figure.readFromFile(path);
            System.out.println("\nFigures loaded from file:");
            for (Figure figure : loadedFigures) {
                System.out.println(figure);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println();
        }
    }
}