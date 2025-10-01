package db;

import javax.print.Doc;

public class GenerateId {
    private static Long HospitalId=0L;

    public static Long getHospitalId(){
        return ++HospitalId;
    }

    private static Long DepartamentId=0L;

    public static Long getDepartamentId(){
        return ++DepartamentId;
    }
    private static Long DoctorId=0L;

    public static Long getDoctorId(){
        return ++DoctorId;
    }
    private static Long patientId=0L;

    public static Long getpatientId(){
        return ++patientId;
    }
}
