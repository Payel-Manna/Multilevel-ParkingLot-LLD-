import java.util.concurrent.locks.ReentrantLock;

class ParkingSlot {
    private final int slotId;
    private final SlotType slotType;
    private boolean isOccupied;
    private Vehicle vehicle;

    private final ReentrantLock lock = new ReentrantLock();

    public ParkingSlot(int slotId, SlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return slotId;
    }
    
    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean tryAssign(Vehicle v) {
        if (!lock.tryLock()) return false;

        try {
            if (isOccupied) return false;

            this.vehicle = v;
            this.isOccupied = true;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public void release() {
        lock.lock();
        try {
            this.vehicle = null;
            this.isOccupied = false;
        } finally {
            lock.unlock();
        }
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }
}
