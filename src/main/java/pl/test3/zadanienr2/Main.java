package pl.test3.zadanienr2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String pathToFileDoctors = "src/main/java/pl/test3/zadanienr2/Doctors.txt";
        String pathToFilePatients = "src/main/java/pl/test3/zadanienr2/Patients.txt";
        String pathToFileVisits = "src/main/java/pl/test3/zadanienr2/Visits.txt";

        List<Doctor> doctors = ObjectReader.readFileDoctor(pathToFileDoctors, "\t");
        System.out.println(doctors);
        System.out.println(doctors.size());
        System.out.println();

        List<Patient> patients = ObjectReader.readFilePatients(pathToFilePatients, "\t");
        System.out.println(patients);
        System.out.println();

        List<Visit> visits = ObjectReader.readFileVisits(pathToFileVisits, "\t", doctors, patients);
        System.out.println(visits);
        System.out.println();

        //znajdź lekarza ktory miał najwięcej wizyt
        System.out.println("znajdź lekarza ktory miał najwięcej wizyt: " + Doctor.findDoctorWithMostVisits(doctors));
        System.out.println();

        //znajdź pacjenta który miał najwięcej wizyt
        System.out.println("znajdź pacjenta który miał najwięcej wizyt: " + Patient.findPatientWithMostVisits(patients));
        System.out.println();

        //wypisz top 5 najstarszych lekarzy
        System.out.println("wypisz top 5 najstarszych lekarzy: " + Doctor.topXOldestDoctors(doctors,5));
        System.out.println();

        //wypisz top 5 lekarzy co mieli najwiecej wizyt
        System.out.println("wypisz top 5 lekarzy co mieli najwiecej wizyt: " + Doctor.topXDotrosWithHighestNumberOfVisits(doctors,5));
        System.out.println();

        //zwroc lekarzy ktorzy przyjeli tylko jednego pacjenta
        System.out.println("zwroc lekarzy ktorzy przyjeli tylko jednego pacjenta: " + Doctor.findDoctorsWithXVisit(doctors,1));
        System.out.println();


        //którego roku było najwięcej wizyt?
        System.out.println("którego roku było najwięcej wizyt?: " + Visit.findYearWithMostVisits(visits));
        System.out.println();

        //zwroc pacientow ktorzy byli u minumum 5ciu roznych lekarzy
        System.out.println("zwroc pacientow ktorzy byli u minumum 5ciu roznych lekarzy: " + Patient.findPatientWhoWasXTimesInOtherDoctors(visits,5));
        System.out.println();

        //Funkcja, która zwraca specjalizację, która cieszy się największym powodzeniem
        System.out.println("Funkcja, która zwraca specjalizację, która cieszy się największym powodzeniem: " + Visit.findMostPopularSpecialization(visits));

    }
}
