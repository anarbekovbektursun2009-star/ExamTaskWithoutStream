package daoService.serviceImpl;

import daoService.DepartamentDaoService;
import db.Database;
import models.Department;
import models.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DepartamentDaoServiceImpl implements DepartamentDaoService  {

    @Override
    public List<Department> getAllDepartmentByHospital(Long hospid) {
        try {
            for (Hospital hospital : Database.hospitalBase) {
                if (hospital.getId().equals(hospid)) {
                    return hospital.getDepartments();
                }
            }
            throw new RuntimeException("Госпиталя с таким id нет!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Department findDepartmentByName(String name) {
        try {
        for (Hospital hospital:Database.hospitalBase){
            for (Department department: hospital.getDepartments()){
                if (department.getDepartmentName().equals(name)){
                    return department;
                }
            }
        } throw new RuntimeException("Такого департамента нет! Введите правильное название!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Long hospitalId,Department department) {
        try {
        for (Hospital hospital : Database.hospitalBase) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getDepartments().add(department);
                return "Department successfully added!";
            }
        }throw new RuntimeException("Hospital with id " + hospitalId +" not found!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return " ";
    }

    @Override
    public void removeById(Long id) {
        try {
        Department toDelete=null;
        for (Hospital hospital:Database.hospitalBase){
              for (Department department:hospital.getDepartments()){
                    if (department.getId().equals(id)){
                      toDelete = department;
                      break;
                    }
                   if (toDelete != null) {

                System.out.println("Department with id" + id + " succes deleted");
                   }
              }
        }throw new RuntimeException("Not found departmnet with this "+id+" Id");
        }catch (Exception e){
            System.out.println();
        }
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        try {
        for (Hospital hospital: Database.hospitalBase){
        for (Department department:hospital.getDepartments()){
            if (department.getId().equals(id)){
                department.setId(newDepartment.getId());
                department.setDepartmentName(newDepartment.getDepartmentName());
                return "Department with id:"+id+" succes updated";
            }
        }
        }throw new RuntimeException("Not found departmnet with this "+id+" Id");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return " ";
    }
}

