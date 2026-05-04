package org.wahid;

import org.wahid.observer.Offer;
import org.wahid.observer.OnlineMarketPlace;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import org.wahid.observer.Product;
import org.wahid.observer.User;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static OnlineMarketPlace marketPlace = new OnlineMarketPlace();
    static void main() {
        addUsers();
        addProducts();
        addOffers();
    }


    static void addUsers(){
        marketPlace.addNewUser(new User("Ahmed",true,true));
        marketPlace.addNewUser(new User("Mohammed",false,true));
        marketPlace.addNewUser(new User("Wahid",true,false));
        marketPlace.addNewUser(new User("John",false,false));
    }
    static void addProducts(){
        marketPlace.addNewProduct(new Product("Fan",2000.0));
        marketPlace.addNewProduct(new Product("Television",5000.0));
        marketPlace.addNewProduct(new Product("Keyboard",300.0));
        marketPlace.addNewProduct(new Product("Mouse",200.0));
        marketPlace.addNewProduct(new Product("Laptop",9000.0));
    }

    static void addOffers(){
        marketPlace.addOffer(new Offer("Take one fan get 50% off"));
        marketPlace.addOffer(new Offer("Take one television get 20% off"));
        marketPlace.addOffer(new Offer("Take one laptop get 10% off"));
        marketPlace.addOffer(new Offer("Take one mouse get 60% off"));
        marketPlace.addOffer(new Offer("Take one keyboard get 80% off"));
    }






}
