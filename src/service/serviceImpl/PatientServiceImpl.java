package service.serviceImpl;

import daoService.serviceImpl.PatientDaoServiceImpl;
import db.Database;
import models.Hospital;
import models.Patient;
import service.PatientService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class PatientServiceImpl implements PatientService {
    private final PatientDaoServiceImpl patientDaoService=new PatientDaoServiceImpl();
    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    return patientDaoService.addPatientsToHospital(id,patients);
                }
            }throw new RuntimeException("Not found Hospital with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public Patient getPatientById(Long id) {
        try {
            for (Patient patient: Database.patientsBase) {
                if (patient.getId().equals(id)) {
                    return patientDaoService.getPatientById(id);
                }
            }throw new RuntimeException("Not found patient with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
       return patientDaoService.getPatientsByAge();
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        try {
            for (Patient patient : Database.patientsBase) {
                if (ascOrDesc.equals("asc")) {
                   return patientDaoService.sortPatientsByAge(ascOrDesc);
                }
                else if (ascOrDesc.equals("Desc")){
                   return patientDaoService.sortPatientsByAge(ascOrDesc);
                }
                else {
                    throw new RuntimeException("Write only asc or Desc");
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Patient patient) {
        patientDaoService.add(patient);
        return "Patient succes added!";
    }

    @Override
    public void removeById(Long id) {
        try {
            for (Patient patient: Database.patientsBase) {
                if (patient.getId().equals(id)) {
                    patientDaoService.removeById(id);
                }
            }throw new RuntimeException("Not found patient with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        try {
            for (Patient patient: Database.patientsBase) {
                if (patient.getId().equals(id)) {
                    return patientDaoService.updateById(id,newPatient);
                }
            } throw new RuntimeException("Not found patient with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }
}
