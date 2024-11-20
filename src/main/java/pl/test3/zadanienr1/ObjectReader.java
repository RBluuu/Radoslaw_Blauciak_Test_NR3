package pl.test3.zadanienr1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ObjectReader {

    public static List<Mother> readFileMother(String path, String separator) {
        List<Mother> mothers = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(separator);
                String type = data[0];
                if (type != null && !type.isEmpty()) {
                    Mother mother = new Mother(Integer.parseInt(data[0]), data[1], Integer.parseInt(data[2]));
                    mothers.add(mother);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException();
        }
        return mothers;
    }

    public static List<Newborn> readFileNewborns(String path, String separator, List<Mother> mothers) {
        List<Newborn> newborns = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] date = line.split(separator);
                String type = date[0];
                if (type != null && !type.isEmpty()) {
                    int motherID = Integer.parseInt(date[6]);
                    Mother motherFound = Mother.findMotherById(mothers, motherID);
                    Newborn newborn = new Newborn(Integer.parseInt(date[0]), date[1].charAt(0), date[2], LocalDate.parse(date[3]), Integer.parseInt(date[4]), Integer.parseInt(date[5]), motherFound);
                    newborns.add(newborn);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return newborns;
    }
}
