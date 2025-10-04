package service.serviceImpl;

import daoService.serviceImpl.DoctorDaoServiceImpl;
import db.Database;
import models.Department;
import models.Doctor;
import models.Hospital;
import service.DoctorService;

import javax.xml.crypto.Data;
import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    private final DoctorDaoServiceImpl doctorDaoService=new DoctorDaoServiceImpl();
    @Override
    public Doctor findDoctorById(Long id) {
        return doctorDaoService.findDoctorById(id);
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        return doctorDaoService.assignDoctorToDepartment(departmentId,doctorsId);
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        return doctorDaoService.getAllDoctorsByHospitalId(id);
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        return doctorDaoService.getAllDoctorsByDepartmentId(id);
    }

    @Override
    public String add(Long hospitalId,Doctor doctor) {
        return doctorDaoService.add(hospitalId,doctor);
    }

    @Override
    public void removeById(Long id) {
        doctorDaoService.removeById(id);
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        return doctorDaoService.updateById(id,newDoctor);
    }
}
