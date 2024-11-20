package pl.test3.zadanienr1;

import java.util.ArrayList;
import java.util.List;

public class Mother {
    private int idMother;
    private String firstName;
    private int age;
    private List<Newborn> children;

    public Mother(int idMatki, String imie, int age) {
        this.idMother = idMatki;
        this.firstName = imie;
        this.age = age;
        this.children = new ArrayList<>();
    }

    //c) Podaj imiona kobiet w wieku poniżej 25 lat, które urodziły dzieci o wadze powyżej 4000 g.
    public static List<Mother> womenAfterXyearsWithNewbornsOverXgWeight(List<Mother> motherList, int age, double weight) {
        List<Mother> newList = new ArrayList<>();
        for (Mother mother : motherList) {
            for (Newborn newborn : mother.getChildren()) {
                if (mother.getAge() < age && newborn.getWeight() > weight) {
                    newList.add(mother);
                }
            }
        }
        return newList;
    }

    public static Mother findMotherById(List<Mother> mothers, int id) {
        for (Mother mother : mothers) {
            if (mother.getIdMother() == id) {
                return mother;
            }
        }
        throw new IllegalArgumentException("Mother not found by id: " + id);
    }

    public static List<Mother> findMothersWithTwins(List<Mother> motherList) {
        List<Mother> newlist = new ArrayList<>();
        for (Mother mother : motherList) {
            boolean hasTwins = false;
            List<Newborn> newborns = mother.getChildren();
            if (newborns.size() > 1) {
                for (int i = 0; i < newborns.size(); i++) {
                    for (int j = i + 1; j < newborns.size(); j++) {
                        if (newborns.get(i).getDayOfBirthday().equals(newborns.get(j).getDayOfBirthday()) && newborns.get(i).getMother().equals(newborns.get(j).getMother())) {
                            newlist.add(mother);
                            hasTwins = true;
                            break;
                        }
                    }
                    if (hasTwins) {
                        break;
                    }
                }
            }
        }
        return newlist;
    }


    public int getIdMother() {
        return idMother;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getAge() {
        return age;
    }

    public List<Newborn> getChildren() {
        return children;
    }

    @Override
    public String toString() {
        return "Mother{" +
                "idMother=" + idMother +
                ", firstName='" + firstName + '\'' +
                ", age=" + age +
                '}';
    }
}
