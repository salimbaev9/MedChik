package dao.impl;

import dao.PatientDao;
import database.Database;
import model.Hospital;
import model.Patient;
import java.util.*;

public class PatientDaoImpl implements PatientDao {
    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(hospitalId)) {
                h.getPatients().add(patient);
                return "Пациент кошулду!";
            }
        }
        return "Ката!";
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(id)) {
                h.getPatients().addAll(patients);
                return "Пациенттер тизмеси кошулду.";
            }
        }
        return "Оорукана табылган жок.";
    }

    @Override
    public Patient getPatientById(Long id) {
        for (Hospital h : Database.hospitals) {
            for (Patient p : h.getPatients()) {
                if (p.getId().equals(id)) return p;
            }
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> map = new HashMap<>();
        for (Hospital h : Database.hospitals) {
            for (Patient p : h.getPatients()) {
                map.put(p.getAge(), p);
            }
        }
        return map;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> all = new ArrayList<>();
        for (Hospital h : Database.hospitals) all.addAll(h.getPatients());

        if (ascOrDesc.equalsIgnoreCase("asc")) {
            all.sort(Comparator.comparingInt(Patient::getAge));
        } else {
            all.sort((p1, p2) -> Integer.compare(p2.getAge(), p1.getAge()));
        }
        return all;
    }

    @Override public void removeById(Long id) {}
    @Override public String updateById(Long id, Patient patient) { return "Updated"; }
}