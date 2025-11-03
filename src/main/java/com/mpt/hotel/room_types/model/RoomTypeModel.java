package com.mpt.hotel.room_types.model;

public class RoomTypeModel {
    private int roomTypeId;
    private String name;
    private String description;
    private double pricePerNight;

    public RoomTypeModel() {}

    public RoomTypeModel(int roomTypeId, String name, String description, double pricePerNight) {
        this.roomTypeId = roomTypeId;
        this.name = name;
        this.description = description;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(int roomTypeId) { this.roomTypeId = roomTypeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
}
