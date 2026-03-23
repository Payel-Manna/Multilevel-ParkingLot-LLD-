import java.util.*;

class ParkingLevel {
    private final int levelId;
    private final Map<SlotType, List<ParkingSlot>> slots;

    public ParkingLevel(int levelId) {
        this.levelId = levelId;
        this.slots = new HashMap<>();
    }

    public int getLevelId() {
        return levelId;
    }
    
    public void addSlot(ParkingSlot slot) {
        slots.computeIfAbsent(slot.getSlotType(), k -> new ArrayList<>())
             .add(slot);
    }

    public List<ParkingSlot> getSlotsByType(SlotType type) {
        return slots.getOrDefault(type, Collections.emptyList());
    }
}
