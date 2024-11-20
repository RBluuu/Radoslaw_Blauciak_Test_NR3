package pl.test3.zadanienr3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Person implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String firstName;
    private String lastName;
    private String personalIdentityNumber;
    private String city;

    public Person(String firstName, String lastName, String personalIdentityNumber, String city) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.personalIdentityNumber = personalIdentityNumber;
        this.city = city;
    }

    public abstract double income();

    public static List<Person> findPersonWithBiggestSalary(List<Person> personList) {
        List<Person> newList = new ArrayList<>();
        double maxIncome = personList.get(0).income();
        for (Person person : personList) {
            if (person.income() > maxIncome) {
                maxIncome = person.income();
            }
        }
        for (Person person : personList) {
            if (person.income() == maxIncome) {
                newList.add(person);
            }
        }
        return newList;
    }

    public static List<Person> howManyPeopel(List<Person> personList, char gender) {
        List<Person> newList = new ArrayList<>();
        for (Person person : personList) {
            if (person.getSex() == gender) {
                newList.add(person);
            }
        }
        return newList;
    }

    public char getSex() {
        char genderDigit = this.getPersonalIdentityNumber().charAt(8);
        if (genderDigit % 2 == 0) {
            return 'F';
        } else {
            return 'M';
        }
    }

    public static void saveToFile(List<Person> person, String path) throws IOException {
        try (ObjectOutputStream object = new ObjectOutputStream(new FileOutputStream(path))) {
            object.writeObject(person);
        }
    }

    public static List<Person> readFile(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream object = new ObjectInputStream(new FileInputStream(path))) {
            return (List<Person>) object.readObject();
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPersonalIdentityNumber() {
        return personalIdentityNumber;
    }

    public void setPersonalIdentityNumber(String personalIdentityNumber) {
        this.personalIdentityNumber = personalIdentityNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", peronalIdentityNumber=" + personalIdentityNumber +
                ", city='" + city + '\'' +
                '}';
    }
}