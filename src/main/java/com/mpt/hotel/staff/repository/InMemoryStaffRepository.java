package com.mpt.hotel.staff.repository;

import com.mpt.hotel.staff.model.StaffModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryStaffRepository {
    private final List<StaffModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public StaffModel add(StaffModel s) {
        s.setStaffId(idCounter.getAndIncrement());
        items.add(s);
        return s;
    }

    public StaffModel update(StaffModel s) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getStaffId() == s.getStaffId()) {
                items.set(i, s);
                return s;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(s -> s.getStaffId() == id); }

    public List<StaffModel> findAll() { return new ArrayList<>(items); }

    public StaffModel findById(int id) {
        return items.stream().filter(s -> s.getStaffId() == id).findFirst().orElse(null);
    }

    public List<StaffModel> findByRole(String role) {
        List<StaffModel> res = new ArrayList<>();
        for (StaffModel s : items) if (s.getRole() != null && s.getRole().equalsIgnoreCase(role)) res.add(s);
        return res;
    }

    public List<StaffModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
