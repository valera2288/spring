package com.mpt.hotel.staff.service;

import com.mpt.hotel.staff.model.StaffModel;

import java.util.List;

public interface StaffService {
    List<StaffModel> viewAll();
    StaffModel add(StaffModel s);
    StaffModel update(StaffModel s);
    void delete(int id);
    StaffModel findById(int id);
    List<StaffModel> findByRole(String role);
    List<StaffModel> viewAll(int page, int size);
}
