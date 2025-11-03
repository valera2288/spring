package com.mpt.hotel.room_types.repository;

import com.mpt.hotel.room_types.model.RoomTypeModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryRoomTypeRepository {
    private final List<RoomTypeModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public RoomTypeModel add(RoomTypeModel model) {
        model.setRoomTypeId(idCounter.getAndIncrement());
        items.add(model);
        return model;
    }

    public RoomTypeModel update(RoomTypeModel model) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getRoomTypeId() == model.getRoomTypeId()) {
                items.set(i, model);
                return model;
            }
        }
        return null;
    }

    public void delete(int id) {
        items.removeIf(r -> r.getRoomTypeId() == id);
    }

    public List<RoomTypeModel> findAll() {
        return new ArrayList<>(items);
    }

    public RoomTypeModel findById(int id) {
        return items.stream().filter(r -> r.getRoomTypeId() == id).findFirst().orElse(null);
    }

    public List<RoomTypeModel> findByName(String name) {
        List<RoomTypeModel> res = new ArrayList<>();
        for (RoomTypeModel r : items) {
            if (r.getName() != null && r.getName().equalsIgnoreCase(name)) res.add(r);
        }
        return res;
    }

    public List<RoomTypeModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size;
        int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
