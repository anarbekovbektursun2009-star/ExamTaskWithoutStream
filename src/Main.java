
import daoService.DoctorDaoService;
import daoService.PatientsDaoService;
import daoService.serviceImpl.DoctorDaoServiceImpl;
import daoService.serviceImpl.PatientDaoServiceImpl;
import db.Database;
import db.GenerateId;
import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.*;
import service.serviceImpl.DepartmentServiceImpl;
import service.serviceImpl.DoctorServiceImpl;
import service.serviceImpl.HospitalServiceImpl;
import service.serviceImpl.PatientServiceImpl;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        HospitalDaoService hospitalHospitalDaoService=new HospitalDaoServiceImpl();
//        DepartamentDaoService departamentDaoService=new DepartamentDaoServiceImpl();
//        DoctorDaoService doctorDaoService=new DoctorDaoServiceImpl();
//        PatientsDaoService patientsDaoService=new PatientDaoServiceImpl();
//
//////        ADD
//
//////        Find by ID
////        System.out.println(hospitalHospitalDaoService.findHospitalById(2L));
//////        Get All
////        System.out.println(hospitalHospitalDaoService.getAllHospital());
//////        Get All Patient from hospital ID
////        System.out.println(hospitalHospitalDaoService.getAllPatientFromHospital(2L));
//////        Get All hospital by Addres
////        System.out.println(hospitalHospitalDaoService.getAllHospitalByAddress("addres2"));
//////        Remove by iD
////        hospitalHospitalDaoService.removeById(1L);
////        System.out.println(hospitalHospitalDaoService.getAllHospital());
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor1", "Doctor1Name", Gender.MALE, 4)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor2", "Doctor2Name", Gender.FEMALE, 7)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor3", "Doctor3Name", Gender.FEMALE, 4)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor4", "Doctor4Name", Gender.MALE, 20)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor5", "Doctor5Name", Gender.FEMALE, 8)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor6", "Doctor6Name", Gender.MALE, 2)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor7", "Doctor7Name", Gender.FEMALE, 3)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor8", "Doctor8Name", Gender.MALE, 7)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor9", "Doctor9Name", Gender.FEMALE, 7)));
//        System.out.println(doctorDaoService.add(new Doctor(GenerateId.getDoctorId(), "Doctor10", "Doctor10Name", Gender.MALE, 18)));
//
//        List<Long> hirurgs =new ArrayList<>();
//        hirurgs.add(0,4L);
//        hirurgs.add(1,18L);
//        List<Long>kardios=new ArrayList<>();
//        kardios.add(0,1L);
//        kardios.add(1,2L);
//        kardios.add(2,8L);
//        kardios.add(3,9L);
//
//        System.out.println(departamentDaoService.add(new Department(GenerateId.getDepartamentId(), "Хирургия", null)));
//        System.out.println(departamentDaoService.add(new Department(GenerateId.getDepartamentId(), "Кардиологи", null)));
//
//        System.out.println(doctorDaoService.assignDoctorToDepartment(1L, hirurgs));
//        departamentDaoService.removeById(1L);
//        System.out.println(departamentDaoService.findDepartmentByName("Хирургия"));
//        System.out.println(departamentDaoService.findDepartmentByName("Кардиологи"));
//        System.out.println(hospitalHospitalDaoService.addHospital(new Hospital(GenerateId.getHospitalId(), "Name1Hospital", "Addres1Hosp", null, null, null)));
//
//          List<Patient>patients=new ArrayList<>();
//        patients.add(new Patient(GenerateId.getpatientId(),"Name1","Name12",18,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Name123","Name12343",19,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Name1","Name12",20,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"N34ame1","Name12",8,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Na3me1","Nam4e12",38,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Nam8e1","Name12",32,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Na4me1","Na86me12",97,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Na4me1","Na55me12",12,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Nam6e1","N5634ame12",67,Gender.MALE));
//        patients.add(new Patient(GenerateId.getpatientId(),"Nam5e1","Name12",42,Gender.MALE));
//        System.out.println(patientsDaoService.addPatientsToHospital(1L, patients));
//        System.out.println(hospitalHospitalDaoService.getAllHospital());
//        System.out.println(patientsDaoService.getPatientById(10L));
//        System.out.println(patientsDaoService.getPatientsByAge());
//
//        System.out.println(patientsDaoService.sortPatientsByAge("Desc"));

//     TODO
          PatientService patientService=new PatientServiceImpl();
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Name1", "Name11", 23, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "qwe2", "qwe22", 20, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "asa3", "asa33", 26, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "zxc4", "zxc44", 78, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "dffd5", "dffd55", 24, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "poik6", "poik65", 90, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "lmknmnk7", "lmknmnk77", 19, Gender.MALE)));
//        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "bmnbnmmb8", "bmnbnmmb88", 33, Gender.MALE)));
//        System.out.println(patientService.getPatientByAge());
//        System.out.println("Get Patient by Id");
//        System.out.println(patientService.getPatientById(1L));
//        System.out.println(patientService.sortPatientsByAge("Desc"));
//        patientService.removeById(2L);
//        System.out.println(patientService.getPatientByAge());
//        System.out.println("Update By Id");
//        System.out.println(patientService.updateById(3L, new Patient(2L, "FirsName2", "LastName2", 15, Gender.MALE)));
//        System.out.println(patientService.getPatientByAge());



//      TODO
          DepartmentService departmentService=new DepartmentServiceImpl();
//        System.out.println(departmentService.add(new Department(1L, "DepName", null)));
//        System.out.println(departmentService.add(new Department(2L, "Dep2Name", null)));
//        System.out.println(departmentService.add(new Department(3L, "Dep3Name", null)));
//        System.out.println(departmentService.add(new Department(4L, "Dep4Name", null)));
//        System.out.println(departmentService.add(new Department(5L, "Dep5Name", null)));
//        System.out.println(departmentService.findDepartmentByName("Dep4Name"));
//        departmentService.removeById(2L);
//        System.out.println(departmentService.findDepartmentByName("Dep2Name"));
//        System.out.println("Update by Id");
//        System.out.println(departmentService.findDepartmentByName("DepName"));
//        System.out.println(departmentService.findDepartmentByName("Dep2Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep3Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep4Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep5Name"));
//        System.out.println(departmentService.updateById(3L, new Department(2L, "NewName2", null)));
//        System.out.println(departmentService.findDepartmentByName("NewName2"));
//        System.out.println(departmentService.findDepartmentByName("DepName"));
//        System.out.println(departmentService.findDepartmentByName("Dep2Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep3Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep4Name"));
//        System.out.println(departmentService.findDepartmentByName("Dep5Name"));


//   TODO
          DoctorService doctorService=new DoctorServiceImpl();
//        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name1","Last1Name",Gender.MALE,2)));
//        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name2","Last2Name",Gender.FEMALE,12)));
//        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name3","Last3Name",Gender.MALE,29)));
//        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name4","Last4Name",Gender.FEMALE,20)));
//        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name5","Last5Name",Gender.MALE,17)));
//        System.out.println(doctorService.findDoctorById(1L));
//        System.out.println(doctorService.findDoctorById(2L));
//        System.out.println(doctorService.findDoctorById(3L));
//        System.out.println(doctorService.findDoctorById(4L));
//        System.out.println(doctorService.findDoctorById(5L));
//        doctorService.removeById(2L);
//        System.out.println(doctorService.findDoctorById(2L));
//        System.out.println(doctorService.findDoctorById(1L));
//        System.out.println(doctorService.findDoctorById(2L));
//        System.out.println(doctorService.findDoctorById(3L));
//        System.out.println(doctorService.findDoctorById(4L));
//        System.out.println(doctorService.findDoctorById(5L));
//        System.out.println("Update by ID");
//        System.out.println(doctorService.updateById(5L, new Doctor(2L, "New2Name", "New2LastName", Gender.MALE, 20)));
//        System.out.println(doctorService.findDoctorById(1L));
//        System.out.println(doctorService.findDoctorById(2L));
//        System.out.println(doctorService.findDoctorById(3L));
//        System.out.println(doctorService.findDoctorById(4L));
//        System.out.println(doctorService.findDoctorById(5L));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name1Doc","Last1NameDoc",Gender.MALE,2)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name2Doc","Last2NameDoc",Gender.MALE,7)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name3Doc","Last3NameDoc",Gender.MALE,8)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name4Doc","Last4NameDoc",Gender.MALE,6)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name5Doc","Last5NameDoc",Gender.MALE,19)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name6Doc","Last6NameDoc",Gender.MALE,5)));
        System.out.println(doctorService.add(new Doctor(GenerateId.getDoctorId(),"Name7Doc","Last7NameDoc",Gender.MALE,9)));

        System.out.println(departmentService.add(new Department(GenerateId.getDepartamentId(), "Dep1Name", null)));
        System.out.println(departmentService.add(new Department(GenerateId.getDepartamentId(), "Dep2Name", null)));
        System.out.println(departmentService.add(new Department(GenerateId.getDepartamentId(), "Dep3Name", null)));

        List<Long>longs=new ArrayList<>();
        longs.add(1L);
        longs.add(4L);
        longs.add(6L);
        longs.add(2L);
        System.out.println(doctorService.assignDoctorToDepartment(2L, longs));
        System.out.println(departmentService.findDepartmentByName("Dep2Name"));



        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae1", "LastName1", 19, Gender.MALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae2", "LastName2", 12, Gender.FEMALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae3", "LastName3", 32, Gender.MALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae4", "LastName4", 56, Gender.MALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae5", "LastName5", 37, Gender.FEMALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae6", "LastName6", 11, Gender.MALE)));
        System.out.println(patientService.add(new Patient(GenerateId.getpatientId(), "Nmae7", "LastName7", 89, Gender.MALE)));
        HospitalService hospitalService=new HospitalServiceImpl();
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital1Name", "address1", null, null, null)));
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital2Name", "address2", null, null, null)));
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital3Name", "address3", null, null, null)));
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital4Name", "address4", null, null, null)));
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital5Name", "address5", null, null, null)));
        System.out.println(hospitalService.addHospital(new Hospital(GenerateId.getHospitalId(), "Hospital6Name", "address6", null, null, null)));
        System.out.println(patientService.addPatientsToHospital(2L, Database.patientsBase));
        System.out.println(hospitalService.findHospitalById(3L));
        System.out.println(hospitalService.getAllHospital());
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");

        System.out.println(hospitalService.getAllPatientFromHospital(3L));

        System.out.println(hospitalService.deleteHospitalById(4L));
        System.out.println(hospitalService.getAllHospitalByAddress("address3"));





    }
}