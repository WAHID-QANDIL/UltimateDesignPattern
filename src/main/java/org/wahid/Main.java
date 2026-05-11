package org.wahid;


import org.wahid.strategy.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Product product0 = new Product("Mobile",2000);
        Product product1 = new Product("TV",5000);
        Product product2 = new Product("Motorcycle",4000);
        Product product3 = new Product("Television",8000);
        List<Product> recipeItems = new ArrayList<>();


        recipeItems.add(product0);
        recipeItems.add(product1);
        recipeItems.add(product2);
        recipeItems.add(product3);

        Recipe recipe = new Recipe(recipeItems,"Ahmed");


        CheckoutContract checkoutContract = new Checkout(new GoldMembership(),new BankPayment());
        double totalPrice = checkoutContract.getTotalPrice(recipe);
        System.out.println(totalPrice);

        checkoutContract.checkout(recipe);

    }





}
