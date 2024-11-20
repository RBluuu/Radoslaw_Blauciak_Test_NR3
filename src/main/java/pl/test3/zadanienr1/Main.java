package pl.test3.zadanienr1;

import java.io.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        String pathMothers = "src/main/java/pl/test3/zadanienr1/Mothers.txt";
        String pathNewborns = "src/main/java/pl/test3/zadanienr1/Newborns.txt";

        List<Mother> mothers = ObjectReader.readFileMother(pathMothers, " ");
        List<Newborn> newborns = ObjectReader.readFileNewborns(pathNewborns, " ", mothers);

        System.out.println(mothers);
        System.out.println(newborns);
        System.out.println();

        System.out.println("a) Podaj imię i wzrost najwyższego chłopca oraz imię i wzrost najwyższej dziewczynki");
        System.out.println(Newborn.tallestBoyAndGirl(newborns));
        System.out.println();

        System.out.println("b) W którym dniu tygodnia urodziło się najwięcej dzieci? Podaj dzien tygodnia i liczbe dzieci.");
        System.out.println(Newborn.theMostPopularBirthday(newborns));
        System.out.println();

        System.out.println("c) Podaj imiona kobiet w wieku poniżej 25 lat, które urodziły dzieci o wadze powyżej 4000 g.");
        System.out.println(Mother.womenAfterXyearsWithNewbornsOverXgWeight(mothers, 25, 4000));
        System.out.println();

        System.out.println("d) Podaj imiona i daty urodzenia dziewczynek, które odziedziczyły imię po matce.");
        System.out.println(Newborn.findChildWithMotherName(mothers, 'c'));
        System.out.println();

        System.out.println("e) Znajdz matki które urodziły bliźnięta.");
        System.out.println(Mother.findMothersWithTwins(mothers));
    }
}
