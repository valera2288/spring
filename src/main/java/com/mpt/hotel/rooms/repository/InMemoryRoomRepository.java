package com.mpt.hotel.rooms.repository;

import com.mpt.hotel.rooms.model.RoomModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryRoomRepository {
    private final List<RoomModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public RoomModel add(RoomModel m) {
        m.setRoomId(idCounter.getAndIncrement());
        items.add(m);
        return m;
    }

    public RoomModel update(RoomModel m) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getRoomId() == m.getRoomId()) {
                items.set(i, m);
                return m;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(r -> r.getRoomId() == id); }

    public List<RoomModel> findAll() { return new ArrayList<>(items); }

    public RoomModel findById(int id) {
        return items.stream().filter(r -> r.getRoomId() == id).findFirst().orElse(null);
    }

    public List<RoomModel> findByNumber(String number) {
        List<RoomModel> res = new ArrayList<>();
        for (RoomModel r : items) {
            if (r.getNumber() != null && r.getNumber().equalsIgnoreCase(number)) res.add(r);
        }
        return res;
    }

    public List<RoomModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
