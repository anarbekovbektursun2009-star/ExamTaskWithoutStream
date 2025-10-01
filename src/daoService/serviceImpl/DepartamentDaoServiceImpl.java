package daoService.serviceImpl;

import daoService.DepartamentDaoService;
import db.Database;
import models.Department;
import models.Hospital;

import java.util.List;

public class DepartamentDaoServiceImpl implements DepartamentDaoService  {

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital hospital:Database.hospitalBase){
            if (hospital.getId().equals(id)){
                return hospital.getDepartments();
            }
        }
        return null;
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Department department: Database.departmentBase){
            if (department.getDepartmentName().equals(name)){
                return department;
            }
        }
        return null;
    }

    @Override
    public String add(Department department) {
        Database.departmentBase.add(department);
        return "Department succes added!";
    }

    @Override
    public void removeById(Long id) {
        Department toDelete=null;
        for (Department department :Database.departmentBase){
            if (department.getId().equals(id)){
                toDelete = department;
                break;
            }
        }
        if (toDelete != null) {
            Database.departmentBase.remove(toDelete);
            System.out.println("Department with id" + id + " succes deleted");
        }
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        for (Department department:Database.departmentBase){
            if (department.getId().equals(id)){
                department.setId(newDepartment.getId());
                department.setDepartmentName(newDepartment.getDepartmentName());
            }
        }
        return "Department with id:"+id+" succes updated";
    }
}

