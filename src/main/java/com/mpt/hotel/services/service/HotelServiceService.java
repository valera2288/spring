package com.mpt.hotel.services.service;

import com.mpt.hotel.services.model.HotelServiceModel;

import java.util.List;

public interface HotelServiceService {
    List<HotelServiceModel> viewAll();
    HotelServiceModel add(HotelServiceModel m);
    HotelServiceModel update(HotelServiceModel m);
    void delete(int id);
    HotelServiceModel findById(int id);
    List<HotelServiceModel> findByName(String name);
    List<HotelServiceModel> viewAll(int page, int size);
}
