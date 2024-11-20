package pl.test3.zadanienr2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Doctor {
    private int identificationNumberOfDoctor;
    private String lastName;
    private String firstName;
    private String specialization;
    private LocalDate dayOfBirthday;
    private String taxIdentigicationNumber;
    private long personalIdentityNumber;
    private List<Visit> visits = new ArrayList<>();

    public Doctor(int identificationNumberOfDoctor, String lastName, String firstName, String specialization, LocalDate dayOfBirthday, String taxIdentigicationNumber, long personalIdentityNumber) {
        this.identificationNumberOfDoctor = identificationNumberOfDoctor;
        this.lastName = lastName;
        this.firstName = firstName;
        this.specialization = specialization;
        this.dayOfBirthday = dayOfBirthday;
        this.taxIdentigicationNumber = taxIdentigicationNumber;
        this.personalIdentityNumber = personalIdentityNumber;
    }

    //- znajdź lekarza ktory miał najwięcej wizyt
    public static List<Doctor> findDoctorWithMostVisits(List<Doctor> doctorList) {
        List<Doctor> newList = new ArrayList<>();
        int maxVisits = 0;
        for (Doctor doctor : doctorList) {
            if (doctor.visits.size() > maxVisits) {
                maxVisits = doctor.visits.size();
            }
        }
        for (Doctor doctor : doctorList) {
            if (doctor.visits.size() == maxVisits) {
                newList.add(doctor);
            }
        }
        return newList;
    }

    //wypisz top 5 najstarszych lekarzy
    public static List<Doctor> topXOldestDoctors(List<Doctor> doctorList, int topX) {
        List<Doctor> doctors = new ArrayList<>(doctorList);
        doctors.sort(Comparator.comparing(Doctor::getDayOfBirthday));
        if (doctors.size() < topX) {
            return doctors;
        }
        return doctors.subList(0,topX);
    }

    //wypisz top 5 lekarzy co mieli najwiecej wizyt
    public static List<Doctor> topXDotrosWithHighestNumberOfVisits(List<Doctor> doctorList,int topX) {
        List<Doctor> doctors = new ArrayList<>(doctorList);
        doctors.sort((d1, d2) -> Integer.compare(d2.getVisits().size(), d1.getVisits().size()));
        if (doctors.size() < topX) {
            return doctors;
        }
        return doctors.subList(0,topX);
    }

    // zwroc lekarzy ktorzy przyjeli tylko jednego pacjenta
    public static List<Doctor> findDoctorsWithXVisit(List<Doctor> doctorList, int numberOfVisits) {
        List<Doctor> doctorsWithOneVisit = new ArrayList<>();
        for (Doctor doctor : doctorList) {
            if (doctor.getVisits().size() == numberOfVisits) {
                doctorsWithOneVisit.add(doctor);
            }
        }
        return doctorsWithOneVisit;
    }

    public static Doctor findTaxIndentigicationNumber(List<Doctor> doctorList, String taxIdentigicationNumber) {
        for (Doctor doctor : doctorList) {
            if (doctor.getTaxIdentigicationNumber().equals(taxIdentigicationNumber)) {
                return doctor;
            }
        }
        return null;
    }

    public static Doctor findDoctorByPersonalIdentityNumber(List<Doctor> doctorList, int id) {
        for (Doctor doctor : doctorList) {
            if (doctor.getIdentificationNumberOfDoctor() == id) {
                return doctor;
            }
        }
        return null;
    }

    public int getIdentificationNumberOfDoctor() {
        return identificationNumberOfDoctor;
    }

    public void setIdentificationNumberOfDoctor(int identificationNumberOfDoctor) {
        this.identificationNumberOfDoctor = identificationNumberOfDoctor;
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

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public LocalDate getDayOfBirthday() {
        return dayOfBirthday;
    }

    public void setDayOfBirthday(LocalDate dayOfBirthday) {
        this.dayOfBirthday = dayOfBirthday;
    }

    public String getTaxIdentigicationNumber() {
        return taxIdentigicationNumber;
    }

    public void setTaxIdentigicationNumber(String taxIdentigicationNumber) {
        this.taxIdentigicationNumber = taxIdentigicationNumber;
    }

    public long getPeronalIdentityNumber() {
        return personalIdentityNumber;
    }

    public void setPersonalIdentityNumber(long personalIdentityNumber) {
        this.personalIdentityNumber = personalIdentityNumber;
    }

    public List<Visit> getVisits() {
        return visits;
    }

    public void setVisits(List<Visit> visits) {
        this.visits = visits;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "identificationNumberOfDoctor=" + identificationNumberOfDoctor +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", specialization='" + specialization + '\'' +
                ", dayOfBirthday=" + dayOfBirthday +
                ", taxIdentigicationNumber=" + taxIdentigicationNumber +
                ", peronalIdentityNumber=" + personalIdentityNumber +
                '}';
    }
}
