import enums.Gender;
import model.*;
import service.*;
import service.impl.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // 1. Инициализация сервисов
        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        PatientService patientService = new PatientServiceImpl();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MedCheck System (Без Stream) ---");
            System.out.println("1. Hospital: Add, Get All, Find, Delete, By Address");
            System.out.println("2. Department: Add, Get All By Hosp, Find By Name");
            System.out.println("3. Doctor: Add, Assign to Dep, Find, Get All");
            System.out.println("4. Patient: Add, Sort, Map by Age, Get By Id");
            System.out.println("5. [TEST DATA] Заполнить систему автоматически");
            System.out.println("0. Exit");
            System.out.print("Выберите категорию: ");

            int category = scanner.nextInt();
            scanner.nextLine();

            switch (category) {
                case 1: // Hospital Operations
                    System.out.println("1.1 Add Hospital\n1.2 Get All Hospitals\n1.3 Find Hospital By ID\n1.4 Delete Hospital\n1.5 Get By Address");
                    String hChoice = scanner.nextLine();
                    if (hChoice.equals("1.1")) {
                        System.out.print("ID: "); Long id = scanner.nextLong(); scanner.nextLine();
                        System.out.print("Name: "); String name = scanner.nextLine();
                        System.out.print("Address: "); String addr = scanner.nextLine();
                        System.out.println(hospitalService.addHospital(new Hospital(id, name, addr)));
                    } else if (hChoice.equals("1.2")) {
                        System.out.println(hospitalService.getAllHospital());
                    } else if (hChoice.equals("1.3")) {
                        System.out.print("Enter ID: ");
                        System.out.println(hospitalService.findHospitalById(scanner.nextLong()));
                    } else if (hChoice.equals("1.4")) {
                        System.out.print("Enter ID to delete: ");
                        System.out.println(hospitalService.deleteHospitalById(scanner.nextLong()));
                    } else if (hChoice.equals("1.5")) {
                        System.out.print("Enter Address: ");
                        System.out.println(hospitalService.getAllHospitalByAddress(scanner.nextLine()));
                    }
                    break;

                case 2: // Department Operations
                    System.out.println("2.1 Add Department\n2.2 Get All by Hospital ID\n2.3 Find By Name");
                    String depChoice = scanner.nextLine();
                    if (depChoice.equals("2.1")) {
                        System.out.print("Hospital ID: "); Long hId = scanner.nextLong();
                        System.out.print("Dept ID: "); Long dId = scanner.nextLong(); scanner.nextLine();
                        System.out.print("Dept Name: "); String dName = scanner.nextLine();
                        System.out.println(departmentService.add(hId, new Department(dId, dName)));
                    } else if (depChoice.equals("2.2")) {
                        System.out.print("Hospital ID: ");
                        System.out.println(departmentService.getAllDepartmentByHospital(scanner.nextLong()));
                    } else if (depChoice.equals("2.3")) {
                        System.out.print("Name: ");
                        System.out.println(departmentService.findDepartmentByName(scanner.nextLine()));
                    }
                    break;

                case 3: // Doctor Operations
                    System.out.println("3.1 Add Doctor\n3.2 Assign Doctor to Dept\n3.3 Get Doctors by Hosp ID\n3.4 Find Doctor by ID");
                    String docChoice = scanner.nextLine();
                    if (docChoice.equals("3.1")) {
                        System.out.print("Hospital ID: "); Long hId = scanner.nextLong();
                        System.out.print("Doc ID: "); Long dId = scanner.nextLong(); scanner.nextLine();
                        System.out.print("First Name: "); String fn = scanner.nextLine();
                        System.out.print("Last Name: "); String ln = scanner.nextLine();
                        System.out.print("Exp Years: "); int exp = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Gender (MALE/FEMALE): "); Gender g = Gender.valueOf(scanner.nextLine().toUpperCase());
                        System.out.println(doctorService.add(hId, new Doctor(dId, fn, ln, g, exp)));
                    } else if (docChoice.equals("3.2")) {
                        System.out.print("Dept ID: "); Long depId = scanner.nextLong();
                        System.out.print("How many doctors? "); int n = scanner.nextInt();
                        List<Long> docIds = new ArrayList<>();
                        for(int i=0; i<n; i++) { System.out.print("Doc ID: "); docIds.add(scanner.nextLong()); }
                        System.out.println(doctorService.assignDoctorToDepartment(depId, docIds));
                    } else if (docChoice.equals("3.3")) {
                        System.out.print("Hospital ID: ");
                        System.out.println(doctorService.getAllDoctorsByHospitalId(scanner.nextLong()));
                    }
                    break;

                case 4: // Patient Operations
                    System.out.println("4.1 Add Patient\n4.2 Sort by Age (asc/desc)\n4.3 Patient Map by Age\n4.4 Get Patient by ID");
                    String pChoice = scanner.nextLine();
                    if (pChoice.equals("4.1")) {
                        System.out.print("Hospital ID: "); Long hId = scanner.nextLong();
                        System.out.print("Pat ID: "); Long pId = scanner.nextLong(); scanner.nextLine();
                        System.out.print("Name: "); String n = scanner.nextLine();
                        System.out.print("Age: "); int age = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Gender: "); Gender g = Gender.valueOf(scanner.nextLine().toUpperCase());
                        System.out.println(patientService.add(hId, new Patient(pId, n, "Lastname", age, g)));
                    } else if (pChoice.equals("4.2")) {
                        System.out.print("asc or desc? ");
                        System.out.println(patientService.sortPatientsByAge(scanner.nextLine()));
                    } else if (pChoice.equals("4.3")) {
                        System.out.println(patientService.getPatientByAge());
                    }
                    break;

                case 5: // AUTO-TEST DATA
                    hospitalService.addHospital(new Hospital(1L, "National Clinic", "Bishkek"));
                    departmentService.add(1L, new Department(10L, "Cardiology"));
                    doctorService.add(1L, new Doctor(100L, "Asan", "Amanov", Gender.MALE, 10));
                    doctorService.add(1L, new Doctor(101L, "Ainura", "Saparova", Gender.FEMALE, 5));
                    patientService.add(1L, new Patient(500L, "Ivan", "Ivanov", 25, Gender.MALE));
                    patientService.add(1L, new Patient(501L, "Maria", "Petrova", 40, Gender.FEMALE));
                    System.out.println(">>> Тестовые данные успешно загружены!");
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}