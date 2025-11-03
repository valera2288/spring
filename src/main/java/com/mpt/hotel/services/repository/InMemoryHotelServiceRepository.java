package com.mpt.hotel.services.repository;

import com.mpt.hotel.services.model.HotelServiceModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryHotelServiceRepository {
    private final List<HotelServiceModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public HotelServiceModel add(HotelServiceModel m) {
        m.setServiceId(idCounter.getAndIncrement());
        items.add(m);
        return m;
    }

    public HotelServiceModel update(HotelServiceModel m) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getServiceId() == m.getServiceId()) {
                items.set(i, m);
                return m;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(s -> s.getServiceId() == id); }

    public List<HotelServiceModel> findAll() { return new ArrayList<>(items); }

    public HotelServiceModel findById(int id) {
        return items.stream().filter(s -> s.getServiceId() == id).findFirst().orElse(null);
    }

    public List<HotelServiceModel> findByName(String name) {
        List<HotelServiceModel> res = new ArrayList<>();
        for (HotelServiceModel s : items) if (s.getName() != null && s.getName().equalsIgnoreCase(name)) res.add(s);
        return res;
    }

    public List<HotelServiceModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
