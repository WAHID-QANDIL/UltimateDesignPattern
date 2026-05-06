package org.wahid.observer;

public class JobFinder implements Subscriber{

    private String name;

    public String getName() {
        return name;
    }

    public JobFinder(String name) {
        this.name = name;
    }

    @Override
    public void notifySubscriber(Subscribable subscribable) {
        System.out.println("Notifying user: " + name + " for " + subscribable.getNotificationMessage());
    }
}