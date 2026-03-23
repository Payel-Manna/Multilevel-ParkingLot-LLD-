import java.util.*;

class ParkingService {

    private final ParkingLot lot;
    private final SlotAllocationStrategy strategy;
    private final PricingStrategy pricingStrategy;

    private final Map<String, Ticket> tickets = new HashMap<>();

    public ParkingService(ParkingLot lot,
                          SlotAllocationStrategy strategy,
                          PricingStrategy pricingStrategy) {
        this.lot = lot;
        this.strategy = strategy;
        this.pricingStrategy = pricingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        List<ParkingSlot> candidates = strategy.getCandidateSlots(vehicle.getType(), lot);

        for (ParkingSlot slot : candidates) {
            if (slot.tryAssign(vehicle)) {

                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, vehicle, slot, System.currentTimeMillis());

                tickets.put(ticketId, ticket);
                return ticket;
            }
        }

        throw new RuntimeException("No slot available");
    }

    public Receipt unparkVehicle(String ticketId) {
        Ticket ticket = tickets.get(ticketId);

        ticket.getSlot().release();

        long exitTime = System.currentTimeMillis();
        double amount = pricingStrategy.calculate(ticket, exitTime);

        return new Receipt(ticketId, exitTime, amount);
    }
}
