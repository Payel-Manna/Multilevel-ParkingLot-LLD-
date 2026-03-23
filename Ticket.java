 
class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSlot slot;
    private final long entryTime;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSlot slot, long entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.slot = slot;
        this.entryTime = entryTime;
    }

    public ParkingSlot getSlot() { return slot; }
    public Vehicle getVehicle() { return vehicle; }
    public long getEntryTime() { return entryTime; }
    public String getTicketId() { return ticketId; }
}