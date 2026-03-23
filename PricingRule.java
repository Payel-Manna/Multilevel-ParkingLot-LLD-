class PricingRule {
    VehicleType vehicleType;
    SlotType slotType;
    double baseFare;
    double hourlyRate;

    public PricingRule(VehicleType v, SlotType s, double base, double rate) {
        this.vehicleType = v;
        this.slotType = s;
        this.baseFare = base;
        this.hourlyRate = rate;
    }
}