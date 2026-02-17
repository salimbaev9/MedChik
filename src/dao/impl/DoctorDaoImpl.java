package dao.impl;

import dao.DoctorDao;
import database.Database;
import model.*;
import java.util.*;

public class DoctorDaoImpl implements DoctorDao {
    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(hospitalId)) {
                h.getDoctors().add(doctor);
                return "Доктор кошулду!";
            }
        }
        return "Оорукана жок.";
    }

    @Override
    public Doctor findDoctorById(Long id) {
        for (Hospital h : Database.hospitals) {
            for (Doctor d : h.getDoctors()) {
                if (d.getId().equals(id)) return d;
            }
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        Department foundDep = null;
        List<Doctor> foundDoctors = new ArrayList<>();

        for (Hospital h : Database.hospitals) {
            for (Department dep : h.getDepartments()) {
                if (dep.getId().equals(departmentId)) foundDep = dep;
            }
            if (foundDep != null) {
                for (Long id : doctorsId) {
                    for (Doctor doc : h.getDoctors()) {
                        if (doc.getId().equals(id)) foundDoctors.add(doc);
                    }
                }
                foundDep.getDoctors().addAll(foundDoctors);
                return "Дарыгерлер бөлүмгө дайындалды.";
            }
        }
        return "Ката!";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(id)) return h.getDoctors();
        }
        return new ArrayList<>();
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Hospital h : Database.hospitals) {
            for (Department d : h.getDepartments()) {
                if (d.getId().equals(id)) return d.getDoctors();
            }
        }
        return new ArrayList<>();
    }

    @Override public void removeById(Long id) {
        for (Hospital h : Database.hospitals) {
            h.getDoctors().removeIf(d -> d.getId().equals(id));
        }
    }
    @Override public String updateById(Long id, Doctor doctor) { return "Updated"; }
}