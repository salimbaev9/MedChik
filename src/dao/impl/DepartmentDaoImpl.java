package dao.impl;

import dao.DepartmentDao;
import database.Database;
import model.Department;
import model.Hospital;
import java.util.*;

public class DepartmentDaoImpl implements DepartmentDao {
    @Override
    public String add(Long hospitalId, Department department) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(hospitalId)) {
                h.getDepartments().add(department);
                return "Бөлүм кошулду!";
            }
        }
        return "Оорукана табылган жок.";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital h : Database.hospitals) {
            List<Department> deps = h.getDepartments();
            for (int i = 0; i < deps.size(); i++) {
                if (deps.get(i).getId().equals(id)) {
                    deps.remove(i);
                    return;
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Department department) {
        for (Hospital h : Database.hospitals) {
            for (Department d : h.getDepartments()) {
                if (d.getId().equals(id)) {
                    d.setDepartmentName(department.getDepartmentName());
                    return "Жаңыртылды.";
                }
            }
        }
        return "Табылган жок.";
    }

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(id)) return h.getDepartments();
        }
        return new ArrayList<>();
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Hospital h : Database.hospitals) {
            for (Department d : h.getDepartments()) {
                if (d.getDepartmentName().equalsIgnoreCase(name)) return d;
            }
        }
        return null;
    }
}