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
    public List<Department> getAllDepartmentByHospital(Long hospid) {
       return daoDepService.getAllDepartmentByHospital(hospid);
    }

    @Override
    public Department findDepartmentByName(String name) {
       return daoDepService.findDepartmentByName(name);
    }

    @Override
    public String add(Long hospitalId,Department department) {
        return daoDepService.add(hospitalId,department);
    }

    @Override
    public void removeById(Long id) {
        daoDepService.removeById(id);
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        return daoDepService.updateById(id,newDepartment);
    }
}