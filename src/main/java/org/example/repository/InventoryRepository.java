package org.example.repository;

import org.example.entity.DailyInventory;

import java.time.LocalDate;
import java.util.List;

public interface InventoryRepository {
    List<DailyInventory>findByRoomTypeAndDate(String roomTypeId, LocalDate start, LocalDate end);
}
