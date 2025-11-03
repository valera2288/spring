package com.mpt.hotel.reservations.service;

import com.mpt.hotel.reservations.model.ReservationModel;
import com.mpt.hotel.reservations.repository.InMemoryReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryReservationService implements ReservationService {
    private final InMemoryReservationRepository repo;

    public InMemoryReservationService(InMemoryReservationRepository repo) { this.repo = repo; }

    @Override public List<ReservationModel> viewAll() { return repo.findAll(); }
    @Override public ReservationModel add(ReservationModel m) { return repo.add(m); }
    @Override public ReservationModel update(ReservationModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public ReservationModel findById(int id) { return repo.findById(id); }
    @Override public List<ReservationModel> findByGuestId(int guestId) { return repo.findByGuestId(guestId); }
    @Override public List<ReservationModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
