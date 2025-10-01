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
        for (Hospital hospital:Database.hospitalBase){
            if(hospital.getId().equals(id)){
                hospital.setPatients(patients);
                Database.patientsBase.addAll(patients);
            }
        }
        return "Patient succes added to Hospiatal with id"+id;
    }

    @Override
    public Patient getPatientById(Long id) {
        for (Patient patient: Database.patientsBase){
            if (patient.getId().equals(id)){
                return patient;
            }
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientsByAge() {
        Map<Integer, Patient> sortedPatients = new TreeMap<>();
        for (Patient patient : Database.patientsBase) {
            sortedPatients.put(patient.getAge(), patient);
        }
        return sortedPatients;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> patients = new ArrayList<>(Database.patientsBase);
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

    @Override
    public String add(Patient patient) {
        Database.patientsBase.add(patient);
        return "Patient succes added to Databse";
    }

    @Override
    public void removeById(Long id) {
        Patient toDelete=null;
        for (Patient patient:Database.patientsBase){
            if (patient.getId().equals(id)){
                toDelete = patient;
                break;
            }
        }
        if (toDelete != null) {
            Database.patientsBase.remove(toDelete);
            System.out.println("Patient by id" + id + " succes deleted");
        }
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        for(Patient patient:Database.patientsBase){
            if (patient.getId().equals(id)){
                patient.setId(newPatient.getId());
                patient.setFirstName(newPatient.getFirstName());
                patient.setLastName(newPatient.getLastName());
                patient.setAge(newPatient.getAge());
                patient.setGender(newPatient.getGender());
            }
        }
        return "Patient with id:"+id+" succes updated";
    }
    }

