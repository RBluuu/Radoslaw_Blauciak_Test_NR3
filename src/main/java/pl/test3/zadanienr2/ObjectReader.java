package pl.test3.zadanienr2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ObjectReader {

    public static List<Doctor> readFileDoctor(String path, String separator) {
        List<Doctor> doctors = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] date = line.split(separator);
                String type = date[0];
                if (type != null && !type.isEmpty()) {
                    String nip = date[5];
                        if (Doctor.findTaxIndentigicationNumber(doctors,nip) != null) {
                            continue;
                        }
                        Doctor doctor = new Doctor(Integer.parseInt(date[0]), date[1], date[2], date[3], LocalDate.parse(date[4]), nip, Long.parseLong(date[6]));
                        doctors.add(doctor);
                    }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return doctors;
    }

    public static List<Patient> readFilePatients(String path, String separator) {
        List<Patient> patients = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] date = line.split(separator);
                String type = date[0];
                if (type != null && !type.isEmpty()) {
                    Patient patient = new Patient(Integer.parseInt(date[0]), date[1], date[2], Long.parseLong(date[3]), date[4]);
                    patients.add(patient);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return patients;
    }

    public static List<Visit> readFileVisits(String path, String separator, List<Doctor> doctors, List<Patient> patients) {
        List<Visit> visits = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] date = line.split(separator);
                String type = date[0];
                if (type != null && !type.isEmpty()) {
                    int doctorID = Integer.parseInt(date[0]);
                    Doctor doctorFound = Doctor.findDoctorByPersonalIdentityNumber(doctors, doctorID);
                    int patientID = Integer.parseInt(date[1]);
                    Patient patientFound = Patient.findPatientByPersonalIdentityNumber(patients, patientID);
                    //lub id pacjenta / id lekarza w wizyty.txt ktore nie istnieje w lekarze.txt lub pacjenci.txt
                    if (patientFound == null || doctorFound == null) {
                        continue;
                    }
                    Visit visit = new Visit(doctorFound, patientFound, LocalDate.parse(date[2], DateTimeFormatter.ofPattern("yyyy-M-d")));
                    visits.add(visit);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return visits;
    }
}