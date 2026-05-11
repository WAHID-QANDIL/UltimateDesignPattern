package org.wahid.strategy;

public class RegularMembership implements PricingStrategy{
    @Override
    public double calculateMembershipPrice(double basePrice) {
        return basePrice; // no discount
    }
}
