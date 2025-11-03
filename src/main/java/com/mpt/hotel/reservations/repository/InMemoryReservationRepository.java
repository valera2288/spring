package com.mpt.hotel.reservations.repository;

import com.mpt.hotel.reservations.model.ReservationModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryReservationRepository {
    private final List<ReservationModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public ReservationModel add(ReservationModel m) {
        m.setReservationId(idCounter.getAndIncrement());
        items.add(m);
        return m;
    }

    public ReservationModel update(ReservationModel m) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getReservationId() == m.getReservationId()) {
                items.set(i, m);
                return m;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(r -> r.getReservationId() == id); }

    public List<ReservationModel> findAll() { return new ArrayList<>(items); }

    public ReservationModel findById(int id) {
        return items.stream().filter(r -> r.getReservationId() == id).findFirst().orElse(null);
    }

    public List<ReservationModel> findByGuestId(int guestId) {
        List<ReservationModel> res = new ArrayList<>();
        for (ReservationModel r : items) if (r.getGuestId() == guestId) res.add(r);
        return res;
    }

    public List<ReservationModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
