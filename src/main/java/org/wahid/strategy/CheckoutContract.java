package org.wahid.strategy;

public interface CheckoutContract {
    double getTotalPrice(Recipe recipe);
    void checkout(Recipe recipe);
}
