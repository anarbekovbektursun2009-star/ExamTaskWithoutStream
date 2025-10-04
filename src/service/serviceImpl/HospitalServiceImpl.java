package service.serviceImpl;

import daoService.serviceImpl.HospitalDaoServiceImpl;
import db.Database;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.HospitalService;

import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {
   private final HospitalDaoServiceImpl hospitalDaoService=new HospitalDaoServiceImpl();
    @Override
    public String addHospital(Hospital hospital) {
       return hospitalDaoService.addHospital(hospital);
    }

    @Override
    public Hospital findHospitalById(Long id) {
        return hospitalDaoService.findHospitalById(id);
    }

    @Override
    public List<Hospital> getAllHospital() {
       return hospitalDaoService.getAllHospital();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        return hospitalDaoService.getAllPatientFromHospital(id);
    }

    @Override
    public String deleteHospitalById(Long id) {
       return hospitalDaoService.deleteHospitalById(id);
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
      return hospitalDaoService.getAllHospitalByAddress(address);
    }

}
