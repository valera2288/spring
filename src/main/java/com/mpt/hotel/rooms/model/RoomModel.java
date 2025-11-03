package com.mpt.hotel.rooms.model;

public class RoomModel {
    private int roomId;
    private String number;
    private int floor;
    private String roomType;
    private boolean available;

    public RoomModel() { this.available = true; }

    public RoomModel(int roomId, String number, int floor, String roomType, boolean available) {
        this.roomId = roomId;
        this.number = number;
        this.floor = floor;
        this.roomType = roomType;
        this.available = available;
    }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}