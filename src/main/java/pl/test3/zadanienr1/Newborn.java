package pl.test3.zadanienr1;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Newborn {
    private int id;
    private char sex;
    private String firstName;
    private LocalDate dayOfBirthday;
    private int weight;
    private int growth;
    private final Mother mother;

    public Newborn(int id, char sex, String firstName, LocalDate dayOfBirthday, int weight, int growth, Mother mother) {
        if (mother == null ) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        this.sex = sex;
        this.firstName = firstName;
        this.dayOfBirthday = dayOfBirthday;
        this.weight = weight;
        this.growth = growth;
        this.mother = mother;
        this.mother.getChildren().add(this);
    }

    //a) Podaj imię i wzrost najwyższego chłopca oraz imię i wzrost najwyższej dziewczynki.
    // funkcje tallestNewbort(List<Newborn,char sex>
    public static List<Newborn> tallestBoyAndGirl(List<Newborn> newbornsList) {
        Newborn tallestBoy = null;
        Newborn tallestGirl = null;
        for (Newborn newborn : newbornsList) {
            if (newborn.getSex() == 's') {
                if (tallestBoy == null || newborn.getGrowth() > tallestBoy.getGrowth()){
                    tallestBoy = newborn;
                }
            } else {
                if (tallestGirl == null || newborn.getGrowth() > tallestGirl.getGrowth()){
                    tallestGirl = newborn;
                }
            }
        }
            List<Newborn> result = new ArrayList<>();
            if (tallestBoy != null) {
                result.add(tallestBoy);
            }
            if (tallestGirl != null) {
                result.add(tallestGirl);
            }
        return result;
    }

    //b) W którym dniu tygodnia urodziło się najwięcej dzieci? Podaj dzien tygodnia i liczbe dzieci.
    public static Map.Entry<DayOfWeek, Integer> theMostPopularBirthday(List<Newborn> newbornsList) {
        Map<DayOfWeek, Integer> dayOfBirthdayMap = new HashMap<>();
        for (Newborn newborn : newbornsList) {
            DayOfWeek dayOfWeek = newborn.getDayOfBirthday().getDayOfWeek();
            dayOfBirthdayMap.put(dayOfWeek, dayOfBirthdayMap.getOrDefault(dayOfWeek, 0) + 1);
        }
        Map.Entry<DayOfWeek, Integer> mostPopularDay = null;
        for (Map.Entry<DayOfWeek, Integer> entry : dayOfBirthdayMap.entrySet()) {
            if (mostPopularDay == null || entry.getValue() > mostPopularDay.getValue()) {
                mostPopularDay = entry;
            }
        }
        return mostPopularDay;
    }

    //d) Podaj imiona i daty urodzenia dziewczynek, które odziedziczyły imię po matce.
    public static Map<Newborn,Mother> findChildWithMotherName(List<Mother> motherList, char typeOfSex) {
        Map<Newborn,Mother> newMap = new HashMap<>();
        for (Mother mother : motherList) {
            List<Newborn> newborns = mother.getChildren();
            for (Newborn newborn : newborns) {
                if (newborn.getSex() == typeOfSex && newborn.getFirstName().equals(mother.getFirstName())) {
                    newMap.put(newborn,mother);
                }
            }
        }
        return newMap;
    }

    public char getSex() {
        return sex;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getDayOfBirthday() {
        return dayOfBirthday;
    }

    public int getWeight() {
        return weight;
    }

    public int getGrowth() {
        return growth;
    }

    public Mother getMother() {
        return mother;
    }

    @Override
    public String toString() {
        return "NewbornV2{" +
                "id=" + id +
                ", sex=" + sex +
                ", firstName='" + firstName + '\'' +
                ", dayOfBirthday=" + dayOfBirthday +
                ", weight=" + weight +
                ", growth=" + growth +
                ", mother=" + mother +
                '}';
    }
}
