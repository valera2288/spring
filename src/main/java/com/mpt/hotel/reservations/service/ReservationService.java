package com.mpt.hotel.reservations.service;

import com.mpt.hotel.reservations.model.ReservationModel;

import java.util.List;

public interface ReservationService {
    List<ReservationModel> viewAll();
    ReservationModel add(ReservationModel m);
    ReservationModel update(ReservationModel m);
    void delete(int id);
    ReservationModel findById(int id);
    List<ReservationModel> findByGuestId(int guestId);
    List<ReservationModel> viewAll(int page, int size);
}
