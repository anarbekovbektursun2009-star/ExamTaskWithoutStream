package daoService.serviceImpl;

import daoService.DoctorDaoService;
import db.Database;
import models.Department;
import models.Doctor;
import models.Hospital;

import javax.print.Doc;
import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.List;

public class DoctorDaoServiceImpl implements DoctorDaoService {
    @Override
    public Doctor findDoctorById(Long id) {
        for (Doctor doctor:Database.doctortBase){
            if (doctor.getId().equals(id)){
                return doctor;
            }
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        for (Hospital hospital : Database.hospitalBase) {
            for (Department department : hospital.getDepartments()) {
                if (department.getId().equals(departmentId)) {
                    if (department.getDoctors() == null) {
                        department.setDoctors(new ArrayList<>()); // null болбош үчүн
                    }

                    List<Doctor> doctorsToAssign = new ArrayList<>();
                    for (Long docId : doctorsId) {
                        Doctor doctor = findDoctorById(docId); // бул методду сен иштеп чыгышың керек
                        if (doctor != null) {
                            // Дубликат чыкпаш үчүн текшерүү
                            if (!department.getDoctors().contains(doctor)) {
                                doctorsToAssign.add(doctor);
                            }
                        } else {
                            System.out.println("Doctor with id " + docId + " not found!");
                        }
                    }

                    if (doctorsToAssign.isEmpty()) {
                        return "No doctors assigned. All doctor IDs were invalid or already exist.";
                    }

                    department.getDoctors().addAll(doctorsToAssign);
                    return "Doctors successfully assigned to department " + department.getDepartmentName();
                }
            }
        }
        return "Department with id " + departmentId + " not found!";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital hospital:Database.hospitalBase){
            if (hospital.getId().equals(id)){
                return hospital.getDoctors();
            }
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Department department:Database.departmentBase){
            if (department.getId().equals(id)){
                return department.getDoctors();
            }
        }
        return null;
    }

    @Override
    public String add(Doctor doctor) {
        Database.doctortBase.add(doctor);
        return "Doctor succes added";
    }

    @Override
    public void removeById(Long id) {
        Doctor toDelete=null;
        for (Doctor doctor:Database.doctortBase){
            if (doctor.getId().equals(id)){
                toDelete = doctor;
                break;
            }
        }
        if (toDelete != null) {
            Database.doctortBase.remove(toDelete);
            System.out.println("Doctor by id" + id + " succes deleted");
        }
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        for(Doctor doctor:Database.doctortBase){
            if (doctor.getId().equals(id)){
                doctor.setId(newDoctor.getId());
                doctor.setFirstName(newDoctor.getFirstName());
                doctor.setLastName(newDoctor.getLastName());
                doctor.setGender(newDoctor.getGender());
                doctor.setExperienceYear(newDoctor.getExperienceYear());
            }
        }
        return "Doctor with id:"+id+" succes updated";
    }
}
