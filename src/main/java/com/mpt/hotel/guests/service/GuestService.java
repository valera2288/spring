package com.mpt.hotel.guests.service;

import com.mpt.hotel.guests.model.GuestModel;

import java.util.List;

public interface GuestService {
    List<GuestModel> viewAllGuests();
    GuestModel addGuest(GuestModel guest);
    GuestModel updateGuest(GuestModel guest);
    void deleteGuest(int id);
    GuestModel findGuestById(int id);
    List<GuestModel> findGuestsByLastName(String lastName);
    List<GuestModel> viewAllGuests(int page, int size);
}
