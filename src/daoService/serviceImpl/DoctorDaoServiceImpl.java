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
        try {
            for (Hospital hospital : Database.hospitalBase) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(id)) {
                        return doctor;
                    }
                }
            }
            throw new RuntimeException("Доктора с таким ID нет!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(departmentId)) {
                        for (Doctor doctor : hospital.getDoctors()) {
                            if (doctorsId.contains(doctor.getId())) {
                                department.getDoctors().add(doctor);
                            }
                        }
                        return "Doctors successfully added to department with id " + departmentId;
                    }
                }
            }
            throw new RuntimeException("Department with id " + departmentId + " not found.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "Error occurred while assigning doctors to department.";
        }
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                if (hospital.getId().equals(id)) {
                    if (hospital.getDoctors()==null||hospital.getDoctors().isEmpty()) {
                        System.out.println("В этом госпитале докторов пока нет.");
                        return new ArrayList<>();
                    }
                    return hospital.getDoctors();
                }
            }
            throw new RuntimeException ("Госпиталя с таким айди нет!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        try {
            for (Hospital hospital: Database.hospitalBase){
                for (Department department : hospital.getDepartments()) {
                if (department.getId().equals(id)) {
                    if (department.getDoctors() == null || department.getDoctors().isEmpty()) {
                        throw new RuntimeException("В этом департаменте докторов пока нет.");
                    }
                    return department.getDoctors();
                }
            }
            }
            throw new RuntimeException("Департамента с таким айди нет!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                if (hospital.getId().equals(hospitalId)) {
                    List<Doctor> doctors = hospital.getDoctors();
                    if (doctors == null) {
                        doctors = new ArrayList<>();
                        hospital.setDoctors(doctors);
                    }
                    doctors.add(doctor);
                    return "Doctor successfully added!";
                }
            }

            throw new RuntimeException("Hospital with id " + hospitalId + " not found!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void removeById(Long id) {
        try {
            Doctor toDelete=null;
            for (Hospital hospital:Database.hospitalBase){
                for (Doctor doctor:hospital.getDoctors()){
                    if (doctor.getId().equals(id)){
                        toDelete = doctor;
                        break;
                    }
                    if (toDelete!=null) {
                        System.out.println("Doctor with id" + id + " succes deleted");
                    }
                }
            }throw new RuntimeException("Not found doctor with this "+id+" Id");
        }catch (Exception e){
            System.out.println();
        }
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        try {
        for (Hospital hospital:Database.hospitalBase){
        for(Doctor doctor:hospital.getDoctors()){
            if (doctor.getId().equals(id)){
                doctor.setId(newDoctor.getId());
                doctor.setFirstName(newDoctor.getFirstName());
                doctor.setLastName(newDoctor.getLastName());
                doctor.setGender(newDoctor.getGender());
                doctor.setExperienceYear(newDoctor.getExperienceYear());

                return "Doctor with id:"+id+" succes updated";
            }
        }
         }throw new RuntimeException("Not found doctor with this "+id+" Id");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        return " ";
    }
}
