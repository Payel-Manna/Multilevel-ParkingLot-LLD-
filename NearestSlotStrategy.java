import java.util.*;

class NearestSlotStrategy implements SlotAllocationStrategy {

    @Override
    public List<ParkingSlot> getCandidateSlots(VehicleType type, ParkingLot lot) {
        List<ParkingSlot> result = new ArrayList<>();

        for (ParkingLevel level : lot.getLevels()) {
            result.addAll(level.getSlotsByType(mapVehicleToSlot(type)));
        }

        return result;
    }

    private SlotType mapVehicleToSlot(VehicleType type) {
        switch (type) {
            case BIKE: return SlotType.SMALL;
            case CAR: return SlotType.MEDIUM;
            case TRUCK: return SlotType.LARGE;
            default: throw new RuntimeException("Unknown type");
        }
    }
}