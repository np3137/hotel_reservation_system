package org.example.dto;

public class SearchResult {
    private final String hotelName;
    private final String roomTypeName;
    private final double pricePerNight;
    private final double totalPrice;

    public SearchResult(String hotelName, String roomTypeName,
                        double pricePerNight, double totalPrice) {
        this.hotelName = hotelName;
        this.roomTypeName = roomTypeName;
        this.pricePerNight = pricePerNight;
        this.totalPrice = totalPrice;
    }

    public String getHotelName() {
        return hotelName;
    }

    public String getRoomTypeName() {
        return roomTypeName;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return String.format("%s - %s: $%.0f/night, Total: $%.0f",
                hotelName, roomTypeName, pricePerNight, totalPrice);
    }
}