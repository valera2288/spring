package com.mpt.hotel.rooms.service;

import com.mpt.hotel.rooms.model.RoomModel;
import com.mpt.hotel.rooms.repository.InMemoryRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryRoomService implements RoomService {
    private final InMemoryRoomRepository repo;

    public InMemoryRoomService(InMemoryRoomRepository repo) { this.repo = repo; }

    @Override public List<RoomModel> viewAll() { return repo.findAll(); }
    @Override public RoomModel add(RoomModel m) { return repo.add(m); }
    @Override public RoomModel update(RoomModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public RoomModel findById(int id) { return repo.findById(id); }
    @Override public List<RoomModel> findByNumber(String number) { return repo.findByNumber(number); }
    @Override public List<RoomModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
