package org.example.repository;

import org.example.entity.Hotel;

import java.util.List;

public interface HotelRepository
{
    List<Hotel>findByCity(String city);
}
