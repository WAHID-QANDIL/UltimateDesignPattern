package org.wahid.observer;

import java.util.ArrayList;
import java.util.List;

public class OnlineMarketPlace {

    private List<Product> products;
    private List<User> users;
    private List<Offer> offers;


    public OnlineMarketPlace(List<Product> products, List<User> users, List<Offer> offers) {
        this.products = products;
        this.users = users;
        this.offers = offers;
    }

    public OnlineMarketPlace() {
        this.products = new ArrayList<>();
        this.users = new ArrayList<>();
        this.offers = new ArrayList<>();
    }

    public void addNewUser(User user){
        if (user == null) return;
        users.add(user);
    }
    public void addNewProduct(Product product){
        if (product == null)return;
        products.add(product);
        notifySubscribedUsers(product);
    }

    public void addOffer(Offer offer){
        if (offer == null) return;
        offers.add(offer);
        notifySubscribedUsers(offer);
    }

    private void notifySubscribedUsers(Product product) {
        users.forEach(user -> {
            if (user.isSubscribedToProducts()){
                user.notifyWithNewProduct(product);
            }
        });
    }
    private void notifySubscribedUsers(Offer offer) {
        users.forEach(user -> {
            if (user.isSubscribedToOffers()){
                user.notifyWithNewOffer(offer);
            }
        });
    }


}
