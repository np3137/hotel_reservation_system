package org.example.repository;

import org.example.entity.RoomType;

import java.util.List;

public interface RoomTypeRepository {
    List<RoomType> findByHotelId(String hotelId);
}
