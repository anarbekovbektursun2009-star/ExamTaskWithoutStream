package daoService.serviceImpl;

import daoService.HospitalDaoService;
import db.Database;
import models.Hospital;
import models.Patient;

import java.util.*;

public class HospitalDaoServiceImpl implements HospitalDaoService {

    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitalBase.add(hospital);
        return "Succes added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital hospital:Database.hospitalBase){
            if(hospital.getId().equals(id)){
                return hospital;
            }
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitalBase;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        for (Hospital hospital:Database.hospitalBase){
            if (hospital.getId().equals(id)){
                return hospital.getPatients();
            }
        }
        return null;
    }


    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> result = new LinkedHashMap<>();



        for (int i = 0; i < Database.hospitalBase.size() - 1; i++) {
            for (int j = i + 1; j < Database.hospitalBase.size(); j++) {
                if (Database.hospitalBase.get(i).getAddress().compareTo(Database.hospitalBase.get(j).getAddress()) > 0) {
                    Hospital temp = Database.hospitalBase.get(i);
                    Database.hospitalBase.set(i,Database.hospitalBase.get(j));
                    Database.hospitalBase.set(j, temp);
                }
            }
        }

        for (Hospital hospital : Database.hospitalBase) {
            if (hospital.getAddress().equals(address)) {
                result.put(String.valueOf(hospital.getId()), hospital);
            }
        }

        return result;
    }


    @Override
    public String deleteHospitalById(Long id) {
        Hospital toDelete=null;
        for (Hospital hospital:Database.hospitalBase){
            if (hospital.getId().equals(id)){
                toDelete = hospital;
                break;
            }
        }
        if (toDelete != null) {
            Database.hospitalBase.remove(toDelete);
            return "Hospital by id"+id+" succes deleted";
        }
        return null;
    }

}
