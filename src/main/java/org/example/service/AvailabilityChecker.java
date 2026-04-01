package org.example.service;

import org.example.entity.DailyInventory;
import org.example.entity.RoomType;
import org.example.repository.InventoryRepository;

import java.time.LocalDate;
import java.util.List;

public class AvailabilityChecker {
    private final InventoryRepository inventoryRepository;

    public AvailabilityChecker(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public boolean isAvailable(RoomType roomType, LocalDate checkIn, LocalDate checkOut)
    {
        List<DailyInventory>inventoryList = inventoryRepository.findByRoomTypeAndDate(roomType.getId(), checkIn, checkOut);
        int totalDays = (int)(checkOut.toEpochDay() - checkIn.toEpochDay());
        if(inventoryList.size()!=totalDays)
        {
            return false;
        }
        return inventoryList.stream().allMatch(inventory -> inventory.getAvailableRooms() > 0);
    }
}
