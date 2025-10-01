package daoService;

import models.Patient;

import java.util.List;
import java.util.Map;

public interface PatientsDaoService extends GenericDaoService<Patient>{
    String addPatientsToHospital(Long id, List<Patient> patients);
    Patient getPatientById(Long id);
    Map<Integer, Patient> getPatientsByAge();
    List<Patient> sortPatientsByAge(String ascOrDesc);
}
