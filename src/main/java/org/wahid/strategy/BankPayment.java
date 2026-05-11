package org.wahid.strategy;

public class BankPayment implements Payment{
    @Override
    public void processPayment(Recipe recipe) {
        System.out.println("Process payment with Bank for recipe: " + recipe.toString());
    }
}
