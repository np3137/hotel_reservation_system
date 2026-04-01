package org.example.repository.impl;

import org.example.entity.RoomType;
import org.example.repository.RoomTypeRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InMemoryRoomTypeRepository implements RoomTypeRepository {
    private final Map<String, RoomType> roomTypes = new HashMap<>();

    public void add(RoomType roomType) {
        roomTypes.put(roomType.getId(), roomType);  // Store by ID
    }

    @Override
    public List<RoomType> findByHotelId(String hotelId) {
        return roomTypes.values().stream()
                .filter(rt -> rt.getHotelId().equals(hotelId))
                .collect(Collectors.toList());
    }
}