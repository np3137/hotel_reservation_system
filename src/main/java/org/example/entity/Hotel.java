package org.example.entity;

public class Hotel {
    private final String id;
    private final String name;
    private final String city;
    private int starRating;

    public Hotel(String id, String name, String city, int starRating)
    {
        this.id = id;
        this.name = name;
        this.city = city;
        this.starRating = starRating;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getStarRating() {
        return starRating;
    }


}
