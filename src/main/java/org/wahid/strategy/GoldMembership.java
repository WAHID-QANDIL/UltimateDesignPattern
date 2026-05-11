package org.wahid.strategy;

public class GoldMembership implements PricingStrategy{
    @Override
    public double calculateMembershipPrice(double basePrice) {
        return basePrice * 0.9; // 10% discount
    }

}
