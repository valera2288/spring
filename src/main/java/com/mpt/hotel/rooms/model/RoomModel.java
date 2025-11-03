package com.mpt.hotel.rooms.model;

public class RoomModel {
    private int roomId;
    private String number;
    private int floor;
    private int roomTypeId;
    private boolean available;

    public RoomModel() { this.available = true; }

    public RoomModel(int roomId, String number, int floor, int roomTypeId, boolean available) {
        this.roomId = roomId;
        this.number = number;
        this.floor = floor;
        this.roomTypeId = roomTypeId;
        this.available = available;
    }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public int getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(int roomTypeId) { this.roomTypeId = roomTypeId; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
