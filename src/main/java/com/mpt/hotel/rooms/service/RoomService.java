package com.mpt.hotel.rooms.service;

import com.mpt.hotel.rooms.model.RoomModel;

import java.util.List;

public interface RoomService {
    List<RoomModel> viewAll();
    RoomModel add(RoomModel m);
    RoomModel update(RoomModel m);
    void delete(int id);
    RoomModel findById(int id);
    List<RoomModel> findByNumber(String number);
    List<RoomModel> viewAll(int page, int size);
}
