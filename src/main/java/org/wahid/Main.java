package org.wahid;

import org.wahid.observer.*;

public class Main {
    static OnlineMarketPlace marketPlace = new OnlineMarketPlace();
    static void main() {
        addUsers();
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

}
