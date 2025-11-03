package com.mpt.hotel.reservations.model;

import java.time.LocalDate;

public class ReservationModel {
    private int reservationId;
    private int guestId;
    private int roomId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;

    public ReservationModel() {}

    public ReservationModel(int reservationId, int guestId, int roomId, LocalDate fromDate, LocalDate toDate, String status) {
        this.reservationId = reservationId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.status = status;
    }

    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public int getGuestId() { return guestId; }
    public void setGuestId(int guestId) { this.guestId = guestId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
