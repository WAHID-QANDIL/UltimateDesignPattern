package org.wahid.strategy;

public class Checkout implements CheckoutContract {

    private final PricingStrategy pricingStrategy;
    private final Payment payment;


    public Checkout(PricingStrategy pricingStrategy, Payment payment) {
        this.pricingStrategy = pricingStrategy;
        this.payment = payment;
    }




    @Override
    public double getTotalPrice(Recipe recipe) {

        double totalPrice = 0;
        for (Product item : recipe.getItems()) {
            totalPrice += pricingStrategy.calculateMembershipPrice(item.getPrice());
        }
        return totalPrice;
    }

    @Override
    public void checkout(Recipe recipe) {
        System.out.println("Checkout for client: " + recipe.getClientName());
        payment.processPayment(recipe);
    }
}
