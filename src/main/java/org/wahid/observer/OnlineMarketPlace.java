package org.wahid.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OnlineMarketPlace {

    private Map<EventType, List<Subscriber>> subscribers;
    private List<User> users;
    private List<Subscribable> products;
    private List<Subscribable> offers;

    public OnlineMarketPlace() {
        this.products = new ArrayList<>();
        this.subscribers = new HashMap<>();
        this.subscribers.put(EventType.NEW_PRODUCT,new ArrayList<>());
        this.subscribers.put(EventType.NEW_OFFER,new ArrayList<>());
        this.subscribers.put(EventType.OPEN_POSITION,new ArrayList<>());
        this.offers = new ArrayList<>();
        this.users = new ArrayList<>();
    }


    public void addNewProduct(Subscribable product){
        if (product == null)return;
        products.add(product);
        notifySubscribers(EventType.NEW_PRODUCT, product);
    }

    public void addOffer(Subscribable offer){
        if (offer == null) return;
        offers.add(offer);
        notifySubscribers(EventType.NEW_OFFER,offer);
    }

    private void notifySubscribers(EventType eventType,Subscribable subscribable) {
        if (eventType == null || subscribable == null) return;
        if (subscribers == null)return;
        subscribers.get(eventType).forEach(subscriber -> {
            if (subscriber == null){
                return;
            }
            subscriber.notifySubscriber(subscribable);
        });
    }


    public void subscribe(EventType eventType, Subscriber subscriber){
        if (eventType == null || subscriber == null) return;
        subscribers.get(eventType).add(subscriber);
    }
    public void unsubscribe(EventType eventType, Subscriber subscriber){
        if (eventType == null || subscriber == null) return;
        subscribers.get(eventType).remove(subscriber);
    }

    public void addNewUser(Subscriber user) {
        if (user == null) return;
        users.add((User)user);
    }
}