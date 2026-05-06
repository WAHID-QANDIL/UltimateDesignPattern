package org.wahid.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OnlineMarketPlace {

    private Map<EventType, List<Subscriber>> subscribers;
    private List<Subscriber> subscriberList;
    private List<Subscribable> subscribables;

    public OnlineMarketPlace() {
        this.subscribables = new ArrayList<>();
        this.subscribers = new HashMap<>();
        this.subscribers.put(EventType.NEW_PRODUCT,new ArrayList<>());
        this.subscribers.put(EventType.NEW_OFFER,new ArrayList<>());
        this.subscribers.put(EventType.OPEN_POSITION,new ArrayList<>());
        this.subscriberList = new ArrayList<>();
    }

    public void addSubscribable(Subscribable subscribable){
        if (subscribable == null)return;
        subscribables.add(subscribable);
        notifySubscribers(EventType.NEW_PRODUCT, subscribable);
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

    public void addSubscriber(Subscriber subscriber) {
        if (subscriber == null) return;
        subscriberList.add(subscriber);
    }
}