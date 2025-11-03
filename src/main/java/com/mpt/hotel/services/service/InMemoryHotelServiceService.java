package com.mpt.hotel.services.service;

import com.mpt.hotel.services.model.HotelServiceModel;
import com.mpt.hotel.services.repository.InMemoryHotelServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryHotelServiceService implements HotelServiceService {
    private final InMemoryHotelServiceRepository repo;

    public InMemoryHotelServiceService(InMemoryHotelServiceRepository repo) { this.repo = repo; }

    @Override public List<HotelServiceModel> viewAll() { return repo.findAll(); }
    @Override public HotelServiceModel add(HotelServiceModel m) { return repo.add(m); }
    @Override public HotelServiceModel update(HotelServiceModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public HotelServiceModel findById(int id) { return repo.findById(id); }
    @Override public List<HotelServiceModel> findByName(String name) { return repo.findByName(name); }
    @Override public List<HotelServiceModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
