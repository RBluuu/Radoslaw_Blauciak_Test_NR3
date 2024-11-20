package pl.test3.zadanienr2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Patient {
    private int identificationNumberOfPatient;
    private String lastName;
    private String firstName;
    private long personalIdentityNumber;
    private String dayOfBirthday;
    private List<Visit> visits = new ArrayList<>();

    public Patient(int identificationNumberOfPatient, String lastName, String firstName, long personalIdentityNumber, String dayOfBirthday) {
        this.identificationNumberOfPatient = identificationNumberOfPatient;
        this.lastName = lastName;
        this.firstName = firstName;
        this.personalIdentityNumber = personalIdentityNumber;
        this.dayOfBirthday = dayOfBirthday;
    }

    //- znajdź pacjenta który miał najwięcej wizyt
    public static List<Patient> findPatientWithMostVisits(List<Patient> patientList) {
        List<Patient> newList = new ArrayList<>();
        int maxVisits = 0;
        for (Patient patient : patientList) {
            if (patient.visits.size() > maxVisits) {
                maxVisits = patient.visits.size();
            }
        }
        for (Patient patient : patientList) {
            if (patient.visits.size() == maxVisits) {
                newList.add(patient);
            }
        }
        return newList;
    }

    // Funkcja zwracająca pacjentów, którzy byli u co najmniej 5 różnych lekarzy
    public static List<Patient> findPatientWhoWasXTimesInOtherDoctors(List<Visit> visitList, int numberOfDoctors) {
        List<Patient> newList = new ArrayList<>();
        for (Visit visit : visitList) {
            Patient patient = visit.getPatient();
            Set<Doctor> uniqueDoctors = new HashSet<>();
            for (Visit v : patient.getVisits()) {
                uniqueDoctors.add(v.getDoctor());
            }
            if (uniqueDoctors.size() >= numberOfDoctors) {
                if (!newList.contains(patient)) {
                    newList.add(patient);
                }
            }
        }
        return newList;
    }

    public static Patient findPatientByPersonalIdentityNumber(List<Patient> patientList, int id) {
        for (Patient patient : patientList) {
            if (patient.getIdentificationNumberOfPatient() == id) {
                return patient;
            }
        }
        return null;
    }

    public int getIdentificationNumberOfPatient() {
        return identificationNumberOfPatient;
    }

    public void setIdentificationNumberOfPatient(int identificationNumberOfPatient) {
        this.identificationNumberOfPatient = identificationNumberOfPatient;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public long getPersonalIdentityNumber() {
        return personalIdentityNumber;
    }

    public void setPeronalIdentityNumber(long peronalIdentityNumber) {
        this.personalIdentityNumber = peronalIdentityNumber;
    }

    public String getDayOfBirthday() {
        return dayOfBirthday;
    }

    public void setDayOfBirthday(String dayOfBirthday) {
        this.dayOfBirthday = dayOfBirthday;
    }

    public List<Visit> getVisits() {
        return visits;
    }

    public void setVisits(List<Visit> visits) {
        this.visits = visits;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "identificationNumberOfPatient=" + identificationNumberOfPatient +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", peronalIdentityNumber=" + personalIdentityNumber +
                ", dayOfBirthday=" + dayOfBirthday +
                '}';
    }
}
