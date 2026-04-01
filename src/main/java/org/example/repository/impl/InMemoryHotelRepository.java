package org.example.repository.impl;

import org.example.entity.Hotel;
import org.example.repository.HotelRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InMemoryHotelRepository implements HotelRepository {
    private final List<Hotel> hotels = new ArrayList<>();
    
    public void add(Hotel hotel) {
        hotels.add(hotel);
    }
    
    @Override
    public List<Hotel> findByCity(String city) {
        return hotels.stream()
            .filter(h -> h.getCity().equalsIgnoreCase(city))
            .collect(Collectors.toList());
    }
}