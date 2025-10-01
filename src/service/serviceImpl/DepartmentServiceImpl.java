package service.serviceImpl;

import daoService.serviceImpl.DepartamentDaoServiceImpl;
import db.Database;
import models.Department;
import models.Hospital;
import service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {
    private final DepartamentDaoServiceImpl daoDepService = new DepartamentDaoServiceImpl();

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        try {
            for (Hospital hospital:Database.hospitalBase){
            if (hospital.getId().equals(id)){
                daoDepService.getAllDepartmentByHospital(id);
                }else{
                throw new RuntimeException("Такого отделения в этом Госпитале нет");
                }
            }
        } catch (Exception e){
                System.out.println(e.getMessage());
            }
            return null;

    }

    @Override
    public Department findDepartmentByName(String name) {
        try {
            for (Department department : Database.departmentBase) {
                if (department.getDepartmentName().equals(name)) {
                    return daoDepService.findDepartmentByName(name);
                }
            }throw new RuntimeException("Not found Department with this name:" + name);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Department department) {
        daoDepService.add(department);
        return "Departmen succes added!";
    }

    @Override
    public void removeById(Long id) {
        try {
            for (Department department : Database.departmentBase) {
                if (department.getId().equals(id)) {
                    daoDepService.removeById(id);
                }
            }throw new RuntimeException("Not found Department with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        try {
            for (Department department: Database.departmentBase) {
                if (department.getId().equals(id)) {
                    return daoDepService.updateById(id,newDepartment);
                }
            } throw new RuntimeException("Not found department with this id:" + id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }
    }