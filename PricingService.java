import java.util.*;

class PricingService implements PricingStrategy {

    private final Map<VehicleType, Map<SlotType, PricingRule>> pricingMap;

    public PricingService(List<PricingRule> rules) {
        pricingMap = new HashMap<>();

        for (PricingRule r : rules) {
            pricingMap
                .computeIfAbsent(r.vehicleType, k -> new HashMap<>())
                .put(r.slotType, r);
        }
    }

    @Override
    public double calculate(Ticket ticket, long exitTime) {
        VehicleType v = ticket.getVehicle().getType();
        SlotType s = ticket.getSlot().getSlotType();

        PricingRule rule = pricingMap.get(v).get(s);

        long hours = (exitTime - ticket.getEntryTime() + 3599) / 3600;

        return rule.baseFare + rule.hourlyRate * hours;
    }
}