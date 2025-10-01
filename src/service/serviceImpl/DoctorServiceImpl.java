package service.serviceImpl;

import daoService.serviceImpl.DoctorDaoServiceImpl;
import db.Database;
import models.Department;
import models.Doctor;
import models.Hospital;
import service.DoctorService;

import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    private final DoctorDaoServiceImpl doctorDaoService=new DoctorDaoServiceImpl();
    @Override
    public Doctor findDoctorById(Long id) {
        try {
            for (Doctor doctor: Database.doctortBase) {
                if (doctor.getId().equals(id)) {
                    return doctorDaoService.findDoctorById(id);
                }
            }throw new RuntimeException("Not found Doctor with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        doctorDaoService.assignDoctorToDepartment(departmentId,doctorsId);
        return "Doctors succes added to departament with id:"+departmentId;
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        try {
            for (Hospital hospital: Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    return doctorDaoService.getAllDoctorsByHospitalId(id);
                } else {
                    throw new RuntimeException("Not found hospital with this id:" + id);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        try {
            for (Department department: Database.departmentBase) {
                if (department.getId().equals(id)) {
                    return doctorDaoService.getAllDoctorsByDepartmentId(id);
                } else {
                    throw new RuntimeException("Not found department with this id:" + id);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Doctor doctor) {
        doctorDaoService.add(doctor);
        return "";
    }

    @Override
    public void removeById(Long id) {
        try {
            for (Doctor doctor: Database.doctortBase) {
                if (doctor.getId().equals(id)) {
                    doctorDaoService.removeById(id);
                }
            }throw new RuntimeException("Not found Doctor with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        try {
            for (Doctor doctor: Database.doctortBase) {
                if (doctor.getId().equals(id)) {
                    doctorDaoService.updateById(id,newDoctor);
                }
            }throw new RuntimeException("Not found Doctor with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }
}
