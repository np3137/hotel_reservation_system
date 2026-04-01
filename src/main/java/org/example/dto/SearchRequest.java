package org.example.dto;

import java.time.LocalDate;

public class SearchRequest {
    private final String city;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int guests;
    private final String sortBy;
    private final int page;
    private final int size;

    private SearchRequest(Builder builder) {
        this.city = builder.city;
        this.checkIn = builder.checkIn;
        this.checkOut = builder.checkOut;
        this.guests = builder.guests;
        this.sortBy = builder.sortBy;
        this.page = builder.page;
        this.size = builder.size;
    }

    // Static builder method - cleaner API
    public static Builder builder() {
        return new Builder();
    }

    // Getters
    public String getCity() { return city; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public int getGuests() { return guests; }
    public String getSortBy() { return sortBy; }
    public int getPage() { return page; }
    public int getSize() { return size; }

    public static class Builder {
        private String city;
        private LocalDate checkIn;
        private LocalDate checkOut;
        private int guests;
        private String sortBy = "price";
        private int page = 0;
        private int size = 20;

        public Builder city(String city) { this.city = city; return this; }
        public Builder checkIn(LocalDate checkIn) { this.checkIn = checkIn; return this; }
        public Builder checkOut(LocalDate checkOut) { this.checkOut = checkOut; return this; }
        public Builder guests(int guests) { this.guests = guests; return this; }
        public Builder sortBy(String sortBy) { this.sortBy = sortBy; return this; }
        public Builder page(int page) { this.page = page; return this; }
        public Builder size(int size) { this.size = size; return this; }

        public SearchRequest build() {
            if (city == null || city.isEmpty()) {
                throw new IllegalArgumentException("City is required");
            }
            if (checkIn == null || checkOut == null) {
                throw new IllegalArgumentException("Dates are required");
            }
            if (checkIn.isAfter(checkOut)) {
                throw new IllegalArgumentException("Check-in must be before check-out");
            }
            if (guests < 1) {
                throw new IllegalArgumentException("At least 1 guest required");
            }
            return new SearchRequest(this);
        }
    }
}