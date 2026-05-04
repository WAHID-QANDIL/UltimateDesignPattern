package org.wahid.observer;

public class User {
    private String name;
    private boolean isSubscribedToOffers;
    private boolean isSubscribedToProducts;

    public User(String name, boolean isSubscribedToOffers, boolean isSubscribedToProducts) {
        this.name = name;
        this.isSubscribedToOffers = isSubscribedToOffers;
        this.isSubscribedToProducts = isSubscribedToProducts;
    }


    public String getName() {
        return name;
    }

    public boolean isSubscribedToOffers() {
        return isSubscribedToOffers;
    }

    public boolean isSubscribedToProducts() {
        return isSubscribedToProducts;
    }

    public void notifyWithNewProduct(Product product) {
        System.out.println();
        System.out.println("Notification From The MarketPlace, notifying user: "+name);
        System.out.println("A new product was added:");
        System.out.println(product);
        System.out.println();
    }

    public void notifyWithNewOffer(Offer offer) {
        System.out.println();
        System.out.println("Notification From The MarketPlace, notifying user: "+name);
        System.out.println("A new offer was added:");
        System.out.println(offer);
        System.out.println();
    }
}
