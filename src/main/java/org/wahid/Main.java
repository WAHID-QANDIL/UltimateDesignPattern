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
        marketPlace.addSubscriber(user);
        marketPlace.subscribe(EventType.NEW_PRODUCT,user);
        marketPlace.subscribe(EventType.NEW_OFFER,user);
        marketPlace.subscribe(EventType.OPEN_POSITION,user);

        user.didSubscribedTo(EventType.NEW_PRODUCT);
        user.didSubscribedTo(EventType.NEW_OFFER);

        marketPlace.addSubscribable(new JobOpen("Android Developer"));

        System.out.println(user.isSubscribedTo(EventType.NEW_PRODUCT));
        System.out.println(user.isSubscribedTo(EventType.NEW_OFFER));
        System.out.println(user.isSubscribedTo(EventType.OPEN_POSITION));




        marketPlace.addSubscriber(new User("Ahmed"));
        marketPlace.addSubscriber(new User("Mohammed"));
        marketPlace.addSubscriber(new User("Wahid"));
        marketPlace.addSubscriber(new User("John"));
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
