package db;

public class GenerateId {
    private static Long hospitalId = 0L;
    private static Long departmentId = 0L;
    private static Long doctorId = 0L;
    private static Long patientId = 0L;

    public static Long getHospitalId() {
        return ++hospitalId;
    }

    public static Long getDepartmentId() {
        return ++departmentId;
    }

    public static Long getDoctorId() {
        return ++doctorId;
    }

    public static Long generatePatientId() {
        return ++patientId;
    }
}
