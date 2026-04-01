package org.example.entity;

import java.time.LocalDate;

public class DailyInventory {
    private final String id;
    private final String roomTypeId;
    private LocalDate localDate;
    private int totalRooms;
    private int bookedRooms;
    private int availableRooms;
    private double dynamicPrice;
    private int version;

    public DailyInventory(String id, String roomTypeId, LocalDate localDate, int totalRooms, int bookedRooms,
                          int availableRooms, double dynamicPrice, int version) {
        this.id = id;
        this.roomTypeId = roomTypeId;
        this.localDate = localDate;
        this.totalRooms = totalRooms;
        this.bookedRooms = bookedRooms;
        this.availableRooms = availableRooms;
        this.dynamicPrice = dynamicPrice;
        this.version = version;
    }

    public String getRoomTypeId() {
        return roomTypeId;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public int getBookedRooms()
    {
        return bookedRooms;
    }

    public int getAvailableRooms()
    {
        return availableRooms;
    }

    public void setBookedRooms(int bookedRooms)
    {
        this.bookedRooms = bookedRooms;
        this.availableRooms = this.totalRooms - this.bookedRooms;
    }

    public void setDynamicPrice(double dynamicPrice)
    {
        this.dynamicPrice = dynamicPrice;
    }

    public void incrementVersion()
    {
        this.version++;
    }

}
