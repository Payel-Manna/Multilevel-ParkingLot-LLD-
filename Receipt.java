import java.sql.Date;
class Receipt {
    private final String ticketId;
    private final long exitTime;
    private final double amount;

    public Receipt(String ticketId, long exitTime, double amount) {
        this.ticketId = ticketId;
        this.exitTime = exitTime;
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
    public String getTicketId() {
        return ticketId;
    }

    public long getExitTime() {
        return exitTime;
    }
    @Override
    public String toString() {
        return "Receipt{" +
            "ticketId='" + ticketId + '\'' +
            ", exitTime=" + new Date(exitTime) +
            ", amount=" + amount +
            '}';
}
}
