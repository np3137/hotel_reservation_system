package org.example.repository.impl;

import org.example.entity.DailyInventory;
import org.example.repository.InventoryRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<String, DailyInventory> inventory = new HashMap<>();

    public void add(DailyInventory inv) {
        String key = inv.getRoomTypeId() + ":" + inv.getLocalDate();
        inventory.put(key, inv);
    }

    @Override
    public List<DailyInventory> findByRoomTypeAndDate(String roomTypeId,
                                                      LocalDate start,
                                                      LocalDate end) {
        List<DailyInventory> result = new ArrayList<>();
        for (LocalDate date = start; date.isBefore(end); date = date.plusDays(1)) {
            String key = roomTypeId + ":" + date;
            DailyInventory inv = inventory.get(key);  // O(1) lookup!
            if (inv != null) {
                result.add(inv);
            }
        }
        return result;
    }
}