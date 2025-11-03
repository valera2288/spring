package com.mpt.hotel.room_types.service;

import com.mpt.hotel.room_types.model.RoomTypeModel;
import com.mpt.hotel.room_types.repository.InMemoryRoomTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryRoomTypeService implements RoomTypeService {
    private final InMemoryRoomTypeRepository repo;

    public InMemoryRoomTypeService(InMemoryRoomTypeRepository repo) {
        this.repo = repo;
    }

    @Override public List<RoomTypeModel> viewAll() { return repo.findAll(); }
    @Override public RoomTypeModel add(RoomTypeModel m) { return repo.add(m); }
    @Override public RoomTypeModel update(RoomTypeModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    public RoomTypeModel findById(int id) {
        RoomTypeModel result = repo.findById(id);
        if (result == null) {
            throw new RuntimeException("Room type not found with id: " + id);
        }
        return result;
    }
    @Override public List<RoomTypeModel> findByName(String name) { return repo.findByName(name); }
    @Override public List<RoomTypeModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
