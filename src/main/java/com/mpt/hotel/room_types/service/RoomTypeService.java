package com.mpt.hotel.room_types.service;

import com.mpt.hotel.room_types.model.RoomTypeModel;

import java.util.List;

public interface RoomTypeService {
    List<RoomTypeModel> viewAll();
    RoomTypeModel add(RoomTypeModel m);
    RoomTypeModel update(RoomTypeModel m);
    void delete(int id);
    RoomTypeModel findById(int id);
    List<RoomTypeModel> findByName(String name);
    List<RoomTypeModel> viewAll(int page, int size);
}
