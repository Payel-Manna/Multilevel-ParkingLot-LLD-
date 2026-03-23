import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Create slots
        ParkingLevel level = new ParkingLevel(1);
        level.addSlot(new ParkingSlot(1, SlotType.SMALL));
        level.addSlot(new ParkingSlot(2, SlotType.MEDIUM));

        ParkingLot lot = new ParkingLot(List.of(level));

        // Strategy
        SlotAllocationStrategy strategy = new NearestSlotStrategy();

        // Pricing
        List<PricingRule> rules = List.of(
            new PricingRule(VehicleType.BIKE, SlotType.SMALL, 10, 5),
            new PricingRule(VehicleType.CAR, SlotType.MEDIUM, 20, 10)
        );

        PricingStrategy pricing = new PricingService(rules);

        // Service
        ParkingService service = new ParkingService(lot, strategy, pricing);

        Vehicle car = new Vehicle("KA01", VehicleType.CAR);

        Ticket ticket = service.parkVehicle(car);

        System.out.println("Parked: " + ticket.getTicketId());
        System.out.println("Slot: " + ticket.getSlot().getSlotId());

        Receipt receipt = service.unparkVehicle(ticket.getTicketId());

        System.out.println(receipt);
    }
}