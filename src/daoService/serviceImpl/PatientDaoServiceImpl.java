package daoService.serviceImpl;

import daoService.PatientsDaoService;
import db.Database;
import models.Doctor;
import models.Hospital;
import models.Patient;

import java.awt.image.DataBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.DoubleBinaryOperator;

public class PatientDaoServiceImpl implements PatientsDaoService {
    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    hospital.setPatients(patients);

                    return "Patient succes added to Hospiatal with id" + id;
                }
            }
            throw new RuntimeException("Госпиталя с таким id нет!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return " ";
    }

    @Override
    public Patient getPatientById(Long id) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                for (Patient patient : hospital.getPatients()) {
                    if (patient.getId().equals(id)) {
                        return patient;
                    }
                }
            }
            throw new RuntimeException("Пациента с таким ID нет!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    @Override
    public Map<Integer, Patient> getPatientsByAge() {
        Map<Integer, Patient> sortedPatients = new TreeMap<>();
        for (Hospital hospital : Database.hospitalBase) {
            for (Patient patient : hospital.getPatients()) {
                sortedPatients.put(patient.getAge(), patient);
            }
        }
        return sortedPatients;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        for (Hospital hospital : Database.hospitalBase) {
            List<Patient> patients = new ArrayList<>(hospital.getPatients());
            for (int i = 0; i < patients.size(); i++) {
                for (int j = 0; j < patients.size() - 1; j++) {
                    boolean condition;
                    if (ascOrDesc.equalsIgnoreCase("asc")) {
                        condition = patients.get(j).getAge() > patients.get(j + 1).getAge();
                    } else {
                        condition = patients.get(j).getAge() < patients.get(j + 1).getAge();
                    }

                    if (condition) {
                        Patient temp = patients.get(j);
                        patients.set(j, patients.get(j + 1));
                        patients.set(j + 1, temp);
                    }
                }
            }
            return patients;
        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Patient patient) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                if (hospital.getId().equals(hospitalId)) {
                    List<Patient> patients = hospital.getPatients();
                    if (patients == null) {
                        patients = new ArrayList<>();
                    }
                    patients.add(patient);
                    hospital.setPatients(patients);
                    return "Patient successfully added to Hospital with Id " + hospitalId;
                }
            }
            throw new RuntimeException("Hospital with Id " + hospitalId + " not found!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return " ";
    }

    @Override
    public void removeById(Long id) {
        try {
            Patient toDelete = null;
            for (Hospital hospital : Database.hospitalBase) {
                for (Patient patient : hospital.getPatients()) {
                    if (patient.getId().equals(id)) {
                        toDelete = patient;
                        break;
                    }
                    if (toDelete != null) {
                        System.out.println("Patient with id" + id + " succes deleted");
                    }
                }
            }
            throw new RuntimeException("Not found patient with this " + id + " Id");
        } catch (Exception e) {
            System.out.println();
        }
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                for (Patient patient : hospital.getPatients()) {
                    if (patient.getId().equals(id)) {
                        patient.setId(newPatient.getId());
                        patient.setFirstName(newPatient.getFirstName());
                        patient.setLastName(newPatient.getLastName());
                        patient.setAge(newPatient.getAge());
                        patient.setGender(newPatient.getGender());

                        return "Patient with id:" + id + " succes updated";
                    }
                }
            }
            throw new RuntimeException("Not found patient with this " + id + " Id");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return " ";
    }
}

