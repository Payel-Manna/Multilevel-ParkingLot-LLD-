import java.util.*;

interface SlotAllocationStrategy {
    List<ParkingSlot> getCandidateSlots(VehicleType type, ParkingLot lot);
}
