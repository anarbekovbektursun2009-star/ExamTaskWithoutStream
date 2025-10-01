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
        hospitalDaoService.addHospital(hospital);
        return "Hospital succes added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    return hospitalDaoService.findHospitalById(id);
                }
            }throw new RuntimeException("Not found Hospital with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
       return hospitalDaoService.getAllHospital();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    return hospitalDaoService.getAllPatientFromHospital(id);
                }
            }throw new RuntimeException("Not found Hospital with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteHospitalById(Long id) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    return hospitalDaoService.deleteHospitalById(id);
                }
            }throw new RuntimeException("Not found Hospital with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getAddress().equals(address)) {
                    return hospitalDaoService.getAllHospitalByAddress(address);
                }
            } throw new RuntimeException("Not found Hospital with this address:" + address);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

}
