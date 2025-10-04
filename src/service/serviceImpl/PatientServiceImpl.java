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
      return patientDaoService.addPatientsToHospital(id,patients);
    }

    @Override
    public Patient getPatientById(Long id) {
       return patientDaoService.getPatientById(id);

    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
       return patientDaoService.getPatientsByAge();
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        return patientDaoService.sortPatientsByAge(ascOrDesc);
    }

    @Override
    public String add(Long hospitalId,Patient patient) {
        return patientDaoService.add(hospitalId, patient);
    }

    @Override
    public void removeById(Long id) {
        patientDaoService.removeById(id);
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        return patientDaoService.updateById(id,newPatient);
    }
}
