interface PricingStrategy {
    double calculate(Ticket ticket, long exitTime);
}