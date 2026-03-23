import java.util.*;

class ParkingLot {
    private final List<ParkingLevel> levels;

    public ParkingLot(List<ParkingLevel> levels) {
        this.levels = levels;
    }

    public List<ParkingLevel> getLevels() {
        return levels;
    }
}