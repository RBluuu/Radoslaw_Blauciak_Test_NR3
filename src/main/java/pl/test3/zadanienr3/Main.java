package pl.test3.zadanienr3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> listOfPerson = new ArrayList<>();
        Student marcin = new Student("Marcin", "Kowalski", "75081610395", "Warszawa", 2, 800);
        listOfPerson.add(marcin);
        listOfPerson.add(new Student("Radek", "Bielik", "85071610745", "Gdansk", 2, 880));
        listOfPerson.add(new Student("Basia", "Kowalczyk", "74101233643", "Wroclaw", 3, 900));
        listOfPerson.add(new Student("Michalina", "Nowak", "5609090910473", "Praga", 5, 500));
        listOfPerson.add(new Student("Darek", "Laskowski", "79081215778", "Szczecin", 6, 1200));
        listOfPerson.add(new Worker("Lukasz", "Michalak", "9905050332", "Bydgoszcz", "menager", 35_565));
        listOfPerson.add(new Worker("Arkadiusz", "Bak", "88041308556", "Bytom", "junior", 5_000));
        Worker karolina = new Worker("Karolina", "Szczesny", "69050408887", "Nowa Sol", "leader", 25_000);
        listOfPerson.add(karolina);
        listOfPerson.add(new Worker("Wojtek", "Podolski", "92050611323", "Poznan", "ceo", 55_599));
        listOfPerson.add(new Worker("Daria", "Nowik", "77061133212", "Zakopane", "accountant", 13_000));

        System.out.println(listOfPerson);
        System.out.println();

        System.out.println("znajdz osobe z najwiekszym dochodem (dochod dla studenta to jego stypendium a dla pracownika jego pensja)");
        System.out.println(Person.findPersonWithBiggestSalary(listOfPerson));
        System.out.println();

        System.out.println("policz ile jest kobiet w tablicy (osoba powinna miec metode getPlec() ktora oblicza plec na bazie nr pesel)");
        System.out.println(Person.howManyPeopel(listOfPerson,'F'));
        System.out.println(marcin.getSex());
        System.out.println(karolina.getSex());
        System.out.println();

        String path = "src/main/java/pl/test3/zadanienr3/Person.txt";

        try {
            Person.saveToFile(listOfPerson, path);
            System.out.println("\nPerson saved to file");
        } catch (IOException e) {
            System.err.println();
        }

        try {
            List<Person> loadedPerson = Person.readFile(path);
            System.out.println("\nPerson loaded from file");
            for (Person person : loadedPerson) {
                System.out.println(person);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println();
        }
    }
}
