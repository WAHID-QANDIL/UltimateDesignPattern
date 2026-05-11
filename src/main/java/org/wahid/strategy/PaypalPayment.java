package org.wahid.strategy;

public class PaypalPayment implements Payment{
    @Override
    public void processPayment(Recipe recipe) {
        System.out.println("Process payment with PayPal for recipe: " + recipe.toString());
    }
}
