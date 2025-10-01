package daoService;

import models.Department;

import java.util.List;

public interface DepartamentDaoService extends GenericDaoService<Department>{
    List<Department> getAllDepartmentByHospital(Long id);
    Department findDepartmentByName(String name);
}
