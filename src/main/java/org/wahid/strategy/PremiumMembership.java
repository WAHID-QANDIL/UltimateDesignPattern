package org.wahid.strategy;

public class PremiumMembership implements PricingStrategy {
    @Override
    public double calculateMembershipPrice(double basePrice) {
        return basePrice * 0.8; // 20% discount
    }
}