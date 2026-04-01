package org.example.service;

import org.example.dto.SearchRequest;
import org.example.dto.SearchResult;
import org.example.entity.Hotel;
import org.example.entity.RoomType;
import org.example.repository.HotelRepository;
import org.example.repository.RoomTypeRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SearchService {
    private final HotelRepository hotelRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final AvailabilityChecker availabilityChecker;
    
    public SearchService(HotelRepository hotelRepository,
                         RoomTypeRepository roomTypeRepository,
                         AvailabilityChecker availabilityChecker) {
        this.hotelRepository = hotelRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.availabilityChecker = availabilityChecker;
    }
    
    public List<SearchResult> search(SearchRequest request) {
       List<Hotel>hotels = hotelRepository.findByCity(request.getCity());
       List<SearchResult>results = new ArrayList<>();
       for(Hotel hotel : hotels)
       {
           List<RoomType>roomTypes = roomTypeRepository.findByHotelId(hotel.getId());
           RoomType cheapestRoom = findCheapestAvailableRoom(roomTypes, request);
           if (cheapestRoom != null) {
               int nights = getNights(request);
               double totalPrice = cheapestRoom.getBasePrice() * nights;

               results.add(new SearchResult(
                       hotel.getName(),
                       cheapestRoom.getRoomType(),
                       cheapestRoom.getBasePrice(),
                       totalPrice
               ));
           }
       }
        results.sort(Comparator.comparingDouble(SearchResult::getPricePerNight));
        results = applyPagination(results, request);
        return results;
    }
    
    private RoomType findCheapestAvailableRoom(List<RoomType> roomTypes, SearchRequest request) {
        RoomType cheapest = null;
        double cheapestPrice = Double.MAX_VALUE;

        for (RoomType rt : roomTypes) {
            if (rt.getCapacity() < request.getGuests()) {
                continue;
            }
            if (availabilityChecker.isAvailable(rt, request.getCheckIn(), request.getCheckOut())) {
                if (rt.getBasePrice() < cheapestPrice) {
                    cheapest = rt;
                    cheapestPrice = rt.getBasePrice();
                }
            }
        }
        return cheapest;
    }


    private int getNights(SearchRequest request) {
        return (int) (request.getCheckOut().toEpochDay() - request.getCheckIn().toEpochDay());
    }

    private List<SearchResult> applyPagination(List<SearchResult> results, SearchRequest request) {
        int start = request.getPage() * request.getSize();
        int end = Math.min(start + request.getSize(), results.size());

        if (start >= results.size()) {
            return new ArrayList<>();
        }

        return results.subList(start, end);
    }
}