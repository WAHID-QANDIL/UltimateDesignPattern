package org.wahid.strategy;

public class VisaPayment implements Payment{
    @Override
    public void processPayment(Recipe recipe) {
        System.out.println("Process payment with Visa for recipe: " + recipe.toString());
    }
}
