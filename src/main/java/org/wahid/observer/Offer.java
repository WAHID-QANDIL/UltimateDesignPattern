package org.wahid.observer;

public class Offer {
    private String message;

    public Offer(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }


    @Override
    public String toString() {
        return "Offer{" +
                "message='" + message + '\'' +
                '}';
    }
}
