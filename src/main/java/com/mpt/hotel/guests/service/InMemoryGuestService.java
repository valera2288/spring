package com.mpt.hotel.guests.service;

import com.mpt.hotel.guests.model.GuestModel;
import com.mpt.hotel.guests.repository.InMemoryGuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryGuestService implements GuestService {
    private final InMemoryGuestRepository repository;

    public InMemoryGuestService(InMemoryGuestRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<GuestModel> viewAllGuests() {
        return repository.viewAllGuests();
    }

    @Override
    public GuestModel addGuest(GuestModel guest) {
        return repository.addGuest(guest);
    }

    @Override
    public GuestModel updateGuest(GuestModel guest) {
        return repository.updateGuest(guest);
    }

    @Override
    public void deleteGuest(int id) {
        repository.deleteGuest(id);
    }

    @Override
    public GuestModel findGuestById(int id) {
        return repository.findGuestById(id);
    }

    @Override
    public List<GuestModel> findGuestsByLastName(String lastName) {
        return repository.findGuestsByLastName(lastName);
    }

    @Override
    public List<GuestModel> viewAllGuests(int page, int size) {
        return repository.viewAllGuests(page, size);
    }
}
