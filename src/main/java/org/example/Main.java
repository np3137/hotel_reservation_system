//import org.example.entity.DailyInventory;
//import org.example.entity.Hotel;
//import org.example.entity.RoomType;
//import org.example.repository.impl.InMemoryHotelRepository;
//import org.example.repository.impl.InMemoryInventoryRepository;
//import org.example.repository.impl.InMemoryRoomTypeRepository;
//
//import java.time.LocalDate;
//import java.util.List;
//
//public class Main {
//    public static void main(String[] args) {
//
//        // ============================================
//        // 1. SETUP REPOSITORIES
//        // ============================================
//        InMemoryHotelRepository hotelRepo = new InMemoryHotelRepository();
//        InMemoryRoomTypeRepository roomTypeRepo = new InMemoryRoomTypeRepository();
//        InMemoryInventoryRepository inventoryRepo = new InMemoryInventoryRepository();
//
//        // ============================================
//        // 2. CREATE HOTEL
//        // ============================================
//        Hotel hotel = new Hotel("H1", "Grand Hotel", "Bangalore", 5);
//        hotelRepo.add(hotel);
//
//        // ============================================
//        // 3. CREATE ROOM TYPES
//        // ============================================
//        RoomType rt1 = new RoomType("RT1", "H1", "Deluxe King", 2, 200, 20);
//        RoomType rt2 = new RoomType("RT2", "H1", "Suite", 4, 350, 10);
//        RoomType rt3 = new RoomType("RT3", "H1", "Standard Twin", 2, 150, 30);
//
//        roomTypeRepo.add(rt1);
//        roomTypeRepo.add(rt2);
//        roomTypeRepo.add(rt3);
//
//        // ============================================
//        // 4. CREATE DAILY INVENTORY
//        // ============================================
//        // Deluxe King: Sold out on Dec 25
//        inventoryRepo.add(new DailyInventory("I1", "RT1", LocalDate.of(2024, 12, 25), 20, 20));
//        inventoryRepo.add(new DailyInventory("I2", "RT1", LocalDate.of(2024, 12, 26), 20, 15));
//        inventoryRepo.add(new DailyInventory("I3", "RT1", LocalDate.of(2024, 12, 27), 20, 10));
//
//        // Suite: Available
//        inventoryRepo.add(new DailyInventory("I4", "RT2", LocalDate.of(2024, 12, 25), 10, 5));
//        inventoryRepo.add(new DailyInventory("I5", "RT2", LocalDate.of(2024, 12, 26), 10, 3));
//        inventoryRepo.add(new DailyInventory("I6", "RT2", LocalDate.of(2024, 12, 27), 10, 2));
//
//        // Standard Twin: Available
//        inventoryRepo.add(new DailyInventory("I7", "RT3", LocalDate.of(2024, 12, 25), 30, 25));
//        inventoryRepo.add(new DailyInventory("I8", "RT3", LocalDate.of(2024, 12, 26), 30, 20));
//        inventoryRepo.add(new DailyInventory("I9", "RT3", LocalDate.of(2024, 12, 27), 30, 15));
//
//        // ============================================
//        // 5. CREATE SERVICES (Dependency Injection)
//        // ============================================
//        AvailabilityService availabilityService = new AvailabilityService(inventoryRepo);
//        SearchService searchService = new SearchService(hotelRepo, roomTypeRepo, availabilityService);
//
//        SearchRequest request = SearchRequest.builder()
//                .city("Bangalore")
//                .checkIn(LocalDate.of(2024, 12, 25))
//                .checkOut(LocalDate.of(2024, 12, 28))
//                .guests(2)
//                .sortBy("price")
//                .page(0)
//                .size(10)
//                .build();
//        List<SearchResult> results = searchService.search(request);
//        System.out.println("=== Search Results ===\n");
//        if (results.isEmpty()) {
//            System.out.println("No hotels available for the selected dates");
//        } else {
//            for (SearchResult r : results) {
//                System.out.println(r);
//            }
//        }
//    }
//}