package com.mpt.hotel.guests.repository;

import com.mpt.hotel.guests.model.GuestModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryGuestRepository {
    private final List<GuestModel> guests = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public GuestModel addGuest(GuestModel guest) {
        guest.setGuestId(idCounter.getAndIncrement());
        guests.add(guest);
        return guest;
    }

    public GuestModel updateGuest(GuestModel guest) {
        for (int i = 0; i < guests.size(); i++) {
            if (guests.get(i).getGuestId() == guest.getGuestId()) {
                guests.set(i, guest);
                return guest;
            }
        }
        return null;
    }

    public void deleteGuest(int id) {
        guests.removeIf(g -> g.getGuestId() == id);
    }

    public List<GuestModel> viewAllGuests() {
        return new ArrayList<>(guests);
    }

    public GuestModel findGuestById(int id) {
        return guests.stream().filter(g -> g.getGuestId() == id).findFirst().orElse(null);
    }

    public List<GuestModel> findGuestsByLastName(String lastName) {
        List<GuestModel> result = new ArrayList<>();
        for (GuestModel g : guests) {
            if (g.getLastName().equalsIgnoreCase(lastName)) {
                result.add(g);
            }
        }
        return result;
    }

    public List<GuestModel> viewAllGuests(int page, int size) {
        int start = page * size;
        int end = Math.min(start + size, guests.size());
        if (start >= guests.size()) {
            return List.of();
        }
        return guests.subList(start, end);
    }
}
