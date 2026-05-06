package org.wahid.observer;

import java.util.HashMap;
import java.util.Map;

public class User implements Subscriber{
    private String name;
    private final Map<EventType, Boolean> subscribtions;

    public User(String name) {
        this.name = name;
        this.subscribtions = new HashMap<>();
        this.subscribtions.put(EventType.NEW_PRODUCT,false);
        this.subscribtions.put(EventType.NEW_OFFER,false);
        this.subscribtions.put(EventType.OPEN_POSITION,false);
    }

    public void didSubscribedTo(EventType eventType){
        subscribtions.put(eventType,true);
    }
    public String getName() {
        return name;
    }

    public boolean isSubscribedTo(EventType eventType){
        return subscribtions.get(eventType);
    }

    @Override
    public void notifySubscriber(Subscribable subscribable) {
        System.out.println();
        System.out.println("Notification From The MarketPlace, notifying user: "+name);
        System.out.println(subscribable.getNotificationMessage());
        System.out.println();
    }
}
