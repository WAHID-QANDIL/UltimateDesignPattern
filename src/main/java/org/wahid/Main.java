package org.wahid;

import org.wahid.observer.*;

public class Main {
    static OnlineMarketPlace marketPlace = new OnlineMarketPlace();
    static void main() {
        addUsers();
        addProducts();
        addOffers();
    }


    static void addUsers(){
        User user = new User("Test user");
        marketPlace.addNewUser(user);
        marketPlace.subscribe(EventType.NEW_PRODUCT,user);
        marketPlace.subscribe(EventType.NEW_OFFER,user);

        user.didSubscribedTo(EventType.NEW_PRODUCT);
        user.didSubscribedTo(EventType.NEW_OFFER);

        System.out.println(user.isSubscribedTo(EventType.NEW_PRODUCT));
        System.out.println(user.isSubscribedTo(EventType.NEW_OFFER));
        System.out.println(user.isSubscribedTo(EventType.OPEN_POSITION));




        marketPlace.addNewUser(new User("Ahmed"));
        marketPlace.addNewUser(new User("Mohammed"));
        marketPlace.addNewUser(new User("Wahid"));
        marketPlace.addNewUser(new User("John"));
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
