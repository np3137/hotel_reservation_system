package org.example.entity;

public class RoomType {
    private final String id;
    private final String hotelId;
    private final String roomType;
    private final int capacity;
    private double basePrice;
    private int totalRooms;


    public RoomType(String id, String hotelId, String roomType, int capacity, double basePrice,
                    int totalRooms) {
        this.id = id;
        this.hotelId = hotelId;
        this.roomType = roomType;
        this.capacity = capacity;
        this.basePrice = basePrice;
        this.totalRooms = totalRooms;
    }

    public String getId() {
        return id;
    }

    public String getHotelId() {
        return hotelId;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

}
