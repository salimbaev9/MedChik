package database;

public class GeneratedId {
    static Long hospitalId = 0L;
    static Long departmentId = 0L;
    static Long doctorId = 0L;
    static Long patientId = 0L;

    public static Long getHospitalId(){return ++hospitalId;}
    public static Long getDepartmentId(){return ++departmentId;}
    public static Long getDoctorId(){return ++doctorId;}
    public static Long getPatientId(){return ++patientId;}
}
