package com.mpt.hotel.staff.service;

import com.mpt.hotel.staff.model.StaffModel;
import com.mpt.hotel.staff.repository.InMemoryStaffRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryStaffService implements StaffService {
    private final InMemoryStaffRepository repo;

    public InMemoryStaffService(InMemoryStaffRepository repo) { this.repo = repo; }

    @Override public List<StaffModel> viewAll() { return repo.findAll(); }
    @Override public StaffModel add(StaffModel s) { return repo.add(s); }
    @Override public StaffModel update(StaffModel s) { return repo.update(s); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public StaffModel findById(int id) { return repo.findById(id); }
    @Override public List<StaffModel> findByRole(String role) { return repo.findByRole(role); }
    @Override public List<StaffModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
