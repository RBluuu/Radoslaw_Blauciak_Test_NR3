package pl.test3.zadanienr2;

import java.time.LocalDate;
import java.util.*;

public class Visit {

    private final Doctor doctor;
    private final Patient patient;
    private LocalDate dateOfMedicalVisit;

    public Visit(Doctor doctor, Patient patient, LocalDate dateOfMedicalVisit) {
        if (doctor == null || patient == null) {
            throw new IllegalArgumentException();
        }
        this.doctor = doctor;
        this.patient = patient;
        this.dateOfMedicalVisit = dateOfMedicalVisit;
        doctor.getVisits().add(this);
        patient.getVisits().add(this);
    }

    public static int findYearWithMostVisits(List<Visit> visits) {
        Map<Integer, Integer> visitsCountInYear = countVisitsByYear(visits);
        return findYearWithMostVisits(visitsCountInYear);
    }

    public static int findYearWithMostVisits(Map<Integer, Integer> yearVisitCount) {
        int maxVisitsYear = 0;
        int maxVisitsCount = 0;
        for (Map.Entry<Integer, Integer> entry : yearVisitCount.entrySet()) {
            if (entry.getValue() > maxVisitsCount) {
                maxVisitsCount = entry.getValue();
                maxVisitsYear = entry.getKey();
            }
        }
        return maxVisitsYear;
    }

    public static Map<Integer, Integer> countVisitsByYear(List<Visit> visits) {
        Map<Integer, Integer> yearVisitCount = new HashMap<>();
        for (Visit visit : visits) {
            int year = visit.getDateOfMedicalVisit().getYear();
            yearVisitCount.put(year, yearVisitCount.getOrDefault(year, 0) + 1);
        }

        return yearVisitCount;
    }

    //Funkcja, która zwraca specjalizację, która cieszy się największym powodzeniem
    public static String findMostPopularSpecialization(List<Visit> visitList) {
        Map<String, Integer> specializationVisitCount = new HashMap<>();
        String mostPopularSpecialization = null;
        int maxVisitCount = 0;

        // Zliczamy liczbę wizyt dla każdej specjalizacji
        for (Visit visit : visitList) {
            String specialization = visit.getDoctor().getSpecialization();
            specializationVisitCount.put(specialization, specializationVisitCount.getOrDefault(specialization, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : specializationVisitCount.entrySet()) {
            if (entry.getValue() > maxVisitCount) {
                maxVisitCount = entry.getValue();
                mostPopularSpecialization = entry.getKey();
            }
        }
        return mostPopularSpecialization;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDate getDateOfMedicalVisit() {
        return dateOfMedicalVisit;
    }

    public void setDateOfMedicalVisit(LocalDate dateOfMedicalVisit) {
        this.dateOfMedicalVisit = dateOfMedicalVisit;
    }

    @Override
    public String toString() {
        return "Visits{" +
                "doctor=" + doctor +
                ", patient=" + patient +
                ", dateOfMedicalVisit='" + dateOfMedicalVisit + '\'' +
                '}';
    }
}
