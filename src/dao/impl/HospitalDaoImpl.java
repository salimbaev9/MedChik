package dao.impl;

import dao.HospitalDao;
import database.Database;
import model.Hospital;
import model.Patient;
import java.util.*;

public class HospitalDaoImpl implements HospitalDao {
    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Оорукана ийгиликтүү кошулду!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital h : Database.hospitals) {
            if (h.getId().equals(id)) return h;
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        Hospital h = findHospitalById(id);
        return (h != null) ? h.getPatients() : new ArrayList<>();
    }

    @Override
    public String deleteHospitalById(Long id) {
        for (int i = 0; i < Database.hospitals.size(); i++) {
            if (Database.hospitals.get(i).getId().equals(id)) {
                Database.hospitals.remove(i);
                return "Оорукана өчүрүлдү.";
            }
        }
        return "Табылган жок.";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> map = new HashMap<>();
        for (Hospital h : Database.hospitals) {
            if (h.getAddress().equalsIgnoreCase(address)) {
                map.put(h.getHospitalName(), h);
            }
        }
        return map;
    }
}